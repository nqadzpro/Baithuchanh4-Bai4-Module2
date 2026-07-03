import java.util.Random;
public class Main {
    public static void main(String[] args) {
        int[] numbers = new int[100000];
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(1000000);
        }
        StopWatch watch = new StopWatch();
        watch.start();
        SelectionSort.selectionSort(numbers);
        watch.stop();
        System.out.println("Thời gian thực thi: "
                + watch.getElapsedTime() + " ms");
    }
}