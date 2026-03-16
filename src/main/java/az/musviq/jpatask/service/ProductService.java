package az.musviq.jpatask.service;

import az.musviq.jpatask.dao.entity.ProductsEntity;
import az.musviq.jpatask.dao.repository.ProductsRepository;
import az.musviq.jpatask.dto.request.ProductCreateRequest;
import az.musviq.jpatask.dto.response.ProductResponse;
import az.musviq.jpatask.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class ProductService {
    private final ProductsRepository productsRepository;


    public void createProduct(ProductCreateRequest productCreateRequest) {
        ProductsEntity productsEntity = ProductMapper.toEntity(productCreateRequest);
        productsRepository.save(productsEntity);
    }

    public List<ProductResponse> findAll() {
        return productsRepository.findAll()
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ProductResponse findById(Long id) {
        return productsRepository.findById(id)
                .map(ProductMapper::toResponse)
                .orElseThrow(()->new RuntimeException("Product not found in this id: "+id));
    }



    public ProductResponse updateProduct(Long id, ProductCreateRequest request) {

        ProductsEntity productsEntity = productsRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found in this id: "+id));
        productsEntity.setName(request.getName());
        productsEntity.setPrice(request.getPrice());
        productsEntity.setQuantity(request.getQuantity());

        ProductsEntity updatedProduct = productsRepository.save(productsEntity);
        return ProductMapper.toResponse(updatedProduct);
    }

    public void deleteProduct(Long id) {
        if (!productsRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productsRepository.deleteById(id);
    }
}
