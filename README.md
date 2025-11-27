# Inventory Management RESTful API

A robust inventory management system built with Spring Boot, featuring JWT authentication, comprehensive CRUD operations, and Swagger documentation.

## Features

### Core Functionality
- **Product Management**: Complete CRUD operations for inventory products
- **Search & Pagination**: Efficient product search with paginated results
- **User Management**: User registration, authentication, and profile retrieval
- **JWT Authentication**: Secure token-based authentication system
- **Global Exception Handling**: Centralized error handling with custom exceptions
- **API Documentation**: Interactive Swagger/OpenAPI documentation

### Technical Stack
- **Framework**: Spring Boot
- **Security**: Spring Security + JWT (JSON Web Tokens)
- **Data Access**: Spring Data JPA
- **Code Simplification**: Lombok
- **API Documentation**: Swagger/OpenAPI
- **Testing**: JUnit (User Service unit tests implemented)
- **Java Version**: Java 21

## API Endpoints

### Authentication (`/auth`)
- `POST /auth/register` - Register a new user
- `POST /auth/login` - Authenticate and receive JWT token

### Products (`/api/v1/products`)
- `GET /api/v1/products` - Get all products (with pagination)
- `GET /api/v1/products/{id}` - Get product by ID
- `GET /api/v1/products/search` - Search products with pagination
- `POST /api/v1/products` - Create new product
- `PUT /api/v1/products/{id}` - Update existing product
- - `PATCH /api/v1/products/{id}` - Update existing product quantity
- `DELETE /api/v1/products/{id}` - Delete product

### Users (`/api/v1/users`)
- `GET /api/v1/users` - Get all users
- `GET /api/v1/users/{id}` - Get user by ID

## Getting Started

### Prerequisites
- Java 21
- Maven 3.6+
- MySQL/PostgreSQL (or your preferred database)

### Installation

1. Clone the repository
```bash
git clone <repository-url>
cd inventory-api
```

2. Configure database settings in `application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/inventory_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. Build the project
```bash
mvn clean install
```

4. Run the application
```bash
mvn spring-boot:run
```

5. Access Swagger documentation
```
http://localhost:8080/swagger-ui.html
```

## Testing

Currently implemented unit tests for User Service. Run tests with:

```bash
mvn test
```

## Architecture

### Controllers
- **ProductController**: Handles all product-related operations
- **AuthController**: Manages authentication (login/register)
- **UserController**: Handles user data retrieval

### Exception Handling
- Global exception handler for consistent error responses
- Custom exceptions for specific business logic scenarios

### Security
- Spring Security integration with JWT-based authentication
- Token generation on successful login
- Protected endpoints requiring valid JWT tokens
- Stateless session management

## Future Enhancements

### High Priority
1. **Input Validation**: Add comprehensive validation for all API inputs
2. **Database Optimization**: 
   - Introduce Category entity for product categorization
   - Create separate ProductName table to ensure consistency
   - Prevent duplicate products with variations in naming
3. **Expanded Testing**: 
   - Complete unit test coverage for all services
   - Integration tests for API endpoints
   - End-to-end testing scenarios

### Additional Improvements
- Frontend application development to consume the API
- Role-based access control (RBAC)
- Product inventory tracking and alerts
- Audit logging for all operations
- API rate limiting
- Caching layer for improved performance

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## Contact

mail: malak.essam3212@gmail.com

---

**Note**: This is an active development project.
