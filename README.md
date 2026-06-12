# 🛒 Cartify - Enterprise E-Commerce Platform

Cartify is a modern, full-stack e-commerce application built with Java, Spring Boot, and Thymeleaf. It features a complete shopping experience from user authentication to product checkout using real-world integrations like Razorpay for payments, Twilio for SMS OTPs, and Cloudinary for image hosting.

## 🛠️ Tech Stack
- **Backend:** Java 17, Spring Boot, Spring Security, Spring Data JPA
- **Frontend:** HTML5, CSS3, JavaScript, Thymeleaf
- **Database:** MySQL
- **Integrations:** 
  - **Razorpay** (Payment Gateway)
  - **Cloudinary** (Image Uploads/CDN)
  - **Twilio** (SMS OTP Verification)
  - **JavaMailSender** (Email Notifications)

## 📁 Project Structure & File Information
Here is a breakdown of the core directories and what they contain.

```text
Cartify/
├── src/main/java/com/m15/cartify/
│   ├── CartifyApplication.java       # Main Spring Boot application runner
│   ├── config/                      # Contains MySecurityConfiguration for route protection & auth
│   ├── controller/                  # Handles incoming HTTP requests (AdminController, UserController, ViewController)
│   ├── dao/                         # Custom Data Access Objects for complex DB queries
│   ├── dto/                         # Data Transfer Objects (PasswordDto, ProductDto, UserDto)
│   ├── entity/                      # Hibernate database tables (User, Product, CartItem, Order)
│   ├── repository/                  # Spring Data JPA interfaces for database CRUD operations
│   ├── security/                    # CustomUserDetails & CustomUserDetailService for Spring Security
│   ├── service/                     # Core business logic (UserService, AdminService)
│   └── util/                        # Helper classes (CloudinaryHelper for images, OtpSender for SMS)
│
├── src/main/resources/
│   ├── application.properties       # Environment variables, DB credentials, API keys
│   ├── static/                      # Static assets like custom CSS, JS, and Images
│   └── templates/                   # Thymeleaf HTML views (home.html, cart.html, login.html, etc.)
│
└── pom.xml                          # Maven configuration managing all project dependencies
```

## 🚀 How the Project Started (Core Features)
The foundation of Cartify was built using a standard MVC (Model-View-Controller) architecture:
1. **User Authentication:** Secured with Spring Security. Users register, receive an OTP via Twilio/Email, and log in securely.
2. **Product Management:** Admins can add, edit, and delete products. Images are uploaded directly to Cloudinary, and the secure URL is saved in the MySQL database.
3. **Shopping Cart:** Users can browse products and add them to their cart. The cart is tied to the active user session.
4. **Checkout & Orders:** Users proceed to checkout, where a Razorpay order is generated. Upon successful payment, the `CartItems` are converted into an `Order` with `OrderItems`, and the cart is cleared.

---

## 📈 Advanced Features Roadmap & Implementation Guide
Here is the technical blueprint detailing how the 8 advanced operations are built into the codebase:

### 1. Wishlist (Save for Later) ❤️
* **How it's done:** 
  * Create a `Wishlist` entity mapping `@OneToOne` to the `User`.
  * Create a `WishlistItem` entity mapping `@ManyToOne` to the `Product`.
  * Add a `WishlistController` to handle adding/removing items via a simple heart icon on `home.html`.

### 2. Product Reviews & Ratings ⭐
* **How it's done:** 
  * Create a `Review` entity containing an integer `rating` (1-5), `comment`, and `@ManyToOne` mapping to both `User` and `Product`.
  * In the `Product` entity, add a `@OneToMany` list of reviews.
  * In `ProductService`, calculate the average rating by iterating through the reviews and pass this dynamically to the Thymeleaf template.

### 3. Admin Analytics Dashboard 📊
* **How it's done:** 
  * Create an `admin-dashboard.html` template.
  * Use **Chart.js** in the frontend to draw graphs.
  * In `AdminController`, write custom `@Query` methods in `OrderRepository` to fetch data like `SELECT SUM(totalAmount) FROM orders WHERE MONTH(created_date) = ?` and pass this data to the frontend as JSON.

### 4. Advanced Search & Filtering 🔍
* **How it's done:** 
  * Update `ProductRepository` to extend `JpaSpecificationExecutor`.
  * Create a custom search endpoint in `ViewController` that accepts query parameters (e.g., `?category=Electronics&maxPrice=500`).
  * Return the filtered list to the `home.html` template.

### 5. Coupon & Promo Code System 🎟️
* **How it's done:** 
  * Create a `Coupon` entity (`code`, `discountPercentage`, `expiryDate`).
  * In the Checkout flow, add a field for the user to submit a code. 
  * The `OrderService` intercepts the cart total, applies the discount logic, and creates the Razorpay order with the new discounted price.

### 6. Order Status Tracking 📦
* **How it's done:** 
  * Create an `OrderStatus` Enum (`PROCESSING`, `SHIPPED`, `DELIVERED`).
  * Add this field to the `Order` entity.
  * Create an admin endpoint to update the status, and update `orders.html` with a CSS progress bar that changes based on the Enum value.

### 7. Downloadable PDF Invoices 📄
* **How it's done:** 
  * Add the `OpenPDF` or `iText` dependency to `pom.xml`.
  * Create a `PdfService` that takes an `Order` object and writes its details into a `Document` object, outputting a `ByteArrayInputStream`.
  * Create an endpoint `/order/invoice/{id}` that returns the PDF stream with the `application/pdf` content type.

### 8. User Profile Dashboard 👤
* **How it's done:** 
  * Create a `profile.html` Thymeleaf template.
  * Expand the `User` entity to include fields like `avatarUrl` and `phoneNumber`.
  * Allow the user to submit a multipart form to upload a new avatar to Cloudinary, updating their `User` record in the database.

---

## 💻 Getting Started (Local Setup)
1. **Clone the repository.**
2. **Configure Database:** Ensure MySQL is running on `localhost:3306`. The database schema will auto-generate via Hibernate.
3. **Environment Variables:** Update `application.properties` with your credentials:
   * MySQL Username/Password
   * Cloudinary URL
   * Twilio SID and Auth Token
   * Razorpay Key ID and Secret
   * Gmail App Password (for JavaMailSender)
4. **Run the Application:** 
   ```bash
   ./mvnw spring-boot:run
   ```
5. **Access the App:** Open a browser and navigate to `http://localhost:8080`.
