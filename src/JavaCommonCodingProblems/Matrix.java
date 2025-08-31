package JavaCommonCodingProblems;

public class Matrix {


   public static void main(String[] args) {

       int[][] arr = {
               {0, 0, 1, 1},
               {0, 0, 0, 1},
               {0, 1, 1, 1}
       };

       int colsize = arr.length;
       int rowsize = arr[0].length;

       int i =0 ;
       int j = 0;
       int max = 0;
       int index = -1;

       int count = 0;
       while(i < colsize && j < rowsize){

           if(arr[i][j] == 1){

               count++;
           }

           j++;

           if(j == rowsize){

               if(count > max){

                   max = count;
                   index = i;
               }
               i++;
               j = 0;
               count = 0;

           }
       }
       System.out.println(index);
   }
}
