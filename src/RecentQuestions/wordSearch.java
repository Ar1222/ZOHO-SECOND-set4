package RecentQuestions;

public class wordSearch {

	public static void main(String[] args) {
		
	}
	public static boolean exit(char board[][],String word) {
		for(int i=0;i<board.length;i++) {
			for(int j=0;j<board[0].length;j++) {
				if(dfs(board,word,0,i,j)) {
					return true;
				}
			}
		}
		return false;
	}
	private static boolean dfs(char[][] board, String word, int index, int x, int y) {
		if(index==word.length()) return true;
		if(x<0 || y<0 ||x>=board.length ||y>=board[0].length || board[x][y]!=word.charAt(index)) {
			return false;
		}
		char temp=board[x][y];
		board[x][y]='#';
		
		boolean found=dfs(board,word,index+1,x+1,y) ||dfs(board,word,index+1,x,y+1) ||dfs(board,word,index+1,x-1,y)||dfs(board,word,index+1,x,y-1);
		board[x][y]=temp;
		return found;
	}
}
