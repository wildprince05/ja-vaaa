public class SecondLargest{
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++){
            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            }else if(arr[i] > secondLargest && largest < arr[i]){
                secondLargest = arr[i];
            }
        }
        
        System.out.println("Second Largest: " + secondLargest);
    }
}