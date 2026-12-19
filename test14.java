class Main {
    public static void main(String[] args) {
        double a=12,b=4;
        char op = '*';
        switch(op) {
            case '+' :
                System.out.println(a+b);
                break;
            case '-' :
                System.out.println(a-b);
                break;
            case '/' :
                if (b!=0 ) System.out.println(a/b);
                else System.out.println("cannot divide by zero");
                break;
            case '*' :
                System.out.println(a*b);
                break;
        
        default : 
            System.out.println("invalid op");
       } 
    }
} 