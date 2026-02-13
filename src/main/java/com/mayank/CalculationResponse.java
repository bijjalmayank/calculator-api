package com.mayank;

public class CalculationResponse {

    private String operation;
    private int result;

    public CalculationResponse(String operation, int result) {
        this.operation = operation;
        this.result = result;
    }

    public String getOperation() {
        return operation;
    }

    public int getResult() {
        return result;
    }
}
