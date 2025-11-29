package com.example.ecommerce.spec;

import com.example.ecommerce.entity.Product;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.parameters.P;

public class ProductSpecification {

    public static Specification<Product> hasCategory(String category){
        return (root, query, cb) -> category==null?null:cb.equal(root.get("category"),category);
    }
    public static Specification<Product>priceBetween(Double minPrice,Double maxPrice) {
        return (root, query, cb) -> {
            if (minPrice == null && maxPrice == null) return null;
            if (minPrice == null) return cb.lessThanOrEqualTo(root.get("price"), maxPrice);
            if (maxPrice == null) return cb.greaterThanOrEqualTo(root.get("price"), minPrice);
            return cb.between(root.get("price"), minPrice, maxPrice);
        };
    }

    public static Specification<Product>hasNameorDescriptionLike(String keyword){
        return (root, query, cb) -> {
            if(keyword==null || keyword.isEmpty())return null;
            return cb.or(
                    cb.like(root.get("name"),"%"+keyword.toLowerCase()+"%"),
                    cb.like(root.get("description"),"%"+keyword.toLowerCase()+"%")
            );
        };
    }

    public static Specification<Product>ratingsGreaterThan(Double ratings){
        return (root, query, cb) ->{
            return cb.greaterThanOrEqualTo(root.get("ratings"),ratings);
        };
    }
}
