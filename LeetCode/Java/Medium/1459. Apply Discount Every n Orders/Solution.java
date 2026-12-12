class Cashier {

     HashMap<Integer, Integer> map=new HashMap<>();
     int discount;
     int n;
    public Cashier(int n, int discount, int[] products, int[] prices) {
       this.discount=discount;
       this.n=n;
        for(int i=0;i<products.length;i++){
            map.put(products[i], prices[i]);
        }
    }
    int call=0;
    int bill;
    public double getBill(int[] product, int[] amount) {
        int bill=0;
        for(int i=0;i<product.length;i++){
           bill+=amount[i]*map.get(product[i]);
        }
        call++;
        if(count(product)) return disc(bill, discount);
        return bill;
       
    }
       
       
       public static double disc(int bill, int discount){
            return bill*((100.0-discount)/100);
        }
        public  boolean count(int[] product){
            return call%n==0;
        }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */