public class test{
    public static void main(String args[]){

        //Matrix mat1 = new Matrix(1,4);
        Matrix mat2 = new Matrix(4,3);
        //Matrix mat3 = new Matrix(1,4);

        double vals2[][] = {{1,5,2},{2,4,5},{9,6,3}, {1, 0, 0}};
        //double vals1[] = {1,7,2,7,3,5,2,7};
        
        //mat1.setMatrix(vals1);
        mat2.setMatrix(vals2);

        System.out.println(mat2.toString());
        System.out.println(mat2.rowEchelonForm().toString());
        //System.out.println(mat1.add(mat2));
        //System.out.println(mat1.transpose());
        //System.out.println(mat1.multiply(mat2));
        //System.out.println(mat3.toString());
    }
}