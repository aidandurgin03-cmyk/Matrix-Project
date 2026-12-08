// File to test funcitons
public class test{
    public static void main(String args[]){

        Matrix mat2 = new Matrix(3,3);

        double vals2[][] = {{0,1,-1},{0,0,0},{0,0,-2}};

        mat2.setMatrix(vals2);

        System.out.println(mat2.toString());
        System.out.println(mat2.rowEchelonForm().toString());
    }
}