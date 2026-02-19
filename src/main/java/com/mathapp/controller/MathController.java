package com.mathapp.controller;

import com.mathapp.model.MathRequest;
import com.mathapp.model.MathResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/math")
@CrossOrigin(origins = "*")
public class MathController {

    @PostMapping("/calculate")
    public MathResponse calculate(@RequestBody MathRequest request) {
        String operation = request.getOperation();
        double[] numbers = request.getNumbers();
        
        MathResponse response = new MathResponse();
        response.setOperation(operation);
        response.setInputs(numbers);
        
        try {
            double result = performOperation(operation, numbers);
            response.setResult(result);
            response.setSuccess(true);
            response.setMessage("Calculation successful");
        } catch (IllegalArgumentException e) {
            response.setSuccess(false);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setSuccess(false);
            response.setMessage("Error: " + e.getMessage());
        }
        
        return response;
    }

    private double performOperation(String operation, double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("No numbers provided");
        }

        switch (operation.toLowerCase()) {
            case "add":
            case "addition":
                return add(numbers);
            
            case "subtract":
            case "subtraction":
                if (numbers.length < 2) {
                    throw new IllegalArgumentException("Subtraction requires at least 2 numbers");
                }
                return subtract(numbers);
            
            case "multiply":
            case "multiplication":
                return multiply(numbers);
            
            case "divide":
            case "division":
                if (numbers.length < 2) {
                    throw new IllegalArgumentException("Division requires at least 2 numbers");
                }
                return divide(numbers);
            
            case "gcd":
                if (numbers.length < 2) {
                    throw new IllegalArgumentException("GCD requires at least 2 numbers");
                }
                return gcd(numbers);
            
            case "lcm":
                if (numbers.length < 2) {
                    throw new IllegalArgumentException("LCM requires at least 2 numbers");
                }
                return lcm(numbers);
            
            case "power":
            case "exponent":
                if (numbers.length < 2) {
                    throw new IllegalArgumentException("Power requires base and exponent");
                }
                return Math.pow(numbers[0], numbers[1]);
            
            case "sqrt":
            case "square root":
                if (numbers.length < 1) {
                    throw new IllegalArgumentException("Square root requires a number");
                }
                if (numbers[0] < 0) {
                    throw new IllegalArgumentException("Cannot calculate square root of negative number");
                }
                return Math.sqrt(numbers[0]);
            
            case "modulo":
            case "mod":
                if (numbers.length < 2) {
                    throw new IllegalArgumentException("Modulo requires 2 numbers");
                }
                if (numbers[1] == 0) {
                    throw new IllegalArgumentException("Cannot divide by zero");
                }
                return numbers[0] % numbers[1];
            
            case "factorial":
                if (numbers.length < 1) {
                    throw new IllegalArgumentException("Factorial requires a number");
                }
                if (numbers[0] < 0 || numbers[0] != Math.floor(numbers[0])) {
                    throw new IllegalArgumentException("Factorial requires a non-negative integer");
                }
                return factorial((long) numbers[0]);
            
            case "average":
            case "mean":
                return average(numbers);
            
            case "max":
                return max(numbers);
            
            case "min":
                return min(numbers);
            
            default:
                throw new IllegalArgumentException("Unknown operation: " + operation);
        }
    }

    private double add(double[] numbers) {
        double sum = 0;
        for (double num : numbers) {
            sum += num;
        }
        return sum;
    }

    private double subtract(double[] numbers) {
        double result = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            result -= numbers[i];
        }
        return result;
    }

    private double multiply(double[] numbers) {
        double product = 1;
        for (double num : numbers) {
            product *= num;
        }
        return product;
    }

    private double divide(double[] numbers) {
        double result = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] == 0) {
                throw new IllegalArgumentException("Cannot divide by zero");
            }
            result /= numbers[i];
        }
        return result;
    }

    private double gcd(double[] numbers) {
        long result = Math.round(Math.abs(numbers[0]));
        for (int i = 1; i < numbers.length; i++) {
            result = gcd(result, Math.round(Math.abs(numbers[i])));
        }
        return result;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private double lcm(double[] numbers) {
        long result = Math.round(Math.abs(numbers[0]));
        for (int i = 1; i < numbers.length; i++) {
            long num = Math.round(Math.abs(numbers[i]));
            result = (result * num) / gcd(result, num);
        }
        return result;
    }

    private double factorial(long n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        long result = 1;
        for (long i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    private double average(double[] numbers) {
        return add(numbers) / numbers.length;
    }

    private double max(double[] numbers) {
        double max = numbers[0];
        for (double num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    private double min(double[] numbers) {
        double min = numbers[0];
        for (double num : numbers) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }
}
