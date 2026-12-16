class Main {
    public static void main(String[] args) {
        //جافا تفرق بين الأحرف الكبيرة والصغيرة
        int age = 20;
        int Age = 30;
        int AGE = 40;
        //هذه متغيرات مختلفة عن بعضها البعض
        System.out.println(age);
        System.out.println(age+Age);
        //يمكن للمتغير ان يبدأ ب_او رمز ولكن لا يمكن أن يبدأ برقم او ان يكون هنالك مسافة
        AGE = 15;
        System.out.println(AGE);
        //تغيير قيمة المتغير
        final int x = 10;
        x = 8;
        System.out.println(x);
        //فاينل تمنع تغيير قيمة المتغير ف لو حاولنا الطباعة ستظهر رسالة خطأ
        
        
        
    }
}