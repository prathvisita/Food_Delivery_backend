🍔 Food Delivery Backend API

A RESTful backend service for an online food delivery application built with Java, Spring Boot, Spring Security (JWT), Hibernate/JPA, and MySQL.

🚀 Features

• Stateless Authentication & Security: User registration and login secured with Spring Security, JWT (OncePerRequestFilter), and BCrypt password hashing.
• Restaurant & Menu Management: Create, update, fetch, and manage restaurants, restaurant addresses, and menu items (Foods).
• User Cart Management: User-specific shopping carts supporting adding dishes, automatic quantity increments, decrements, and cleanup via JPA orphanRemoval.
• Transactional Order Checkout: Atomic order placement converting active CartItems into OrderItems, linking delivery addresses and payment methods, and clearing purchased items from the cart using @Transactional and Hibernate dirty checking.
• Clean DTO Validation: Request payload validation using Jakarta Bean Validation annotations (@NotNull, @NotBlank, @Email).

🛠️ Tech Stack

• Language: Java 21
• Framework: Spring Boot (Spring Web, Spring Data JPA, Spring Security, Spring Validation)
• Database: MySQL 8.0+
• ORM: Hibernate
• Authentication: JSON Web Tokens (jjwt)
• Build Tool: Maven
• Testing: Postman

🗂️ Database Architecture & Entities

The relational schema models bidirectional JPA associations with proper cascade and fetch strategies:
• Users ↔ Cart (@OneToOne): Each registered user has an active shopping cart.
• Users ↔ Orders (@OneToMany): Tracks customer order history.
• Users ↔ Address (@OneToMany): Stores saved customer delivery addresses.
• Restaurents ↔ Foods (@OneToMany): Links restaurants to their menu items.
• Cart ↔ CartItems (@OneToMany): Manages items and quantities in a user's active cart.
• Orders ↔ OrderItems (@OneToMany): Stores purchased items and quantities for placed orders.
• Orders ↔ Payments (@OneToOne): Tracks payment method and status per order.

🔌 Core API Endpoints


Authentication


Method	Endpoint	Description	Auth Required
POST
	/api/auth/register	Register a new user account	❌ No
POST
	/api/auth/login	Authenticate user and receive JWT token	❌ No


Restaurants & Menu


Method	Endpoint	Description	Auth Required
POST
	/api/v1/restaurent	Register a new restaurant with address	✅ Bearer Token
GET
	/api/v1/restaurent	Get all restaurants	✅ Bearer Token
GET
	/api/v1/restaurent/{id}	Get restaurant details by ID	✅ Bearer Token
PUT
	/api/v1/foods/rest-id/{id}	Update food item details	✅ Bearer Token


Cart & Orders


Method	Endpoint	Description	Auth Required
POST
	/api/v1/cart	Add a food item to the logged-in user's cart	✅ Bearer Token
GET
	/api/v1/cart	View items in the logged-in user's cart	✅ Bearer Token
DELETE
	/api/v1/cart/{cartItemId}	Decrement quantity or remove item from cart	✅ Bearer Token
POST
	/api/v1/orders	Place an order from cart items with delivery address	✅ Bearer Token


⚙️ Local Setup & Installation

1. Clone the repositorybash
git clone https://github.com
cd Food_Delivery_backend
Use code with caution.
2. Configure MySQL Database
Create a database in MySQL (e.g., food_delivery) and update src/main/resources/application.properties:properties
spring.datasource.url=jdbc:mysql://localhost:3306/food_delivery
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
Use code with caution.
3. Run the applicationbash
./mvnw spring-boot:run
Use code with caution.
4. Test with Postman
	• Register a user via POST /api/auth/register and log in via POST /api/auth/login to obtain a JWT token.
	• Pass the token in the Authorization header as Bearer <your_token> for all protected endpoints.

👨‍💻 Author

Prathviraj Sita
• GitHub: @prathvisita
