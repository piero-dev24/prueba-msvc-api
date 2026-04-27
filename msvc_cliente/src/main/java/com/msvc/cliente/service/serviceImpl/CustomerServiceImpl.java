package com.msvc.cliente.service.serviceImpl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.msvc.cliente.dto.LoginRequest;
import com.msvc.cliente.dto.LoginResponse;
import com.msvc.cliente.exceptions.CustomerInactiveException;
import com.msvc.cliente.exceptions.CustomerNotFoundException;
import com.msvc.cliente.model.Customer;
import com.msvc.cliente.repository.CustomerRepository;
import com.msvc.cliente.security.JwtUtil;
import com.msvc.cliente.service.CustomerService;

import lombok.AllArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder    passwordEncoder; 
    private final JwtUtil            jwtUtil;

    @Override
    public Flux<Customer> findAll() {

        return customerRepository.findAll().filter(c -> c.getActive());
    }

    @Override
    public Mono<Customer> findById(Long id) {
        
        return customerRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Customer no encontrado")))
                .filter(c -> c.getActive())
                .switchIfEmpty(Mono.error(new RuntimeException("Customer inactivo")));
    }

 @Override
public Mono<Customer> save(Customer customer) {
    return Mono.justOrEmpty(customer)
            .switchIfEmpty(Mono.error(new RuntimeException("Customer vacío")))
            .map(c -> {
                // encripta la contraseña antes de guardar
                c.setPassword(passwordEncoder.encode(c.getPassword()));
                return c;
            })
            .flatMap(customerRepository::save);
}

    @Override
    public Mono<Void> deleteById(Long id) {

        return customerRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Customer no encontrado")))
                .flatMap(c -> {
                    c.setActive(false);
                    return customerRepository.save(c);
                })
                .then();

    }
  @Override
public Mono<LoginResponse> login(LoginRequest request) {
    return customerRepository.findByEmail(request.getEmail())
        .switchIfEmpty(
            Mono.error(new CustomerNotFoundException("Email no registrado"))
        )
        .flatMap(customer -> {

            if (!customer.getActive()) {
                return Mono.error(
                    new CustomerInactiveException("El cliente está desactivado")
                );
            }

            if (!passwordEncoder.matches(request.getPassword(), customer.getPassword())) {
                return Mono.error(
                    new CustomerNotFoundException("Contraseña incorrecta")
                );
            }

            return Mono.just(new LoginResponse(
                jwtUtil.generateToken(customer),
                customer.getId(),
                customer.getName() + " " + customer.getLastName()
            ));
        });
}
}
