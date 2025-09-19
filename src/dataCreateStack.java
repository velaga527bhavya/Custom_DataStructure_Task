public class dataCreateStack {
    private int n;
    private int[] a;
    private int top;
    dataCreateStack(int n){
        a = new int[n];
        this.n = n;
        top =-1;
    }

    public void push(int n) {
        if(top==n){
            System.out.println("stack overflow");
            return ;
        }
        else{
            a[++top]=n;
        }

    }
    public void pop(){
        if(top==-1) {
            System.out.println("Stack under flow");
            return;
        }
        else{
            top--;
            System.out.println(a[top + 1]);
        }
    }
    public int size(){
        return top;
    }
    public int peak(){
        return a[top];
    }
    public int search(int n){
        for(int i=0;i<top;i++){
            if(a[i]==n) return i;
        }
        return -1;
    }
}
