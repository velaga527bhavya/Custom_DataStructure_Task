public class dataCreateArrayList {
    int[] a;
    int n;     // capacity
    int top;   // last filled index

    dataCreateArrayList() {
        a = new int[10];
        this.n = 10;
        top = -1;
    }


    private void resize() {
        n = n * 2;
        int[] newArr = new int[n];
        for (int i = 0; i <= top; i++) {
            newArr[i] = a[i];
        }
        a = newArr;
    }


    public void addLast(int val) {
        if (top == n - 1) {
            resize();
        }
        a[++top] = val;
    }


    public void popLast() {
        if (top > -1) {
            System.out.println("Popped: " + a[top]);
            top--;
        } else {
            System.out.println("Array is empty, nothing to pop!");
        }
    }


    public void addBegin(int val) {
        if (top == n - 1) {
            resize();
        }
        for (int i = top; i >= 0; i--) {
            a[i + 1] = a[i];
        }
        a[0] = val;
        top++;
    }


    public int search(int val) {
        for (int i = 0; i <= top; i++) {
            if (a[i] == val) {
                return i;
            }
        }
        return -1;
    }


    public void display() {
        if (top == -1) {
            System.out.println("Array is empty!");
            return;
        }
        System.out.print("Elements: ");
        for (int i = 0; i <= top; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }


}
