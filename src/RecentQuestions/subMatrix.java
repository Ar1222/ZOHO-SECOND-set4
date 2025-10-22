package RecentQuestions;

import java.util.Arrays;

public class subMatrix {

	public static void main(String[] args) {
		int matrix[][]= {{3,4,2},{6,4,5},{7,9,8}};
		int[][] result=submatrix(matrix,0,1,2,3);
		for(int[]row:result) {
			System.out.println(Arrays.toString(row));
		}
	}

	private static int[][] submatrix(int[][] matrix, int startRow, int startCol, int endRow, int endCol) {
		//if(startRow<0||startCol<0||endRow>=matrix.length||endCol>=matrix[0].length) return new int[0][0];
		int row=endRow-startRow+1;
		int col=endCol-startCol+1;
		int subMatrix[][]=new int[row][col];
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				subMatrix[i][j]=matrix[startRow+i][startCol+j];
		}
		}
		subMatrix[0][0]=0;
		return subMatrix;
	}

}
