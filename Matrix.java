import java.util.Scanner;
public class Matrix{
    int row;
    int col;
    double[][] matrix;
    private static final Scanner scanner = new Scanner(System.in);

    private boolean isZero(int i, int j){
        double bound = 1e-10;

        return (bound > this.matrix[i][j] && (-1*bound) < this.matrix[i][j]);
    }

    private boolean isZeroCol(int j, int k){
        for (int i = k; i < this.row; i++){
            if (!this.isZero(i,j)){
                return false;
            }
        }
        return true;
    }

    private boolean isZeroCol(int j){
        return isZeroCol(j, 0);
    }

    private boolean sort(){
        boolean swap = false;
        for (int j = 0; j < this.col; j++){
            int r = j;

            for (int i = j; i < this.row; i++){
                while (r < this.col-1 && this.isZeroCol(r,i)){
                    r++;
                }

                if (this.isZero(j,r)){
                    if (!this.isZero(i, r)) {
                        double[] tempRow = this.matrix[i];
                        this.matrix[i] = this.matrix[j];
                        this.matrix[j] = tempRow;
                        swap = true;
                        break;
                    }
                }

                else{
                    break;
                }
            }
        }
        return swap;
    }

    public Matrix(){
        this.row = 0;
        this.col = 0;
        this.matrix = new double[0][0];
    }

    public Matrix(int row, int col){
        this.row = row;
        this.col = col;
        this.matrix = new double[row][col];

        for (int i = 0; i < this.row; i++){
            for (int j = 0; j < this.col; j++){
                this.matrix[i][j] = Double.NaN;
            }
        }
    }

    public void setRow(int newRow){

        if (newRow < 1){
            throw new IllegalArgumentException("Row Size Can't Be Negative");
        }

        if (this.col == 0 || this.row == 0){
            this.row = newRow;
            this.matrix = new double[this.row][this.col];
            return;
        }

        if (Double.isNaN(this.matrix[0][0])){
            this.row = newRow;
            this.matrix = new double[this.row][this.col];
        }

        else{
            throw new IllegalStateException("Can't Change Row Size of Existing Matrix");
        }
        
        
    }

    public void setCol(int newCol){
        this.col = newCol;
        this.matrix = new double[this.row][this.col];
    }

    public void setMatrix(double[][] vals){
        for (int i=0; i<this.row; i++){
            if (i >= vals.length){
                break;
            }

            for (int j=0; j<this.col; j++){
                if (j >= vals[i].length){
                    break;
                }

                double newValue = vals[i][j];
                this.matrix[i][j] = newValue;
            }
        }
    }

    public void setMatrix(double[] vals){

        int count = 0;
        
        for (int i=0; i<this.row; i++){
            for (int j=0; j<this.col; j++){
                double newValue = vals[count];
                this.matrix[i][j] = newValue;
                count++;
                if (count >= vals.length){
                    return;
                }
            }
        }
    }

    public void setMatrix(Scanner scanner){

        for (int i=0; i<this.row; i++){
            for (int j=0; j<this.col; j++){
                try {
                    System.out.print("Enter value for space ("+ (i+1) +", " + (j+1) +"): ");
                    double newValue = Matrix.scanner.nextDouble();
                    this.matrix[i][j] = newValue;
                }
                catch (Exception e){
                    System.out.println("Invalid Entry. Try Again.");
                    j--;
                }
            }
        }
    }

    public Matrix add(Matrix mat2){
        if (this.row == mat2.row && this.col == mat2.col){
            Matrix newMat = new Matrix(this.row, this.col);

            for (int i = 0; i<this.row; i++){
                for (int j = 0; j<this.col; j++){
                    newMat.matrix[i][j] = this.matrix[i][j]+mat2.matrix[i][j];
                }
            }

            return newMat;
        }

        else{
            throw new IllegalArgumentException("Cannot Add Matrices of Inequal Dimensions.");
        }
    }

    public Matrix rowEchelonForm(){
        Matrix mat = new Matrix(this.row, this.col);
        mat.setMatrix(this.matrix);

        mat.sort();
        
        for (int i = 0; i < this.row; i++){
            mat.sort();
            for (int r = i+1; r < this.row; r++){
                double mult = 0;
                
                int pivotCol = i;

                while (pivotCol < (mat.col-1) && mat.isZeroCol(pivotCol,i)){
                    pivotCol++;
                }

                if (i < mat.col && !mat.isZero(i, pivotCol) && !mat.isZero(r, pivotCol)){
                    mult = mat.matrix[r][pivotCol]/mat.matrix[i][pivotCol];
                }
                
                for (int j = 0; j < this.col; j++){
                    mat.matrix[r][j] = mat.matrix[r][j]-(mat.matrix[i][j]*mult);
                }

                
                
            }
        }

        return mat; 
    }

    public double dotProduct(Matrix mat1){
        if (this.row == 1 && mat1.row == 1 && this.col == mat1.col){
            return this.multiply(mat1.transpose()).matrix[0][0];
        }

        else if (this.row == 1 && mat1.col == 1 && this.col == mat1.row){
            return this.multiply(mat1).matrix[0][0];
        }

        else if (this.col == 1 && mat1.row == 1 && this.row == mat1.col){
            return mat1.multiply(this).matrix[0][0];
        }

        else if (this.col == 1 && mat1.col == 1 && this.row == mat1.row){
            return this.transpose().multiply(mat1).matrix[0][0];
        }

        else{
            throw new IllegalArgumentException("Cannot Return Dot Product Of Non-Similar Or Non-Vector Matrices");
        }
    }

    public Matrix multiply(Matrix mat2){
        if (this.col == mat2.row){
            Matrix newMat = new Matrix(this.row, mat2.col);

            for (int i = 0; i<this.row; i++){
                for (int j=0; j<mat2.col; j++){
                    for (int k=0; k<this.col; k++){
                        newMat.matrix[i][j] += this.matrix[i][k]*mat2.matrix[k][j];
                    }
                }
            }

            return newMat;
        }

        else{
            throw new IllegalArgumentException("Cannot Multiply Matrices of Incompatible Dimensions.");
        }
    }

    public Matrix transpose(){
        Matrix tempMat = new Matrix(this.col, this.row);

        for (int i=0; i<this.row; i++){
            for (int j=0; j<this.col; j++){
                tempMat.matrix[j][i] = this.matrix[i][j];
            }
        }

        return tempMat;
    }

    public String dimensionString(){
        return row + "x" + col;
    }

    @Override
    public String toString(){
        String toPrint = "";
        for (int i=0; i<this.row; i++){
            for (int j=0; j<this.col; j++){
                toPrint += String.format("%-3.1f", Math.round(this.matrix[i][j] * 10.0) / 10.0)+"\t";
            }

            toPrint += "\n";
        }

        return toPrint;
    }
}