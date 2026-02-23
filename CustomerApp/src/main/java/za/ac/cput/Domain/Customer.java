package za.ac.cput.Domain;

public class Customer {

    private final String customerId;
    private final String firstName;
    private final String lastName;
    private final String emailAddress;

    private Customer(Builder builder) {
        this.customerId = builder.customerId;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.emailAddress = builder.emailAddress;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public static class Builder {
        public String customerId;
        private String customerID;
        private String firstName;
        private String lastName;
        public String emailAddress;

        public Builder setCustomerId(String customerId) {
            this.customerId = customerId;
            return this;
        }

        public Builder setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
    }

        public Builder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
}

        public Builder setEmailAddress(String emailAddress) {
            this.emailAddress = emailAddress;
            return this;
        }

        public Customer build() {
        return new Customer(this);
        }
    }

    @Override
    public String toString() {
           return "Customer{" + "customerId= '" + customerId + '\''
                   + ", firstName= '" + firstName + '\'' + ", lastName= '" + lastName + '\'' +
                   ", emailAddress= '" + emailAddress + '\'' + '}';
    }
}