public class EvenOrOddCount {
    public static void main(String[] args) {
        int[] arr = {10, 21, 32, 43, 54, 65, 76};

        int even_count = 0;
        int odd_count = 0;

        for(int i=0; i<arr.length; i++){
            if(arr[i] %2 == 0){
                even_count++;
            }else{
                odd_count++;
            }
        }
        System.out.println("Odd numbers: " + odd_count);
        System.out.println("Even number: " + even_count);
    }
}
