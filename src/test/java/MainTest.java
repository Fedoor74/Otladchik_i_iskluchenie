
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.example.Main;

import java.util.Arrays;

public class MainTest {

    @Test
    @DisplayName("Сортировка массива из 5 элементов")
    public void testSortArray5Elements() {
        int[] arr = {5, 2, 8, 1, 9};
        Main.sortArray(arr, 5);

        assertArrayEquals(new int[]{1, 2, 5, 8, 9}, arr);
    }

    @Test
    @DisplayName("Сортировка уже отсортированного массива")
    public void testSortArrayAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        Main.sortArray(arr, 5);

        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    @DisplayName("Сортировка массива в обратном порядке")
    public void testSortArrayReverseSorted() {
        int[] arr = {5, 4, 3, 2, 1};
        Main.sortArray(arr, 5);

        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    @DisplayName("Сортировка массива с одинаковыми элементами")
    public void testSortArraySameElements() {
        int[] arr = {3, 3, 3, 3};
        Main.sortArray(arr, 4);

        assertArrayEquals(new int[]{3, 3, 3, 3}, arr);
    }

    @Test
    @DisplayName("Сортировка одного элемента")
    public void testSortArrayOneElement() {
        int[] arr = {42};
        Main.sortArray(arr, 1);

        assertArrayEquals(new int[]{42}, arr);
    }

    @Test
    @DisplayName("Сортировка массива с отрицательными числами")
    public void testSortArrayNegativeNumbers() {
        int[] arr = {-5, 10, -3, 0, 7};
        Main.sortArray(arr, 5);

        assertArrayEquals(new int[]{-5, -3, 0, 7, 10}, arr);
    }

    @Test
    @DisplayName("Базовый тест все элементы помещаются в сумму")
    public void testSolveAllElementsFit() {
        int s = 100;  // максимальная сумма
        int n = 5;
        int[] a = {10, 20, 30, 40, 50};  // сумма = 150

        int[] result = Main.solve(s, n, a);


        assertEquals(4, result[0]);  // 10+20+30+40 = 100
        assertEquals(40, result[1]);
    }

    @Test
    @DisplayName("Тест только один элемент помещается")
    public void testSolveOnlyOneElementFits() {
        int s = 15;
        int n = 5;
        int[] a = {10, 20, 30, 40, 50};

        int[] result = Main.solve(s, n, a);

        assertEquals(1, result[0]);  // только 10 помещается
        assertEquals(10, result[1]);
    }

    @Test
    @DisplayName("Тест ни один элемент не помещается")
    public void testSolveNoElementsFit() {
        int s = 5;
        int n = 5;
        int[] a = {10, 20, 30, 40, 50};

        int[] result = Main.solve(s, n, a);

        assertEquals(1, result[0]);  // maxi остаётся 1
        assertEquals(10, result[1]);  // но sum = 0
    }

    @Test
    @DisplayName("Тест оптимизация замены элемента")
    public void testSolveOptimizationSwap() {
        int s = 25;
        int n = 5;
        int[] a = {5, 5, 5, 20, 20};  // отсортировано

        int[] result = Main.solve(s, n, a);

        // 5+5+5 = 15 потом пытаемся заменить на 20
        // (15-5)+20 = 30 > 25 не подходит
        assertEquals(3, result[0]);
        assertEquals(5, result[1]);
    }

    @Test
    @DisplayName("Тест точное совпадение суммы")
    public void testSolveExactSum() {
        int s = 60;
        int n = 5;
        int[] a = {10, 20, 30, 40, 50};

        int[] result = Main.solve(s, n, a);

        // 10+20+30 = 60
        assertEquals(3, result[0]);
        assertEquals(30, result[1]);
    }

    @Test
    @DisplayName("Тест массив из одного элемента")
    public void testSolveSingleElement() {
        int s = 50;
        int n = 1;
        int[] a = {30};

        int[] result = Main.solve(s, n, a);

        assertEquals(1, result[0]);
        assertEquals(30, result[1]);
    }

    @Test
    @DisplayName("Тест большой массив")
    public void testSolveLargeArray() {
        int s = 1000;
        int n = 100;
        int[] a = new int[100];
        for (int i = 0; i < 100; i++) {
            a[i] = i + 1;  // 1, 2, 3, ..., 100
        }

        int[] result = Main.solve(s, n, a);

        // cумма 1+2+...+n = n*(n+1)/2
        // 1+2+...+44 = 990, 1+2+...+45 = 1035 > 1000
        assertTrue(result[0] <= 45);
        assertTrue(result[0] >= 40);
    }

    @Test
    @DisplayName("Граничный тест s = 0")
    public void testSolveZeroSum() {
        int s = 0;
        int n = 5;
        int[] a = {1, 2, 3, 4, 5};

        int[] result = Main.solve(s, n, a);

        assertEquals(1, result[0]);
        assertEquals(1, result[1]);
    }

    @Test
    @DisplayName("Граничный тест очень большое s")
    public void testSolveVeryLargeSum() {
        int s = 1000000;
        int n = 5;
        int[] a = {100, 200, 300, 400, 500};

        int[] result = Main.solve(s, n, a);

        assertEquals(5, result[0]);  // все элементы помещаются
        assertEquals(500, result[1]);
    }

    @Test
    @DisplayName("Граничный тест все элементы одинаковые")
    public void testSolveAllSameElements() {
        int s = 25;
        int n = 10;
        int[] a = {5, 5, 5, 5, 5, 5, 5, 5, 5, 5};

        int[] result = Main.solve(s, n, a);

        assertEquals(5, result[0]);  // 5*5 = 25
        assertEquals(5, result[1]);
    }

    @Test
    @DisplayName("Граничный тест элементы с нулём")
    public void testSolveWithZeros() {
        int s = 10;
        int n = 5;
        int[] a = {0, 0, 5, 10, 15};

        int[] result = Main.solve(s, n, a);

        // 0+0+5 = 5 потом 10 не влезет 5-0+10 = 15 > 10
        assertTrue(result[0] >= 3);
    }

    @Test
    @DisplayName("Метод solve не меняет исходный массив")
    public void testSolveDoesNotModifyOriginalArray() {
        int s = 100;
        int n = 5;
        int[] a = {50, 10, 30, 20, 40};
        int[] original = Arrays.copyOf(a, n);

        Main.solve(s, n, a);
        assertArrayEquals(original, a);
    }
}