class Cashier {
    int count = 0, n = -1, discount = 0;
    Map<Integer, Integer> map = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        int len = products.length;

        for(int i = 0; i < len; i++) {
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double sum = 0;
        int len = product.length;

        for(int i = 0; i < len; i++) {
            sum += map.get(product[i]) * amount[i];
        }

        count++;
        if(count % n == 0) {
            return sum / 100 * (100 - discount);
        }

        return sum;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */