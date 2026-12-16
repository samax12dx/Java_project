class Main {
    public static void main(String[] args) {
        //الجمع والطرح والضرب والقسمة وباقي القسمة وزيادة واحد وطرح واحد
        int x = 10;
        int y = 3 ;
        int z = 5 ;
        int f = 4 ;
        System.out.println(x+y);
        System.out.println(x-y);
        System.out.println(x/y);
        System.out.println(x*y);
        System.out.println(x%y);
        z++;
        System.out.println(z);
        f--;
        System.out.println(f);
        System.out.println(f++); //لن تتغير القيمة لأنها خزنت العملية السابقة فقط
        System.out.println(++f); //اما هنا تحدث الزيادة قبل 
        // بالمختصر : x++ الزيادة تحدث بعد وكذلك في حالة النقصان اما  ++x تحدث الزيادة قبل وكذلك في حالة النقصان
        
    }
}