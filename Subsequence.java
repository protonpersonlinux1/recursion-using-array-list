package arrayLIst;

import java.util.ArrayList;

public class Subsequence {

    public static void printSubsequence(int[] arr, int index, ArrayList<Integer> path ){
        if(index == arr.length){
            if(path.size() > 0){
                System.out.println(path);
            }
        }
        else{
            printSubsequence(arr, index + 1, path);

            path.add(arr[index]);

            printSubsequence(arr, index + 1, path);

            path.remove(path.size() - 1);

        }

    }
    public static void main(String[] args){

        int[] arr = {1, 2, 3};

        ArrayList<Integer> path = new ArrayList<>();

        printSubsequence(arr, 0, path);
    }
}
