package com.company.Java17;

/**
 * Java 17 (LTS): Sealed Classes (standard, was preview in Java 15-16).
 * Sealed classes restrict which classes can extend/implement them.
 * This gives exhaustive knowledge of all subtypes — enabling better pattern matching.
 *
 * Before sealed classes, an interface could be implemented by any class anywhere,
 * making it impossible to know all subtypes at compile time.
 */
public class SealedClassesDemo {

    // sealed + permits: only these classes may implement Shape
    sealed interface Shape permits Circle, Rectangle, Triangle {
        double area();
    }

    // 'final' — cannot be extended further
    record Circle(double radius) implements Shape {
        public double area() { return Math.PI * radius * radius; }
    }

    // 'final' — cannot be extended further
    record Rectangle(double width, double height) implements Shape {
        public double area() { return width * height; }
    }

    // Records are implicitly final, so this branch cannot be extended
    record Triangle(double base, double height) implements Shape {
        public double area() { return 0.5 * base * height; }
    }

    // Sealed hierarchy for a payment domain
    sealed interface Payment permits CreditCard, DebitCard, BankTransfer {}
    record CreditCard(String cardNumber, double limit) implements Payment {}
    record DebitCard(String cardNumber, double balance) implements Payment {}
    record BankTransfer(String iban, String bankName) implements Payment {}

    static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5),
                new Rectangle(4, 6),
                new Triangle(3, 8)
        };

        for (Shape shape : shapes) {
            System.out.printf("%s area = %.2f%n", shape.getClass().getSimpleName(), shape.area());
        }

        Payment[] payments = {
                new CreditCard("4111-xxxx", 5000),
                new DebitCard("5500-xxxx", 1200),
                new BankTransfer("GB29NWBK...", "Barclays")
        };

        for (Payment payment : payments) {
            System.out.println(describePayment(payment));
        }
    }

    static String describePayment(Payment payment) {
        // Because Payment is sealed, the compiler knows all permitted types.
        // With pattern matching switch (Java 21), this can be exhaustive without default.
        if (payment instanceof CreditCard cc) {
            return "Credit card ending in " + cc.cardNumber().substring(cc.cardNumber().length() - 4)
                    + " with limit $" + cc.limit();
        } else if (payment instanceof DebitCard dc) {
            return "Debit card, balance $" + dc.balance();
        } else if (payment instanceof BankTransfer bt) {
            return "Bank transfer via " + bt.bankName();
        }
        throw new IllegalArgumentException("Unknown payment type"); // unreachable
    }
}
