class Main {
    public static void main(String[] args) {
        int [][] numbers={{10,20,30},{40,50,60}} ;
        for (int[] row : numbers){
            for(int x:row){
                System.out.println(x);
            }
        }
        
    }
}