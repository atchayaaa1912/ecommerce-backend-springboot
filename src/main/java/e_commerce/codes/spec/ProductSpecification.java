package e_commerce.codes.spec;

import e_commerce.codes.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {
    public static Specification<Product> hasCategory(String category){
        return (root,query,cb) -> category== null?null:cb.equal(root.get("category"),category);
    }

    public static Specification<Product> priceBetween(Double min,Double max)
    {
        return (root,query,cb)->{
            if(min==null && max==null)return null;
            if(min==null) return cb.lessThanOrEqualTo(root.get("price"),max);
            if(max==null) return cb.greaterThanOrEqualTo(root.get("price"),min);
            return cb.between(root.get("price"),min,max);

        };

    }

    public static Specification<Product> hasNameOrDescriptionLike(String keyword){
        return (root,query,cb)-> {
            if(keyword == null || keyword.isEmpty()) return null;
            String pattern ="%"+keyword.toLowerCase().trim()+"%";
            return cb.or(
                    cb.like(cb.lower(root.get("name")),pattern),
                    cb.like(cb.lower(root.get("description")),pattern)

            );
        };

    }

    public static Specification<Product> ratingGreaterThan(Double ratings){
        return (root,query,cb)-> {
            return cb.greaterThanOrEqualTo(root.get("ratings"),ratings);
        };

    }
}


