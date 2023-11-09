public class ArrayUtility {
    public static void print(int[] array) {
        /*System.out.print("Array One: "+ new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});

        System.out.print("Array Two: "+new int[]{12, 13, 3, 21, 18, 35, 20, 8, 15, 16});

        System.out.print("Array Three: "+new int[]{12,14,9});*/
        if (array == null || array.length == 0) {
            System.out.println();
            return;
        }

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]); // 印出单个元素，不是整个 array
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(); // 最后换行
    }



    public static int sum(int[] array) {
    int sum=0;
    for(int i:array){
        sum+=i;
    }
        return sum;
    }

    public static double average(int[] array) {
    double sum=0;
    for(int i=0;i<array.length;i++){
        sum+=array[i];
    }
      double avg=sum/array.length;
        return (int) (avg * 100) / 100.0;
    }

    public static int minimum(int[] array) {
    int min=array[0];
    for(int i=0;i<array.length;i++){
        if(array[i]<min){
            min=array[i];
        }
    }
    return min;
    }

    public static int maximum(int[] array) {
        int max=array[0];
        for(int i=0;i<array.length;i++){
            if(array[i]>max){
                max=array[i];
            }
        }
        return max;
    }

    public static int evenCount(int[] array) {
    int count=0;
    for(int i:array){
        if(i%2==0){
            count++;
        }
    }
        return count;
    }

    public static int[] reverseOne(int[] array) {
    int[] result=new int[array.length];
    for(int i=0;i<array.length;i++) {
        result[i] = array[array.length - i-1];
    }
    return result;
    }

    public static void reverseTwo(int[] array) {
        int left = 0;
        int right = array.length - 1;

        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }

    }

    public static boolean linearSearchInt(int[] array, int num) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == num) {
                return true;
            }
        }
        return false;
    }

    public static boolean linearSearchString(String[] array, String str) {
            if (array == null || str == null) {
                return false;
            }

            for (String element : array) {
                if (str.equals(element)) {
                    return true;
                }
            }

            return false;
    }

    public static void multiplyByTwo(int[] array) {
            for(int i=0;i<array.length;i++){
                array[i]=array[i]*2;
            }


    }

    public static void multiplyByN(int[] array, int n) {
        for(int i=0;i<array.length;i++){
            array[i]*=n;
        }


    }

    public static String toString(int[] array) {
        String result="";
        for(int i=0;i<array.length;i++){
            result+=array[i];
            if(i<array.length-1){
                result+=", ";
            }
        }
        return result;
    }

    public static boolean twoSum(int[] array, int num) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == num) {
                    return true;
                }
            }
        }
        return false;

    }

    public static void shiftRight(int[] array) {
        if (array == null || array.length <= 1) return;
        int last = array[array.length - 1];
        for (int i = array.length - 1; i > 0; i--) {
            array[i] = array[i - 1];
        }
        array[0] = last;
    }

    public static void shiftLeft(int[] array) {
        if (array == null || array.length <= 1) return;
        int first = array[0];
        for (int i = 0; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }
        array[array.length - 1] = first;
    }

    public static void shiftRightNTimes(int[] array, int n) {
        if (array == null || array.length == 0) return;
        int times = n % array.length;
        for (int i = 0; i < times; i++) {
            shiftRight(array);
        }
    }

    public static void shiftLeftNTimes(int[] array, int n) {
        if (array == null || array.length == 0) return;
        int times = n % array.length;
        for (int i = 0; i < times; i++) {
            shiftLeft(array);
        }
    }





    public static void main(String[] args) {
        // 准备测试数组
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr2 = {12, 13, 3, 21, 18, 35, 20, 8, 15, 16};
        int[] arr3 = {12, 14, 9};
        String[] strArr = {"What", "IS", " the", "secret", "sauCE", "?"};

        //System.out.println("===== print =====");
        ArrayUtility.print(arr1);
        ArrayUtility.print(arr2);
        ArrayUtility.print(arr3);

        //System.out.println("\n===== sum =====");
        System.out.println(ArrayUtility.sum(arr1));
        System.out.println(ArrayUtility.sum(arr2));
        System.out.println(ArrayUtility.sum(arr3));

        //System.out.println("\n===== average =====");
        System.out.println(ArrayUtility.average(arr1));
        System.out.println(ArrayUtility.average(arr2));
        System.out.println(ArrayUtility.average(arr3));

        //System.out.println("\n===== minimum =====");
        System.out.println(ArrayUtility.minimum(arr1));
        System.out.println(ArrayUtility.minimum(arr2));
        System.out.println(ArrayUtility.minimum(arr3));

        //System.out.println("\n===== maximum =====");
        System.out.println(ArrayUtility.maximum(arr1));
        System.out.println(ArrayUtility.maximum(arr2));
        System.out.println(ArrayUtility.maximum(arr3));

        //System.out.println("\n===== evenCount =====");
        System.out.println(ArrayUtility.evenCount(arr1));
        System.out.println(ArrayUtility.evenCount(arr2));
        System.out.println(ArrayUtility.evenCount(arr3));

        //System.out.println("\n===== reverseOne (returns new array) =====");
        int[] rev1 = ArrayUtility.reverseOne(arr1);
        ArrayUtility.print(rev1);
        int[] rev2 = ArrayUtility.reverseOne(arr2);
        ArrayUtility.print(rev2);
        int[] rev3 = ArrayUtility.reverseOne(arr3);
        ArrayUtility.print(rev3);

        //System.out.println("\n===== reverseTwo (void, modify original) =====");
        int[] rt1 = {1,2,3,4,5};
        ArrayUtility.reverseTwo(rt1);
        ArrayUtility.print(rt1);
        int[] rt2 = {10,20,30};
        ArrayUtility.reverseTwo(rt2);
        ArrayUtility.print(rt2);

        //System.out.println("\n===== linearSearchInt =====");
        System.out.println(ArrayUtility.linearSearchInt(arr1, 10));
        System.out.println(ArrayUtility.linearSearchInt(arr1, 99));
        System.out.println(ArrayUtility.linearSearchInt(arr2, 20));
        System.out.println(ArrayUtility.linearSearchInt(arr3, 12));

        //System.out.println("\n===== linearSearchString =====");
        System.out.println(ArrayUtility.linearSearchString(strArr, "secret"));
        System.out.println(ArrayUtility.linearSearchString(strArr, "Banana"));

        //System.out.println("\n===== multiplyByTwo (void) =====");
        int[] m2 = {1,2,3};
        ArrayUtility.multiplyByTwo(m2);
        ArrayUtility.print(m2);

        //System.out.println("\n===== multiplyByN (void) =====");
        int[] mn = {1,2,3};
        ArrayUtility.multiplyByN(mn, 4);
        ArrayUtility.print(mn);

        //System.out.println("\n===== toString =====");
        System.out.println(ArrayUtility.toString(arr1));
        System.out.println(ArrayUtility.toString(arr3));

        //System.out.println("\n===== twoSum =====");
        System.out.println(ArrayUtility.twoSum(new int[]{1,2,3,4}, 6));
        System.out.println(ArrayUtility.twoSum(new int[]{1,2,3,4}, 100));

        //System.out.println("\n===== shiftRight =====");
        int[] sr = {1,2,3,4};
        ArrayUtility.shiftRight(sr);
        ArrayUtility.print(sr);

        //System.out.println("\n===== shiftLeft =====");
        int[] sl = {1,2,3,4};
        ArrayUtility.shiftLeft(sl);
        ArrayUtility.print(sl);

        //System.out.println("\n===== shiftRightNTimes =====");
        int[] srn = {1,2,3,4};
        ArrayUtility.shiftRightNTimes(srn, 2);
        ArrayUtility.print(srn);

        //System.out.println("\n===== shiftLeftNTimes =====");
        int[] sln = {1,2,3,4};
        ArrayUtility.shiftLeftNTimes(sln, 3);
        ArrayUtility.print(sln);
    }
}