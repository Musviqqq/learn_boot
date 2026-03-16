package az.musviq.jpatask.mapper;

import az.musviq.jpatask.dao.entity.ProductsEntity;
import az.musviq.jpatask.dto.request.ProductCreateRequest;
import az.musviq.jpatask.dto.response.ProductResponse;

public class ProductMapper {

    public static ProductsEntity toEntity(ProductCreateRequest request) {
        if (request == null) {
            return null;
        }

        ProductsEntity productsEntity = new ProductsEntity();
        productsEntity.setName(request.getName());
        productsEntity.setPrice(request.getPrice());
        productsEntity.setQuantity(request.getQuantity());
        return productsEntity;

    }

    public static ProductResponse toResponse(ProductsEntity entity) {
        if (entity == null) {
            return null;
        }

      return ProductResponse.builder()
              .name(entity.getName())
              .price(entity.getPrice())
              .quantity(entity.getQuantity())
              .created_at(entity.getCreatedAt())
              .build();

    }
}
