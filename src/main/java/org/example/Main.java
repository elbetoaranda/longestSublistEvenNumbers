package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[] input = {1, 2, 4, 6, 3, 8, 10, 12, 14, 5};

        List<Integer> result = getLongestSublist(input);

        System.out.println(result);

    }

    public static List<Integer> getLongestSublist(int[] arr) {

        List<Integer> result = new ArrayList<>();

        if (arr == null || arr.length == 0) {
            return result;
        }

        int currentStart = 0;
        int currentLength = 0;

        int bestStart = -1;
        int bestLength = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 == 0) {

                if (currentLength == 0) {
                    currentStart = i;
                }

                currentLength++;

                if (currentLength > bestLength) {
                    bestLength = currentLength;
                    bestStart = currentStart;
                }

            } else {

                currentLength = 0;

            }
        }

        if (bestStart == -1) {
            return result;
        }

        for (int i = bestStart; i < bestStart + bestLength; i++) {
            result.add(arr[i]);
        }

        return result;
    }
}