import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;

public class BubbleSortModelTest {

 @Test
    public void kiemThuMangDaoNguoc() {
        BubbleSortModel model = new BubbleSortModel();
        int[] input = {5, 4, 3, 2, 1};
        int[] expected = input.clone();
        Arrays.sort(expected);

        model.setArray(input);
        model.bubbleSort();

        System.out.println("Kiểm thử mảng đảo ngược: "
                + Arrays.toString(model.getArray()));
        assertArrayEquals(expected, model.getArray());
    }

   
    @Test
    public void kiemThuMangDaSapXep() {
        BubbleSortModel model = new BubbleSortModel();
        int[] input = {1, 2, 3, 4, 5};
        int[] expected = input.clone();
        Arrays.sort(expected);

        model.setArray(input);
        model.bubbleSort();

        System.out.println("Kiểm thử mảng đã sắp xếp sẵn: "
                + Arrays.toString(model.getArray()));
        assertArrayEquals(expected, model.getArray());
    }

    @Test
    public void kiemThuMangGiaTriTrung() {
        BubbleSortModel model = new BubbleSortModel();
        int[] input = {3, 1, 2, 1, 3};
        int[] expected = input.clone();
        Arrays.sort(expected);

        model.setArray(input);
        model.bubbleSort();

        System.out.println("Kiểm thử mảng có giá trị trùng: "
                + Arrays.toString(model.getArray()));
        assertArrayEquals(expected, model.getArray());
    }

 
    @Test
    public void kiemThuMangMotPhanTu() {
        BubbleSortModel model = new BubbleSortModel();
        int[] input = {10};

        model.setArray(input);
        model.bubbleSort();

        System.out.println("Kiểm thử mảng 1 phần tử: "
                + Arrays.toString(model.getArray()));
        assertArrayEquals(new int[]{10}, model.getArray());
    }

  
    @Test
    public void kiemThuMangRong() {
        BubbleSortModel model = new BubbleSortModel();
        int[] input = {};

        model.setArray(input);
        model.bubbleSort();

        System.out.println("Kiểm thử mảng rỗng: "
                + Arrays.toString(model.getArray()));
        assertArrayEquals(new int[]{}, model.getArray());
    }


    @Test
    public void kiemThuMangSoAm() {
        BubbleSortModel model = new BubbleSortModel();
        int[] input = {-3, -1, -7, -2};
        int[] expected = input.clone();
        Arrays.sort(expected);

        model.setArray(input);
        model.bubbleSort();

        System.out.println("Kiểm thử mảng chứa số âm: "
                + Arrays.toString(model.getArray()));
        assertArrayEquals(expected, model.getArray());
    }

   
    @Test
    public void kiemThuMangAmVaDuong() {
        BubbleSortModel model = new BubbleSortModel();
        int[] input = {-1, 3, 0, -5, 2};
        int[] expected = input.clone();
        Arrays.sort(expected);

        model.setArray(input);
        model.bubbleSort();

        System.out.println("Kiểm thử mảng âm và dương: "
                + Arrays.toString(model.getArray()));
        assertArrayEquals(expected, model.getArray());
    }

   
    @Test
    public void kiemThuMangChuaSoKhong() {
        BubbleSortModel model = new BubbleSortModel();
        int[] input = {0, 5, 0, 3};
        int[] expected = input.clone();
        Arrays.sort(expected);

        model.setArray(input);
        model.bubbleSort();

        System.out.println("Kiểm thử mảng chứa số 0: "
                + Arrays.toString(model.getArray()));
        assertArrayEquals(expected, model.getArray());
    }

 
    @Test
    public void kiemThuMangKichThuocLon() {
        BubbleSortModel model = new BubbleSortModel();
        int[] input = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] expected = input.clone();
        Arrays.sort(expected);

        model.setArray(input);
        model.bubbleSort();

        System.out.println("Kiểm thử mảng kích thước lớn: "
                + Arrays.toString(model.getArray()));
        assertArrayEquals(expected, model.getArray());
    }

 
    @Test
    public void kiemTraMangTangDanSauSapXep() {
        BubbleSortModel model = new BubbleSortModel();
        int[] input = {4, 2, 9, 1, 6};

        model.setArray(input);
        model.bubbleSort();

        int[] result = model.getArray();
        System.out.println("Kiểm tra mảng sau sắp xếp tăng dần: "
                + Arrays.toString(result));

        for (int i = 0; i < result.length - 1; i++) {
            assertTrue(result[i] <= result[i + 1]);
        }
    }
}