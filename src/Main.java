//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import  java.util.Random;
import algorithms.*;
void main() {
    int[] arr=Utils.generateRandomArray(10);
    System.out.println(Arrays.toString(arr));
    MergeSort mergeSort =new MergeSort();
    mergeSort.mergeSort(arr);
    System.out.println(Arrays.toString(arr));






}

