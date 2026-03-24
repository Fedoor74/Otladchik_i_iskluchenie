package org.example;

import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        try {
            BufferedReader f = new BufferedReader(new FileReader("src/main/resources/28140.txt"));

            String[] firstLine = f.readLine().split(" ");
            int s = Integer.parseInt(firstLine[0]);
            int n = Integer.parseInt(firstLine[1]);

            int[] a = new int[4000];
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(f.readLine());
            }
            f.close();

            int[] result = solve(s, n, a);
            System.out.println(result[0] + " " + result[1]);

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static int[] solve(int s, int n, int[] a) {
        int[] arr = Arrays.copyOf(a, n);
        sortArray(arr, n);

        int sum = 0;
        int maxi = 1;
        for (int i = 0; i < n; i++) {
            if (sum + arr[i] <= s) {
                sum = sum + arr[i];
                maxi = i + 1;
            }
        }

        int t = arr[maxi - 1];
        for (int i = maxi; i < n; i++) {
            if ((sum - t) + arr[i] <= s) {
                sum = sum - t + arr[i];
                t = arr[i];
            }
        }

        return new int[]{maxi, t};
    }

    public static void sortArray(int[] arr, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    int t = arr[i];
                    arr[i] = arr[j];
                    arr[j] = t;
                }
            }
        }
    }
}