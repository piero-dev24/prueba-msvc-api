package com.msvc.producto.service.serviceImpl;

import org.springframework.stereotype.Service;

import com.msvc.producto.model.Product;
import com.msvc.producto.repository.ProductRepository;
import com.msvc.producto.service.ProductService;

import lombok.AllArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@AllArgsConstructor
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Flux<Product> findAll() {

        return productRepository.findAll().filter(p  -> p.getActive());

    }

    @Override
    public Mono<Product> findById(Long id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado")))
                .filter(p -> p.getActive())
                .switchIfEmpty(Mono.error(new RuntimeException("Producto inactivo")));
    }

    @Override
    public Mono<Product> save(Product product) {
        return Mono.justOrEmpty(product)
                .switchIfEmpty(Mono.error(new RuntimeException("Producto vacío")))
                .flatMap(p -> productRepository.save(p));
    }
    @Override
    public Mono<Void> deleteById(Long id) {
     
            return productRepository.findById(id)
                    .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado")))
                    .flatMap(p -> {
                        p.setActive(false);
                        return productRepository.save(p);
                    })
                    .then();
    }

}
