package com.m15.cartify.config;

import java.util.Arrays;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.m15.cartify.entity.Product;
import com.m15.cartify.entity.Review;
import com.m15.cartify.entity.User;
import com.m15.cartify.repository.ProductRepository;
import com.m15.cartify.repository.ReviewRepository;
import com.m15.cartify.repository.UserRepository;

@Configuration
public class DataSeedConfig implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        // 1. Create Admin User if not exists
        Optional<User> existingAdmin = userRepository.findByEmail("admin@cartify.com");
        if (existingAdmin.isEmpty()) {
            long mobile = 9999999999L;
            while(userRepository.existsByMobile(mobile)) {
                mobile++;
            }
            User admin = new User();
            admin.setName("System Admin");
            admin.setEmail("admin@cartify.com");
            admin.setPassword(encoder.encode("Admin@123"));
            admin.setMobile(mobile);
            admin.setGender("Male");
            admin.setRole("ROLE_ADMIN");
            admin.setVerified(true);
            userRepository.save(admin);
            System.out.println(">>> Created Admin User: admin@cartify.com / Admin@123");
        }

        // 2. Seed 40+ Products across categories
        seedProduct("MacBook Air M3", 114900.0, 8, "Supercharged by M3, thin and light laptop.", "/images/products/macbook.png", "Electronics");
        seedProduct("iPhone 15 Pro", 129900.0, 15, "The latest flagship from Apple with Titanium design.", "/images/products/iphone.png", "Electronics");
        seedProduct("Samsung Galaxy S24 Ultra", 129999.0, 20, "Premium Android smartphone with AI features.", "/images/products/s24ultra.png", "Electronics");
        seedProduct("Sony A7 IV Camera", 214990.0, 5, "Full-frame mirrorless interchangeable lens camera.", "/images/products/camera.png", "Electronics");
        seedProduct("Dell XPS 15", 185000.0, 10, "High performance laptop with infinity edge display.", "/images/products/dellxps.png", "Electronics");

        seedProduct("Nike Air Max", 8999.0, 25, "Iconic comfortable sneakers for daily wear.", "/images/products/sneakers.png", "Shoes");
        seedProduct("Adidas Ultraboost", 14999.0, 30, "Premium running shoes with great energy return.", "/images/products/ultraboost.png", "Shoes");
        seedProduct("Puma RS-X", 7999.0, 40, "Retro inspired bulky sneakers.", "/images/products/pumarsx.png", "Shoes");
        seedProduct("Jordan 1 Retro", 18000.0, 15, "Classic basketball shoes.", "/images/products/jordan1.png", "Shoes");
        seedProduct("Vans Old Skool", 4999.0, 50, "Classic skate shoes with sidestripe.", "/images/products/vans.png", "Shoes");

        seedProduct("Denim Jacket", 2499.0, 40, "Classic blue denim jacket with a modern fit.", "/images/products/jacket.png", "Fashion");
        seedProduct("Polo Ralph Lauren Shirt", 4500.0, 35, "Classic fit cotton polo shirt.", "/images/products/polo.png", "Fashion");
        seedProduct("Levi's 501 Jeans", 3999.0, 60, "Original fit men's jeans.", "/images/products/jeans.png", "Fashion");
        seedProduct("Zara Trench Coat", 8990.0, 20, "Elegant beige trench coat.", "/images/products/coat.png", "Fashion");
        seedProduct("H&M Basic Tee", 499.0, 100, "Cotton crew-neck t-shirt.", "/images/products/tee.png", "Fashion");

        seedProduct("Leather Office Chair", 12500.0, 10, "Ergonomic leather chair for your home office.", "/images/products/chair.png", "Furniture");
        seedProduct("Minimalist Study Desk", 8500.0, 15, "Wooden desk with iron legs.", "/images/products/desk.png", "Furniture");
        seedProduct("Velvet Sofa", 45000.0, 5, "3-seater premium velvet sofa.", "/images/products/sofa.png", "Furniture");
        seedProduct("Bookshelf", 5500.0, 20, "5-tier wooden bookshelf.", "/images/products/bookshelf.png", "Furniture");
        seedProduct("Coffee Table", 6000.0, 18, "Modern glass coffee table.", "/images/products/coffeetable.png", "Furniture");

        seedProduct("Ray-Ban Aviator", 7500.0, 25, "Classic aviator sunglasses.", "/images/products/sunglasses.png", "Accessories");
        seedProduct("Fossil Chronograph Watch", 11995.0, 15, "Men's stainless steel watch.", "/images/products/watch.png", "Accessories");
        seedProduct("Leather Wallet", 1500.0, 50, "Genuine leather bifold wallet.", "/images/products/wallet.png", "Accessories");
        seedProduct("Canvas Backpack", 2500.0, 40, "Durable daily use backpack.", "/images/products/backpack.png", "Accessories");
        seedProduct("Silk Tie", 1200.0, 30, "Premium silk tie for formal wear.", "/images/products/tie.png", "Accessories");

        seedProduct("PlayStation 5", 49990.0, 12, "Next-gen gaming console by Sony.", "/images/products/ps5.png", "Gaming");
        seedProduct("Xbox Series X", 49990.0, 10, "Powerful gaming console by Microsoft.", "/images/products/xbox.png", "Gaming");
        seedProduct("Nintendo Switch OLED", 34990.0, 15, "Handheld gaming console with vibrant display.", "/images/products/switch.png", "Gaming");
        seedProduct("Razer DeathAdder V3", 5999.0, 30, "Ergonomic esports gaming mouse.", "/images/products/mouse.png", "Gaming");
        seedProduct("Mechanical Keyboard", 8500.0, 25, "RGB mechanical gaming keyboard.", "/images/products/keyboard.png", "Gaming");

        seedProduct("Sony WH-1000XM5", 26990.0, 12, "Industry-leading noise canceling headphones.", "/images/products/headphones.png", "Audio");
        seedProduct("Apple AirPods Pro", 24900.0, 20, "Wireless earbuds with active noise cancellation.", "/images/products/airpods.png", "Audio");
        seedProduct("Bose SoundLink Mini II", 14500.0, 18, "Portable bluetooth speaker with deep bass.", "/images/products/speaker.png", "Audio");
        seedProduct("Sennheiser HD 600", 29990.0, 8, "Audiophile open-back headphones.", "/images/products/sennheiser.png", "Audio");
        seedProduct("JBL Flip 6", 8999.0, 25, "Waterproof portable bluetooth speaker.", "/images/products/jbl.png", "Audio");

        seedProduct("Aesthetic Table Lamp", 2500.0, 30, "Warm white light lamp for bedside.", "/images/products/lamp.png", "Home Decor");
        seedProduct("Ceramic Vase", 1200.0, 40, "Minimalist white ceramic vase.", "/images/products/vase.png", "Home Decor");
        seedProduct("Wall Art Canvas", 3500.0, 15, "Abstract modern wall art.", "/images/products/wallart.png", "Home Decor");
        seedProduct("Scented Candle Set", 1800.0, 50, "Set of 3 premium scented candles.", "/images/products/candles.png", "Home Decor");
        seedProduct("Throw Blanket", 2200.0, 35, "Soft and cozy throw blanket.", "/images/products/blanket.png", "Home Decor");

        // 3. Add some initial reviews for the first product if none exist
        Optional<Product> iphoneOpt = productRepository.findByName("iPhone 15 Pro");
        if (iphoneOpt.isPresent()) {
            Product iphone = iphoneOpt.get();
            if (reviewRepository.countByProduct(iphone) == 0) {
                Optional<User> adminOpt = userRepository.findByEmail("admin@cartify.com");
                if(adminOpt.isPresent()) {
                    User admin = adminOpt.get();
                    
                    Review review1 = new Review();
                    review1.setRating(5);
                    review1.setComment("Absolutely amazing build quality!");
                    review1.setUser(admin);
                    review1.setProduct(iphone);
                    
                    Review review2 = new Review();
                    review2.setRating(4);
                    review2.setComment("Great phone, but expensive.");
                    review2.setUser(admin);
                    review2.setProduct(iphone);
                    
                    reviewRepository.saveAll(Arrays.asList(review1, review2));
                    
                    iphone.setReviewCount(2);
                    iphone.setAverageRating(4.5);
                    productRepository.save(iphone);
                }
            }
        }
    }

    private void seedProduct(String name, Double price, Integer stock, String desc, String img, String cat) {
        Optional<Product> existing = productRepository.findByName(name);
        Product p;
        if (existing.isPresent()) {
            p = existing.get();
        } else {
            p = new Product();
            p.setName(name);
        }
        p.setPrice(price);
        p.setStock(stock);
        p.setDescription(desc);
        p.setImageLink(img);
        p.setCategory(cat);
        productRepository.save(p);
    }
}
