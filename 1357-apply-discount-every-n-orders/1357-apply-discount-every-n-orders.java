class Cashier {
    Map<Integer, Integer> stock = new HashMap<>();
    int customer_number =0;
    int n,discount;


    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;i++){
            stock.put(products[i],prices[i]);
        }
        
    }
    
    public double getBill(int[] product, int[] amount) {
        customer_number++;
        double bill=0;

        for(int i=0; i<product.length; i++){
            bill=bill + stock.get(product[i]) * amount[i];
        }

        if(customer_number==n){
            customer_number=0;
            bill = bill * ((100 - discount) / 100.0);
        }
        return bill;
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */