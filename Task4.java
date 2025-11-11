public class Task4 {
    public static void main(String[] args) {
        Order order = new Order();
        order.setTotal(150.0);

        Shipping ground = new Ground();
        Shipping air = new Air();

        order.setShipping(ground);
        System.out.println("Cost with Ground: " + order.getShippingCost());

        order.setShipping(air);
        System.out.println("Cost with Air: " + order.getShippingCost());
    }
}

class Order {
    private double total;
    private Shipping shipping;

    public void setTotal(double t) { total = t; }
    public double getTotal() { return total; }
    public void setShipping(Shipping s) { shipping = s; }
    public double getShippingCost() { return shipping.getCost(this); }
}

interface Shipping {
    double getCost(Order order);
    String getDate(Order order);
}

class Ground implements Shipping {
    public double getCost(Order order) {
        if (order.getTotal() > 100) return 0;
        return Math.max(10, order.getTotal() * 0.5);
    }

    public String getDate(Order order) {
        return "5-7 business days";
    }
}

class Air implements Shipping {
    public double getCost(Order order) {
        return Math.max(50, order.getTotal() * 1.5);
    }

    public String getDate(Order order) {
        return "2-3 business days";
    }
}
