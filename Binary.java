import java.util.*;
public class Binary {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the number of arrays: ");
        int n = scn.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++){
            arr[i] = scn.nextInt();
        }
        System.out.println("Enter the element to search: ");
        int x = scn.nextInt();

        Binary ob = new Binary();
        int result = ob.binary(arr, x);

        if(result == -1){
            System.out.println("element is not present");
        }
        else{
            System.out.println("yes: " + result);
        }

    }

    int binary(int arr[], int x){
        int l = 0, r = arr.length - 1;
        while(l <= r){
            int m = 1 + (r - 1) / 2;

            if(arr[m] == x){
                return m;
            }

            if(arr[m] < x){
                l = m + 1;
            }

            else{
                r = m-1;
            }
        }
        return - 1;
    }
}
