public class Main {
    public static void main(String[] args) {
        //And, Or, Not
        int age = 20;
        boolean x = true;
        System.out.println(age>=18 && age <=30);
        System.out.println(age<18 || age > 60);
        System.out.println(!x);
//and تتوقف عن فحص الشرط الثاني إذا كان الأول خطأ
// or تتوقف عن فحص الشرط الثاني إذا كان الأول صحيح
System.out.println(age >21 && ++age >21);
System.out.println(age) ;
        
    }
}