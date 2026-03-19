
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author minhn
 */
public class BubbleSortView {
    
private Scanner sc = new Scanner(System.in);

    // Nhập số phần tử
    public int inputNumber() {
        int n;
        do {
            System.out.print("Enter number of array: ");
            n = sc.nextInt();
        } while (n <= 0);
        return n;
    }

    // Hiển thị mảng
    public void displayArray(String message, int[] arr) {
        System.out.print(message);
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
