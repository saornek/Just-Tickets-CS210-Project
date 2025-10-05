package model;

public class CustomerUser implements User {
    private Customer customer;

    public CustomerUser(Customer customer) {
        this.customer = customer;
    }

    @Override
    public String getName() {
        return customer.getName();
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    public Customer getCustomer() {
        return customer;
    }
}
