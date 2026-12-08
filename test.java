import java.util.Random;

// File to test funcitons
public class test{
    public static void main(String args[]){
        Random random = new Random();
        int row = random.nextInt(1,5);
        int col = random.nextInt(1,5);

        Matrix mat = new Matrix(row,col);
        double[][] vals = new double[row][col];
        for (int i = 0; i < row; i++){
            for (int j = 0; j < col; j++){
                vals[i][j] = (double) random.nextInt(-10,10)/10;
            }
        }

        mat.setMatrix(vals);

        System.out.println("Matrix:\n"+mat.toString());
        System.out.println("REF:\n"+mat.rowEchelonForm().toString());
    }
}