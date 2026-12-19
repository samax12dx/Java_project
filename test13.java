class Main {
    public static void main(String[] args) {
        int units=240;
        if (units<=100){
            System.out.println(units*0.05);
        }
        else if (units<=200){
            System.out.println((100*0.05)+(units-100)*0.10);
        }
        else {
            System.out.println((100*0.05)+(100*0.10)+(units-200)*0.15);
        }
        
    }
} 