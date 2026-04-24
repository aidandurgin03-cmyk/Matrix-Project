// File to test funcitons
public class test{
    public static void main(String args[]){

        Matrix mat2 = new Matrix(4,3);

        double vals2[][] = {{1,5,2},{2,4,5},{9,6,3}, {1, 0, 0}};

        mat2.setMatrix(vals2);

        System.out.println(mat2.toString());
        System.out.println(mat2.rowEchelonForm().toString());
    }
}