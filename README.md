# Dispatch Load Balancer - Spring Boot Application

A Spring Boot application that optimizes the allocation of delivery orders to a fleet of vehicles based on their locations. The application uses the Haversine distance formula to calculate distances between coordinates and implements an intelligent dispatch optimization algorithm.

## Features

- **Priority-based Order Assignment**: Orders are assigned based on priority (HIGH → MEDIUM → LOW)
- **Load Balancing**: Distributes orders across vehicles while respecting capacity constraints
- **Distance Optimization**: Minimizes total travel distance using Haversine formula
- **RESTful API**: Comprehensive REST endpoints for managing orders, vehicles, and dispatch plans
- **Data Validation**: Robust input validation with detailed error messages
- **Comprehensive Testing**: Unit tests, integration tests, and high test coverage
- **H2 Database**: In-memory database for development and testing

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database**
- **Maven**
- **JUnit 5**
- **Mockito**

## Project Structure

```
src/
├── main/java/com/dispatch/
│   ├── controller/          # REST controllers
│   ├── dto/                # Data Transfer Objects
│   ├── exception/          # Global exception handling
│   ├── model/              # Entity classes
│   ├── repository/         # Data access layer
│   ├── service/            # Business logic layer
│   └── util/               # Utility classes
├── main/resources/          # Configuration files
└── test/java/com/dispatch/  # Test classes
```

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd BE_ASSIGNMENT_LOAD_BALANCER
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Access H2 Database Console

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:dispatchdb`
- Username: `sa`
- Password: `password`

## API Documentation

### Base URL
```
http://localhost:8080/api/dispatch
```

### 1. Submit Delivery Orders

**Endpoint:** `POST /api/dispatch/orders`

**Request Body:**
```json
{
  "orders": [
    {
      "orderId": "ORD001",
      "latitude": 28.6139,
      "longitude": 77.2090,
      "address": "Connaught Place, Delhi, India",
      "packageWeight": 15,
      "priority": "HIGH"
    }
  ]
}
```

**Response:**
```json
{
  "message": "Delivery orders accepted.",
  "status": "success"
}
```

### 2. Submit Fleet Details

**Endpoint:** `POST /api/dispatch/vehicles`

**Request Body:**
```json
{
  "vehicles": [
    {
      "vehicleId": "VEH001",
      "capacity": 100,
      "currentLatitude": 28.7041,
      "currentLongitude": 77.1025,
      "currentAddress": "Karol Bagh, Delhi, India"
    }
  ]
}
```

**Response:**
```json
{
  "message": "Vehicle details accepted.",
  "status": "success"
}
```

### 3. Get Optimized Dispatch Plan

**Endpoint:** `GET /api/dispatch/plan`

**Response:**
```json
{
  "dispatchPlan": [
    {
      "vehicleId": "VEH001",
      "totalLoad": 15,
      "totalDistance": "5.23 km",
      "assignedOrders": [
        {
          "orderId": "ORD001",
          "latitude": 28.6139,
          "longitude": 77.2090,
          "address": "Connaught Place, Delhi, India",
          "packageWeight": 15,
          "priority": "HIGH"
        }
      ]
    }
  ]
}
```

### 4. Additional Endpoints

- `GET /api/dispatch/orders` - Get all orders
- `GET /api/dispatch/vehicles` - Get all vehicles
- `GET /api/dispatch/orders/unassigned` - Get unassigned orders
- `GET /api/dispatch/orders/priority/{priority}` - Get orders by priority
- `GET /api/dispatch/vehicles/{vehicleId}/orders` - Get orders assigned to a vehicle
- `POST /api/dispatch/plan/regenerate` - Regenerate dispatch plan
- `DELETE /api/dispatch/reset` - Reset all assignments

## Testing

### Run All Tests
```bash
mvn test
```

### Run Tests with Coverage Report
```bash
mvn test jacoco:report
```

Coverage report will be generated in `target/site/jacoco/index.html`

### Test Categories

- **Unit Tests**: Service layer, utility classes
- **Integration Tests**: Controller endpoints, complete API flow
- **Repository Tests**: Data access layer

## Algorithm Details

### Dispatch Optimization Algorithm

1. **Priority Sorting**: Orders are sorted by priority (HIGH → MEDIUM → LOW)
2. **Load Balancing**: Vehicles are sorted by current load (ascending)
3. **Assignment Logic**: For each order, find the best vehicle based on:
   - Available capacity
   - Distance to order location
   - Current vehicle load (load balancing factor)
4. **Distance Calculation**: Uses Haversine formula for accurate Earth distance calculation

### Haversine Formula

The application uses the Haversine formula to calculate the great-circle distance between two points on a sphere (Earth):

```
a = sin²(Δφ/2) + cos(φ1) × cos(φ2) × sin²(Δλ/2)
c = 2 × atan2(√a, √(1−a))
d = R × c
```

Where:
- φ = latitude
- λ = longitude
- R = Earth's radius (6,371 km)

## Sample Data

### Sample Orders (Delhi Region)
```json
[
  {
    "orderId": "ORD001",
    "latitude": 28.6139,
    "longitude": 77.2090,
    "address": "Connaught Place, Delhi, India",
    "packageWeight": 15,
    "priority": "HIGH"
  },
  {
    "orderId": "ORD002",
    "latitude": 28.7041,
    "longitude": 77.1025,
    "address": "Karol Bagh, Delhi, India",
    "packageWeight": 20,
    "priority": "MEDIUM"
  }
]
```

### Sample Vehicles
```json
[
  {
    "vehicleId": "VEH001",
    "capacity": 100,
    "currentLatitude": 28.7041,
    "currentLongitude": 77.1025,
    "currentAddress": "Karol Bagh, Delhi, India"
  },
  {
    "vehicleId": "VEH002",
    "capacity": 80,
    "currentLatitude": 28.5355,
    "currentLongitude": 77.3910,
    "currentAddress": "Sector 18, Noida, Uttar Pradesh, India"
  }
]
```

## Error Handling

The application provides comprehensive error handling:

- **Validation Errors**: Detailed field-level validation messages
- **Business Logic Errors**: Meaningful error messages for business constraints
- **System Errors**: Graceful handling of unexpected errors
- **HTTP Status Codes**: Appropriate HTTP status codes for different error types

## Performance Considerations

- **Efficient Algorithms**: Optimized dispatch algorithm with O(n log n) complexity
- **Database Indexing**: Proper database indexing for fast queries
- **Connection Pooling**: Optimized database connection management
- **Caching**: Strategic caching for frequently accessed data

## Monitoring and Logging

- **Structured Logging**: Comprehensive logging with different levels
- **Performance Metrics**: Built-in Spring Boot Actuator metrics
- **Error Tracking**: Detailed error logging for debugging

## Future Enhancements

- **Real-time Updates**: WebSocket support for real-time dispatch updates
- **Machine Learning**: ML-based route optimization
- **Multi-tenant Support**: Support for multiple organizations
- **Advanced Analytics**: Detailed reporting and analytics dashboard
- **Mobile API**: Mobile-optimized API endpoints

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## License

This project is licensed under the MIT License.

## Support

For questions or support, please contact the development team or create an issue in the repository.
