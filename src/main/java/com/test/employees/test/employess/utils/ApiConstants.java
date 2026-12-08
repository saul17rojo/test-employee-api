package com.test.employees.test.employess.utils;

public final class ApiConstants {


    private ApiConstants() {}

    // --- GET ALL ---
    public static final String GET_ALL_SUMMARY = "Get all employees";
    public static final String GET_ALL_DESC = "Retrieves a list of all registered employees";
    public static final String GET_ALL_OK = "Employees retrieved successfully";

    // --- GET BY ID ---
    public static final String GET_BY_ID_SUMMARY = "Get employee by ID";
    public static final String GET_BY_ID_DESC = "Retrieves an employee using their unique ID";
    public static final String GET_BY_ID_OK = "Employee retrieved successfully";
    public static final String GET_BY_ID_404 = "Employee not found";

    // --- SEARCH BY NAME ---
    public static final String SEARCH_SUMMARY = "Search employees by name";
    public static final String SEARCH_DESC = "Searches employees by first name, middle name, paternal last name, or maternal last name";
    public static final String SEARCH_OK = "Search completed successfully";

    // --- CREATE (POST) ---
    public static final String CREATE_SUMMARY = "Create a new employee";
    public static final String CREATE_DESC = "Registers a new employee in the system";
    public static final String CREATE_OK = "Employee created successfully";
    public static final String CREATE_400 = "Invalid employee data";

    // --- CREATE BATCH (POST) ---
    public static final String CREATE_BATCH_SUMMARY = "Create multiple employees";
    public static final String CREATE_BATCH_DESC = "Registers multiple employees in a single request";
    public static final String CREATE_BATCH_OK = "Employees created successfully";

    // --- UPDATE (PUT) ---
    public static final String UPDATE_SUMMARY = "Update an employee";
    public static final String UPDATE_DESC = "Updates the information of an existing employee using their ID";
    public static final String UPDATE_OK = "Employee updated successfully";

    // --- DELETE ---
    public static final String DELETE_SUMMARY = "Delete an employee";
    public static final String DELETE_DESC = "Deletes an existing employee using their unique ID";
    public static final String DELETE_OK = "Employee deleted successfully";

    // --- ERROR ---
    public static final String ERROR_500 = "Internal server error";
}