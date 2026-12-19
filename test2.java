class Main {
    public static void main(String[] args) {
        String productCode = "LAP-2026";
        int quantity = 3;
        System.out.println("quantity= " +quantity );
        double unitPrice = 450.75;
        System.out.println("unitPrice= " +unitPrice );
        double totalPrice = 3*450.75;
        System.out.println(totalPrice);
        System.out.println(Math.sqrt(totalPrice));
        System.out.println(Math.round(unitPrice));
        boolean isDiscountApplied = (totalPrice>1000 && quantity >=2);
        if (isDiscountApplied){
            System.out.println(totalPrice-100);
        }
        
    }
} 