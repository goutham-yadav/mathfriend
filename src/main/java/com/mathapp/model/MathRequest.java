package com.mathapp.model;

public class MathRequest {
    private String operation;
    private double[] numbers;

    public MathRequest() {
    }

    public MathRequest(String operation, double[] numbers) {
        this.operation = operation;
        this.numbers = numbers;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public double[] getNumbers() {
        return numbers;
    }

    public void setNumbers(double[] numbers) {
        this.numbers = numbers;
    }
}
