public class Main {
    public static void main(String[] args) { 
        //while 
        int i = 1;
        while (i<=5) {
            System.out.println(i);
        i++;
        }
        // اذا ازلنا i++ يطبع واحد مرات لا نهائية لان القيمة لا تتغير
        // Do while 
        System.out.println("\n");
        int s = 1;
        do {
            System.out.println(s);
            s++; } 
            while (s<=5);
        System.out.println("\n");
        // توضيح للفرق بين while و Do while 
        // while تطبع فقط عندما يتحقق الشرط
        // Do while تطبع ثم تنظر إلى الشرط يعني حتى لو الشرط غلط بتطبع الجملة
        
        }
    }
