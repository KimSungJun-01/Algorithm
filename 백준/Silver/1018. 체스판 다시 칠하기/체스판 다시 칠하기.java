import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int m = scanner.nextInt();
		char board[][] = new char[n][m];
		for (int i = 0; i < board.length; i++) {
			String line = scanner.next();
			for (int j = 0; j < board[i].length; j++) {
				board[i][j] = line.charAt(j);
			}
		}
		char blackFirstChess[][] = bChessMade(8, 8);
		char whiteFirstChess[][] = wChessMade(8, 8);
		
		int blackFirstCount = 0;
		int whiteFirstCount = 0;
		int a = 0;
		int b = 0;
		int min = 64;
		
		for (int i = 0; i <= (board.length - 8); i++) {
			for (int j = 0; j <= (board[i].length - 8); j++) {
				blackFirstCount = 0;
				whiteFirstCount = 0;
				for (int k = i; k < (i + 8); k++) {
					for (int l = j; l < (j + 8); l++) {
						if (board[k][l] != blackFirstChess[a][b])
							blackFirstCount++;
						if (board[k][l] != whiteFirstChess[a][b])
							whiteFirstCount++;
						b++;
					}
					a++;
					b = 0;
				}
				a = 0;
				if (Math.min(blackFirstCount, whiteFirstCount) < min)
					min = Math.min(blackFirstCount, whiteFirstCount);
			}
		}
		
		System.out.println(min);
		
		
		scanner.close();
	}
	
	public static char[][] bChessMade(int n, int m) {
		char bChess[][] = new char[n][m];
		for (int i = 0; i < bChess.length; i+=2) {
			for (int j = 0; j < bChess[i].length; j++) {
				if (j % 2 == 0)
					bChess[i][j] = 'B';
				else
					bChess[i][j] = 'W';
			}
		}
		for (int i = 1; i < bChess.length; i+=2) {
			for (int j = 0; j < bChess[i].length; j++) {
				if (j % 2 == 0)
					bChess[i][j] = 'W';
				else
					bChess[i][j] = 'B';
			}
		}
		return bChess;
	}
	
	public static char[][] wChessMade(int n, int m) {
		char wChess[][] = new char[n][m];
		for (int i = 0; i < wChess.length; i+=2) {
			for (int j = 0; j < wChess[i].length; j++) {
				if (j % 2 == 0)
					wChess[i][j] = 'W';
				else
					wChess[i][j] = 'B';
			}
		}
		for (int i = 1; i < wChess.length; i+=2) {
			for (int j = 0; j < wChess[i].length; j++) {
				if (j % 2 == 0)
					wChess[i][j] = 'B';
				else
					wChess[i][j] = 'W';
			}
		}
		return wChess;
	}
}