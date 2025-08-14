package Arrays;

public class passing_arrays_as_arguments {
    public static void update(int marks[], int nonChangable) {
        nonChangable = 10;
        for (int i=0;i<marks.length;i++) {
            marks[i]=marks[i]+1;
        }
    }
    public static void main(String[] args) {
        // pass by reference
        int marks[] = {90,87,96};  
        // pass by value
        int nonChangable = 5;
        System.out.println(nonChangable);
        update(marks, nonChangable); 

        //print our marks
    for (int i=0;i<marks.length;i++) {
        System.out.print(marks[i]+" ");
    }System.out.println();
    }
}
