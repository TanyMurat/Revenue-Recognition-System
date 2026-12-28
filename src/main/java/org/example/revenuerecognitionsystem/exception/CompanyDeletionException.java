package org.example.revenuerecognitionsystem.exception;

public class CompanyDeletionException extends RuntimeException {
    public CompanyDeletionException() {

        super("Company data cannot be deleted");
    }
}
