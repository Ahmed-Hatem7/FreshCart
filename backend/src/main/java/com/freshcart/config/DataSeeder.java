package com.freshcart.config;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.freshcart.brand.Brand;
import com.freshcart.brand.BrandRepository;
import com.freshcart.category.Category;
import com.freshcart.category.CategoryRepository;
import com.freshcart.product.Product;
import com.freshcart.product.ProductRepository;
import com.freshcart.subcategory.SubCategory;
import com.freshcart.subcategory.SubCategoryRepository;
import com.freshcart.user.Role;
import com.freshcart.user.User;
import com.freshcart.user.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Seeds realistic sample data on startup so the storefront has categories,
 * brands, subcategories, products, and demo accounts out of the box.
 * Idempotent: safe to run on every restart without creating duplicate rows.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final SubCategoryRepository subCategoryRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        log.info("Running FreshCart DataSeeder...");

        // 1. Categories
        Category electronics = seedCategory("Electronics", "electronics",
                "https://picsum.photos/seed/freshcart-electronics/600/400");
        Category clothes = seedCategory("Clothes", "clothes",
                "https://picsum.photos/seed/freshcart-clothes/600/400");
        Category shoes = seedCategory("Shoes", "shoes",
                "https://picsum.photos/seed/freshcart-shoes/600/400");
        Category watches = seedCategory("Watches", "watches",
                "https://picsum.photos/seed/freshcart-watches/600/400");
        Category audio = seedCategory("Audio", "audio",
                "https://picsum.photos/seed/freshcart-audio/600/400");
        Category homeKitchen = seedCategory("Home & Kitchen", "home-kitchen",
                "https://picsum.photos/seed/freshcart-kitchen/600/400");

        // 2. Brands
        Brand apple = seedBrand("Apple", "apple",
                "https://picsum.photos/seed/brand-apple/400/400");
        Brand samsung = seedBrand("Samsung", "samsung",
                "https://picsum.photos/seed/brand-samsung/400/400");
        Brand zara = seedBrand("Zara", "zara",
                "https://picsum.photos/seed/brand-zara/400/400");
        Brand nike = seedBrand("Nike", "nike",
                "https://picsum.photos/seed/brand-nike/400/400");
        Brand sony = seedBrand("Sony", "sony",
                "https://picsum.photos/seed/brand-sony/400/400");
        Brand adidas = seedBrand("Adidas", "adidas",
                "https://picsum.photos/seed/brand-adidas/400/400");

        // 3. SubCategories
        SubCategory smartphones = seedSubCategory("Smartphones", "smartphones", electronics);
        SubCategory laptops = seedSubCategory("Laptops", "laptops", electronics);
        SubCategory tshirts = seedSubCategory("T-Shirts", "t-shirts", clothes);
        SubCategory jackets = seedSubCategory("Jackets", "jackets", clothes);
        SubCategory runningShoes = seedSubCategory("Running Shoes", "running-shoes", shoes);
        SubCategory smartwatches = seedSubCategory("Smartwatches", "smartwatches", watches);
        SubCategory headphones = seedSubCategory("Headphones", "headphones", audio);
        SubCategory coffeeMakers = seedSubCategory("Coffee Makers", "coffee-makers", homeKitchen);

        // 4. Products
        seedProduct(
                "iPhone 16 Pro",
                "iphone-16-pro",
                "Flagship titanium smartphone featuring the A18 Pro chip, 48MP Pro camera system, and all-day battery life.",
                25,
                new BigDecimal("1199.99"),
                "https://picsum.photos/seed/iphone-16-pro/600/600",
                List.of(
                        "https://picsum.photos/seed/iphone-16-pro-1/600/600",
                        "https://picsum.photos/seed/iphone-16-pro-2/600/600",
                        "https://picsum.photos/seed/iphone-16-pro-3/600/600"),
                4.9, 142,
                electronics, apple, List.of(smartphones));

        seedProduct(
                "Galaxy S25 Ultra",
                "galaxy-s25-ultra",
                "6.9-inch Dynamic AMOLED 2X display, built-in S Pen, 200MP camera, and blazing-fast Snapdragon performance.",
                30,
                new BigDecimal("1099.99"),
                "https://picsum.photos/seed/galaxy-s25-ultra/600/600",
                List.of(
                        "https://picsum.photos/seed/galaxy-s25-1/600/600",
                        "https://picsum.photos/seed/galaxy-s25-2/600/600"),
                4.8, 98,
                electronics, samsung, List.of(smartphones));

        seedProduct(
                "MacBook Pro 14 M4",
                "macbook-pro-14-m4",
                "Liquid Retina XDR display, Apple M4 Pro silicon, 24GB unified memory, and up to 22 hours of battery life.",
                15,
                new BigDecimal("1999.00"),
                "https://picsum.photos/seed/macbook-pro-14/600/600",
                List.of(
                        "https://picsum.photos/seed/macbook-pro-1/600/600",
                        "https://picsum.photos/seed/macbook-pro-2/600/600"),
                4.9, 210,
                electronics, apple, List.of(laptops));

        seedProduct(
                "Sony WH-1000XM5 Headphones",
                "sony-wh-1000xm5-headphones",
                "Industry-leading active noise cancellation, 30-hour battery life, crystal-clear hands-free calling, and ultra-comfortable fit.",
                40,
                new BigDecimal("349.99"),
                "https://picsum.photos/seed/sony-xm5/600/600",
                List.of(
                        "https://picsum.photos/seed/sony-xm5-1/600/600",
                        "https://picsum.photos/seed/sony-xm5-2/600/600"),
                4.7, 315,
                audio, sony, List.of(headphones));

        seedProduct(
                "AirPods Pro 2nd Gen",
                "airpods-pro-2nd-gen",
                "Active Noise Cancellation, Adaptive Audio, Personalized Spatial Audio, and MagSafe USB-C charging case.",
                55,
                new BigDecimal("249.00"),
                "https://picsum.photos/seed/airpods-pro-2/600/600",
                List.of(
                        "https://picsum.photos/seed/airpods-pro-1/600/600",
                        "https://picsum.photos/seed/airpods-pro-2b/600/600"),
                4.8, 420,
                audio, apple, List.of(headphones));

        seedProduct(
                "Zara Essential Cotton Tee",
                "zara-essential-cotton-tee",
                "Heavyweight 100% organic combed cotton t-shirt with a relaxed modern silhouette for everyday comfort.",
                80,
                new BigDecimal("29.99"),
                "https://picsum.photos/seed/zara-cotton-tee/600/600",
                List.of(
                        "https://picsum.photos/seed/zara-tee-1/600/600",
                        "https://picsum.photos/seed/zara-tee-2/600/600"),
                4.5, 67,
                clothes, zara, List.of(tshirts));

        seedProduct(
                "Zara Tailored Denim Jacket",
                "zara-tailored-denim-jacket",
                "Classic mid-wash structured denim jacket with brushed metal buttons and twin chest flap pockets.",
                35,
                new BigDecimal("89.99"),
                "https://picsum.photos/seed/zara-denim-jacket/600/600",
                List.of(
                        "https://picsum.photos/seed/zara-jacket-1/600/600",
                        "https://picsum.photos/seed/zara-jacket-2/600/600"),
                4.6, 54,
                clothes, zara, List.of(jackets));

        seedProduct(
                "Nike Air Zoom Pegasus 41",
                "nike-air-zoom-pegasus-41",
                "Responsive ReactX foam midsole paired with dual Air Zoom units for energized daily road running.",
                45,
                new BigDecimal("139.99"),
                "https://picsum.photos/seed/nike-pegasus-41/600/600",
                List.of(
                        "https://picsum.photos/seed/nike-pegasus-1/600/600",
                        "https://picsum.photos/seed/nike-pegasus-2/600/600"),
                4.7, 189,
                shoes, nike, List.of(runningShoes));

        seedProduct(
                "Adidas Ultraboost Light",
                "adidas-ultraboost-light",
                "Lightest Boost cushioning ever built with a breathable Primeknit upper and Continental rubber outsole.",
                50,
                new BigDecimal("179.99"),
                "https://picsum.photos/seed/adidas-ultraboost/600/600",
                List.of(
                        "https://picsum.photos/seed/adidas-ub-1/600/600",
                        "https://picsum.photos/seed/adidas-ub-2/600/600"),
                4.6, 134,
                shoes, adidas, List.of(runningShoes));

        seedProduct(
                "Apple Watch Ultra 2",
                "apple-watch-ultra-2",
                "Rugged 49mm titanium case, 3000-nit sapphire display, precision dual-frequency GPS, and 36-hour battery.",
                20,
                new BigDecimal("799.00"),
                "https://picsum.photos/seed/apple-watch-ultra-2/600/600",
                List.of(
                        "https://picsum.photos/seed/watch-ultra-1/600/600",
                        "https://picsum.photos/seed/watch-ultra-2/600/600"),
                4.9, 175,
                watches, apple, List.of(smartwatches));

        seedProduct(
                "Samsung Bespoke Espresso Bar",
                "samsung-bespoke-espresso-bar",
                "15-bar Italian pump espresso machine with integrated conical burr grinder and silky steam wand.",
                18,
                new BigDecimal("499.00"),
                "https://picsum.photos/seed/espresso-bar/600/600",
                List.of(
                        "https://picsum.photos/seed/espresso-1/600/600",
                        "https://picsum.photos/seed/espresso-2/600/600"),
                4.4, 41,
                homeKitchen, samsung, List.of(coffeeMakers));

        // 5. Demo Accounts (passwords match Angular regex: starts with capital letter, 6+ chars)
        seedUser("Admin User", "admin@freshcart.com", "Admin123", "01000000001", Role.ADMIN);
        seedUser("Ahmed Ali", "ahmed@freshcart.com", "Password1", "01012345678", Role.USER);

        log.info("FreshCart DataSeeder complete.");
    }

    private Category seedCategory(String name, String slug, String image) {
        Optional<Category> existing = categoryRepository.findAll().stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst();

        if (existing.isPresent()) {
            Category cat = existing.get();
            if (cat.getImage() != null && cat.getImage().contains("example.com")) {
                cat.setImage(image);
                return categoryRepository.saveAndFlush(cat);
            }
            return cat;
        }

        return categoryRepository.saveAndFlush(Category.builder()
                .name(name)
                .slug(slug)
                .image(image)
                .build());
    }

    private Brand seedBrand(String name, String slug, String image) {
        Optional<Brand> existing = brandRepository.findAll().stream()
                .filter(b -> b.getName().equalsIgnoreCase(name))
                .findFirst();

        if (existing.isPresent()) {
            Brand brand = existing.get();
            if (brand.getImage() != null && brand.getImage().contains("example.com")) {
                brand.setImage(image);
                return brandRepository.saveAndFlush(brand);
            }
            return brand;
        }

        return brandRepository.saveAndFlush(Brand.builder()
                .name(name)
                .slug(slug)
                .image(image)
                .build());
    }

    private SubCategory seedSubCategory(String name, String slug, Category category) {
        return subCategoryRepository.findAll().stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseGet(() -> subCategoryRepository.saveAndFlush(SubCategory.builder()
                        .name(name)
                        .slug(slug)
                        .category(category)
                        .build()));
    }

    private Product seedProduct(
            String title,
            String slug,
            String description,
            int quantity,
            BigDecimal price,
            String imageCover,
            List<String> images,
            double ratingsAverage,
            int ratingsQuantity,
            Category category,
            Brand brand,
            List<SubCategory> subCategories) {

        Optional<Product> existing = productRepository.findAll().stream()
                .filter(p -> p.getTitle().equalsIgnoreCase(title))
                .findFirst();

        if (existing.isPresent()) {
            Product product = existing.get();
            if (product.getImagecover() != null && product.getImagecover().contains("example.com")) {
                product.setImagecover(imageCover);
                product.setImages(new ArrayList<>(images));
                product.setRatingsaverage(ratingsAverage);
                product.setRatingsquantity(ratingsQuantity);
                product.setBrand(brand);
                return productRepository.saveAndFlush(product);
            }
            return product;
        }

        return productRepository.saveAndFlush(Product.builder()
                .title(title)
                .slug(slug)
                .description(description)
                .quantity(quantity)
                .price(price)
                .imagecover(imageCover)
                .images(new ArrayList<>(images))
                .ratingsaverage(ratingsAverage)
                .ratingsquantity(ratingsQuantity)
                .category(category)
                .brand(brand)
                .subcategories(new ArrayList<>(subCategories))
                .build());
    }

    private void seedUser(String name, String email, String rawPassword, String phone, Role role) {
        if (!userRepository.existsByEmailIgnoreCase(email)) {
            userRepository.saveAndFlush(User.builder()
                    .name(name)
                    .email(email)
                    .password(passwordEncoder.encode(rawPassword))
                    .phone(phone)
                    .role(role)
                    .build());
        }
    }
}
