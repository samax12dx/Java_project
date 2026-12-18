class Main {
    public static void main(String[] args) {
        int[] numbers={10,20,30,40};
        for(int i=0; i<numbers.length; i++){
            System.out.println(numbers[i]);
        }
        System.out.println("\n");
        for (int x : numbers){
            System.out.println(x);
        }
        
    }
}