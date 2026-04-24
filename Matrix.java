import java.util.Scanner;
public class Matrix{
    int row;
    int col;
    double[][] matrix;
    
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
        this.row = newRow;
        this.matrix = new double[this.row][this.col];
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

    public void setMatrix(){
        Scanner scanner = new Scanner(System.in);

        for (int i=0; i<this.row; i++){
            for (int j=0; j<this.col; j++){
                System.out.print("Enter value for space ("+ (i+1) +", " + (j+1) +"): ");
                double newValue = scanner.nextDouble();
                this.matrix[i][j] = newValue;
            }
        }

        scanner.close();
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
        int low = 0;
        int high;
        int swaps = 0;
        Matrix mat = new Matrix(this.row, this.col);
        mat.setMatrix(this.matrix);

        if (this.row < this.col){
            high = this.row;
        }

        else {
            high = this.col;
        }

        for (int i = 0; i < high; i++){
            for (int j = i; j < this.row-1; j++){
                int toSwap = 1;
                while (mat.matrix[j][i] == 0 && j + toSwap < mat.row){
                    if (mat.matrix[j+toSwap][i] != 0){
                        double temp[] = mat.matrix[j];
                        mat.matrix[j] = mat.matrix[j+toSwap];
                        mat.matrix[j+toSwap] = temp;
                        swaps++;
                    }

                    else{
                        toSwap++;
                    }
                    
                }
            }

            low++;
        }

        for (int i = 0; i < mat.row; i++){
            for (int j = i+1; j < mat.row; j++){
                double multiplier = 0;
                for (int k = 0; k < mat.col; k++){
                    if (mat.matrix[i][k] != 0 && mat.matrix[j][k] != 0){
                        multiplier = -mat.matrix[j][k]/mat.matrix[i][k];
                        break;
                    }
                }
                for (int k = 0; k < mat.col; k++){
                    if (multiplier != 0){
                        mat.matrix[j][k] = mat.matrix[i][k]*multiplier + mat.matrix[j][k];
                    }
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