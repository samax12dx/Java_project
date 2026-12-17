public class Main {
    public static void main(String[] args) { 
        for (int i=1; i<=2; i++){
            for (int j =1; j<=3;j++){
            System.out.println(i+" "+j);
        }
        }
        System.out.println("\n");
        // break statement
        for (int v = 1; v<=5; v++){
            if(v==3) {
                break; //تتوقف الحلقة كاملة
            }
            System.out.println(v);
        }
        System.out.println("\n");
        //continue statment
        for (int g =1; g<=5; g++){
            if (g==3) {
                continue ;//تتخطى الرقم وتكمل ما بعده
            }
            System.out.println(g);
        }
        
        }
    }
