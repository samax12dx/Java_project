
class Main {
    public static void main(String[] args) {
        String customerName ="Sama";
     System.out.println("customerName: "+customerName.toUpperCase());
        int score = 0;
        String orderCode = "VIP-2026";
        System.out.println("orderCode: " + orderCode.toLowerCase());
        int quantity =4;
        System.out.println("quantity= "+quantity);
        double unitPrice =125.75;
        System.out.println("unitPrice= "+unitPrice);
        double totalPrice = quantity*unitPrice;
        System.out.println("totalPrice= "+totalPrice);
        int len = orderCode.length();
        System.out.println("orderCode length= "+len);
        if (len>=8) score+=40;
        System.out.println("score= "+score);
        char letter = orderCode.charAt(0);
        System.out.println("the first letter from orderCode :" + letter);
        if (letter=='V') score+=30; 
        System.out.println("new score = " +score);
        if (quantity>=3&&totalPrice>400)totalPrice-=50;
        long newtotalPrice=Math.round(totalPrice);
        System.out.println("new totalPrice= "+newtotalPrice);
        if(score ==100) {
            System.out.println("Customer Level : Silver");
        }
        else {
            System.out.println("Customer Level : Bronze");
        }
    
        
        
    }
}