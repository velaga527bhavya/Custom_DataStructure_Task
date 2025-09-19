//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ImplementationClass {
    public static void main(String[] args) {
        dataCreateStack obj = new dataCreateStack(4);
        obj.push(1);
        obj.push(2);
        obj.push(3);
        obj.push(4);
        System.out.println(obj.peak());
        System.out.println(obj.search(3));


        dataCreateArrayList list = new dataCreateArrayList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.display();

        list.addBegin(5);
        list.display();

        list.popLast();
        list.display();

        list.addLast(40);
        list.addLast(50);
        list.display();

        int idx = list.search(20);
        System.out.println("20 found at index: " + idx);

        idx = list.search(99);
        System.out.println("99 found at index: " + idx);


    }
}