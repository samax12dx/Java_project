class Main {
    public static void main(String[] args) {
        int [][] numbers={{10,20,30},{40,50,60},{70,80,90}};
        System.out.println(numbers[0][1]);
        System.out.println(numbers[2][0]);
        System.out.println("\n");
        for (int i =0; i<numbers.length; i++){
            for(int j=0; j<numbers[i].length; j++){
            System.out.println(numbers[i][j]);
               } 
        }
    }
}