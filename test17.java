class Main {
    public static void main(String[] args) {
        int number =4729;
        int count =0, sum=0;
        while(number>0)
            {
            sum+=number%10;
            number/=10;
            count++;
            }
        System.out.println(count);
        System.out.println(sum);
    }
} 