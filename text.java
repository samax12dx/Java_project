public class Main {
    public static void main(String[] args) {
        //java string
        String name = "Sama";
        String city = "Amman";
        System.out.println(name +" "+ city);
        //String length
        String txt = "Hello World";
        String text = "Hello world";
        System.out.println(txt.length());
        //تحسب طول
        System.out.println(txt.toUpperCase());
        //أحرف كبيرة
        System.out.println(txt.toLowerCase());
        //أحرف صغيرة
        System.out.println(txt.indexOf("World"));
        //اذا ما لقي النص المطلوب يرجع (-1)
        System.out.println(txt.contains("java"));
        //تبحث اذا النص يحتوي على كلمة معينة ويرجع true or false
        System.out.println(txt.endsWith("d"));
        System.out.println(txt.startsWith("H"));
        System.out.println(txt.charAt(6));
        System.out.println(txt.substring(0,5));
        System.out.println(txt.equals(text));
        //تهتم بحالة الاحرف
        System.out.println(txt.equalsIgnoreCase(text));
        //لا تهتم بحالة الاحرف
        
        
        
    }
}