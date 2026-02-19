# Math Calculator Application

A full-stack mathematical calculator application with a Java Spring Boot backend and a minimalist web frontend.

## Features

The application supports the following mathematical operations:

- **Basic Operations**: Addition, Subtraction, Multiplication, Division
- **Advanced Operations**: Power, Square Root, Modulo
- **Number Theory**: GCD (Greatest Common Divisor), LCM (Least Common Multiple), Factorial
- **Statistics**: Average (Mean), Maximum, Minimum

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- A modern web browser

## Project Structure

```
.
├── src/
│   ├── main/
│   │   ├── java/com/mathapp/
│   │   │   ├── MathCalculatorApplication.java
│   │   │   ├── controller/
│   │   │   │   └── MathController.java
│   │   │   └── model/
│   │   │       ├── MathRequest.java
│   │   │       └── MathResponse.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   │           ├── index.html
│   │           ├── styles.css
│   │           └── app.js
├── pom.xml
└── README.md
```

## Setup and Running

### 1. Build the Project

```bash
mvn clean install
```

### 2. Run the Application

```bash
mvn spring-boot:run
```

The backend server will start on `http://localhost:8081`

### 3. Access the Frontend

Open your web browser and navigate to:
```
http://localhost:8081
```

## Usage

1. **Select an Operation**: Choose from the dropdown menu (Addition, Subtraction, Multiplication, etc.)
2. **Enter Numbers**: Input your numbers separated by commas (e.g., `10, 20, 30`)
3. **Calculate**: Click the "Calculate" button or press Enter
4. **View Result**: The result will be displayed below with input details

### Examples

- **Addition**: Operation: `Addition`, Numbers: `10, 20, 30` → Result: `60`
- **GCD**: Operation: `GCD`, Numbers: `48, 18, 12` → Result: `6`
- **Power**: Operation: `Power`, Numbers: `2, 8` → Result: `256`
- **Square Root**: Operation: `Square Root`, Numbers: `25` → Result: `5`
- **Factorial**: Operation: `Factorial`, Numbers: `5` → Result: `120`

## API Endpoints

### POST `/api/math/calculate`

Calculate a mathematical operation.

**Request Body:**
```json
{
  "operation": "add",
  "numbers": [10, 20, 30]
}
```

**Response:**
```json
{
  "operation": "add",
  "inputs": [10, 20, 30],
  "result": 60,
  "success": true,
  "message": "Calculation successful"
}
```

**Supported Operations:**
- `add`, `addition`
- `subtract`, `subtraction`
- `multiply`, `multiplication`
- `divide`, `division`
- `power`, `exponent`
- `sqrt`, `square root`
- `modulo`, `mod`
- `gcd`
- `lcm`
- `factorial`
- `average`, `mean`
- `max`
- `min`

## Technologies Used

- **Backend**: Java 17, Spring Boot 3.2.0
- **Frontend**: HTML5, CSS3, JavaScript (Vanilla)
- **Build Tool**: Maven
- **Server**: Embedded Tomcat (Spring Boot)

## Development

### Running in Development Mode

The application uses Spring Boot's embedded server, so no additional server setup is required. The frontend files are served as static resources from `src/main/resources/static/`.

### Building a JAR

To create an executable JAR file:

```bash
mvn clean package
```

Then run:

```bash
java -jar target/math-calculator-1.0.0.jar
```

## License

This project is open source and available for educational purposes.
