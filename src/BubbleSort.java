/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author minhn
 */
public class BubbleSort {
  public static void main(String[] args) {

        BubbleSortView view = new BubbleSortView();
        BubbleSortModel model = new BubbleSortModel();

        // Function 1: input
        int n = view.inputNumber();

        // Generate array
        model.generateArray(n);

        // Display unsorted array
        view.displayArray("Unsorted array: ", model.getArray());

        // Sort
        model.bubbleSort();

        // Display sorted array
        view.displayArray("Sorted array: ", model.getArray());
    }
}
