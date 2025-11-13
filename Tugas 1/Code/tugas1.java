
import java.util.Arrays;

public class tugas1{
    public static void main(String [] args){

        int[]  data= {30, 87, 90, 3, 1, 50, 23, 4,25, 23, 40, 35, 47, 2 ,33};
       /*  for (int i = 0 ;i<= data.length-1; i++){
            System.out.print(data[i] + " ");
        }*/

        //No. 1 sortir data
        Arrays.sort(data);

         for(int i:data){
            System.out.print( i + " ");
         }

        //No 2. Tentukan average
        int sum = 0;
        int n =0;
        for(int i = 0; i<= data.length -1;i++){
            sum += data[i];
            n = i;
        }
        

        int avg = sum/n;
        System.out.println(avg);

        //No 3. Hitung Nilai Maximal dan Minimum
        //MAX
        int max =0;
        for(int i = 0; i<= data.length -1;i++){
            int buffer = data[0];

            if(data[i]> buffer){
                max = data[i];
            }
            else{
                continue;
            }
        }
        System.out.println(max);
        //MIN
        int min = 0;
        for(int i =0;i<=data.length-1;i++){
            int buffer = data[2];

            if(data[i]<buffer){
                min = data[i];
            }
            else{
                continue;
            }
        }
        System.out.println(min);

        //NO 4. Ganjil dan Prima
        //Ganjil
        int totalganjil = 0;
        for (int i = 0; i < data.length-1; i++) {
            if (data[i] % 2 != 0) {
                totalganjil++;
            }
        }
        int[] ganjil =new int[totalganjil];
        
        int indexganjil =0;
        for(int i =0; i<=data.length-1;i++){
            
            if ((data[i] % 2)==0){
                continue;
            }
            else{
                ganjil[indexganjil] = data[i];
                indexganjil++;
            }
        }
        System.out.println(totalganjil);
         for (int i = 0 ;i<= ganjil.length-1; i++){
            System.out.print(ganjil[i] + " ");
        }
        
        //Prima
       for (int i = 0; i < data.length; i++) {
            int number = data[i];

            
            if (isPrime(number)) {
                
                System.out.println(number);
            }
        }
        //array
        int baris = 3;
        int kolom = 5;
        int[][] array2D = new int[baris][kolom];

        
        int indexData = 0; 
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                array2D[i][j] = data[indexData];
                indexData++; 
            }
        }

       
        System.out.println("Hasil Array 2 Dimensi (3x5):");
        for (int i = 0; i < baris; i++) {
            
            System.out.println(Arrays.toString(array2D[i]));
        }




    }
    static boolean isPrime(int n){
        if(n<=1){
            return true;
        }
        for(int i =2 ;i<n;i++){
            if(n % i ==  0){
                return false;
            }
        }
        return true;
    }
}