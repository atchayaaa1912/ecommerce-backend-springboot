package e_commerce.codes.seed;

import e_commerce.codes.entity.Product;
import e_commerce.codes.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductSeeder implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if(productRepository.count()==0){
            List<Product> demoProducts = List.of(

            new Product(null, "Apple iPhone 15", 79999.0, "Smartphone", "Electronics", 4.8, "Apple", 15,List.of("/products/apple_iphone.jpg")),
                    new Product(null, "Samsung Galaxy S24", 74999.0, "Flagship Android Smartphone", "Electronics", 4.7, "Samsung", 20,List.of("/products/samsung_s24.jpg")),
                    new Product(null, "Sony WH-1000XM5", 29999.0, "Wireless Noise Cancelling Headphones", "Electronics", 4.9, "Sony", 30,List.of("/products/sony_headphones.jpg")),
                    new Product(null, "Dell Inspiron 15", 58999.0, "Laptop with Intel Core i5", "Electronics", 4.5, "Dell", 12,List.of("/products/dell_ispiron.jpg")),
                    new Product(null, "Nike Air Max 270", 12999.0, "Running Shoes", "Fashion", 4.6, "Nike", 40,List.of("/products/nike_shoes.jpg")),
                    new Product(null, "Levi's 511 Slim Jeans", 3499.0, "Men's Slim Fit Jeans", "Fashion", 4.4, "Levi's", 50,List.of("/products/levis_jeans.jpg")),
                    new Product(null, "The Alchemist", 499.0, "Inspirational Fiction Book", "Books", 4.8, "HarperCollins", 100,List.of("/products/the_alchemist.jpg")),
                    new Product(null, "Prestige Pressure Cooker", 2499.0, "5L Stainless Steel Pressure Cooker", "Home & Kitchen", 4.5, "Prestige", 25,List.of("/products/prestige.jpg")),
                    new Product(null, "boAt Airdopes 141", 1499.0, "True Wireless Earbuds", "Electronics", 4.3, "boAt", 60,List.of("/products/boat_airdopes.jpg")),
                    new Product(null, "Puma Sports T-Shirt", 999.0, "Men's Dry-Fit Sports T-Shirt", "Fashion", 4.4, "Puma", 75,List.of("/products/puma_tshirt.jpg"))

           );
            productRepository.saveAll(demoProducts);
            System.out.println("Seeded");
        }else{
            System.out.println("Products exist skipped seed");
        }
    }
}
