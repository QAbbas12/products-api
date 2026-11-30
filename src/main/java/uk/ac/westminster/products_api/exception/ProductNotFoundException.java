package uk.ac.westminster.products_api.exception;

// Unchecked: it extends RuntimeException, so nothing is forced
// to declare throws and no caller is forced to catch it.
// It carries domain meaning and says nothing about HTTP.
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}