
class Main {
    public static void main(String[] args) {
        //Array
        int x =10;
        int y = 20;
        int z =30;
        int[] numbers ={10,20,30};
        int[] number = new int[4]; // تحديد الحجم اولا. 
        System.out.println(number[2]);//القيم الافتراضية تكون صفر
        System.out.println(numbers[1]);
        //انشاء مصفوفة نصوص
        String[] names ={"Sama", "Sara", "Lama"};
        //انشاء مصفوفة boolean 
        boolean[] answers={true, false, true};
        //تغيير العناصر
        numbers[1]=100;
        System.out.println(numbers[1]);
        //طول المصفوفة
        System.out.println(numbers.length);
        
        
    }
}