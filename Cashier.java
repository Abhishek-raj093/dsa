import java.util.*;

class Cashier {
    int n;
    int discount;
    int customerNumber = 1;
    boolean applyDiscount = false;
    int[] productPrices = new int[200001];

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; i++) {
            this.productPrices[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += productPrices[product[i]] * amount[i];
        }

        applyDiscount = customerNumber % n == 0;

        if (applyDiscount) {
            total = total * (100 - discount) / 100.0;
        }

        customerNumber++;

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */