import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        // 체스판 생성
        char[][] chessBoard = new char[n][m];

        int k = Integer.parseInt(st.nextToken());

        // 체스판 입력
        for (int i = 0; i < chessBoard.length; i++) {
            String line = br.readLine();
            for (int j = 0; j < chessBoard[i].length; j++) {
                chessBoard[i][j] = line.charAt(j);
            }
        }

        // black으로 시작하는 체스판 생성
        char[][] blackFirstChessBoard =new char[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if ((i + j) % 2 == 0) {
                    blackFirstChessBoard[i][j] = 'B';
                } else {
                    blackFirstChessBoard[i][j] = 'W';
                }
            }
        }

        int[][] blackFirstCountChessBoard = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (chessBoard[i][j] != blackFirstChessBoard[i][j]) {
                    blackFirstCountChessBoard[i][j] = 1;
                } else {
                    blackFirstCountChessBoard[i][j] = 0;
                }
            }
        }

        int[][] blackFirstPrefixCountChessBoard = new int[n][m];
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < m; j++) {
                sum += blackFirstCountChessBoard[i][j];
                blackFirstPrefixCountChessBoard[i][j] = sum;
            }
        }
        for (int j = 0; j < m; j++) {
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += blackFirstPrefixCountChessBoard[i][j];
                blackFirstPrefixCountChessBoard[i][j] = sum;
            }
        }

        int a = Integer.MAX_VALUE;
        for (int i = k - 1; i < n; i++) {
            for (int j = k - 1; j < m; j++) {
                int result;
                if (i < k && j < k) {
                    result = blackFirstPrefixCountChessBoard[i][j];
                } else if (i < k) {
                    result = blackFirstPrefixCountChessBoard[i][j] - blackFirstPrefixCountChessBoard[i][j - k];
                } else if (j < k) {
                    result = blackFirstPrefixCountChessBoard[i][j] - blackFirstPrefixCountChessBoard[i - k][j];
                } else {
                    result = blackFirstPrefixCountChessBoard[i][j] - blackFirstPrefixCountChessBoard[i - k][j] - blackFirstPrefixCountChessBoard[i][j - k] + blackFirstPrefixCountChessBoard[i - k][j - k];
                }
                a = Math.min(a, result);
            }
        }

        // white로 시작하는 체스판 생성
        char[][] whiteFirstChessBoard =new char[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if ((i + j) % 2 == 0) {
                    whiteFirstChessBoard[i][j] = 'W';
                } else {
                    whiteFirstChessBoard[i][j] = 'B';
                }
            }
        }

        int[][] whiteFirstCountChessBoard = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (chessBoard[i][j] != whiteFirstChessBoard[i][j]) {
                    whiteFirstCountChessBoard[i][j] = 1;
                } else {
                    whiteFirstCountChessBoard[i][j] = 0;
                }
            }
        }

        int[][] whiteFirstPrefixCountChessBoard = new int[n][m];
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < m; j++) {
                sum += whiteFirstCountChessBoard[i][j];
                whiteFirstPrefixCountChessBoard[i][j] = sum;
            }
        }
        for (int j = 0; j < m; j++) {
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += whiteFirstPrefixCountChessBoard[i][j];
                whiteFirstPrefixCountChessBoard[i][j] = sum;
            }
        }

        int b = Integer.MAX_VALUE;
        for (int i = k - 1; i < n; i++) {
            for (int j = k - 1; j < m; j++) {
                int result;
                if (i < k && j < k) {
                    result = whiteFirstPrefixCountChessBoard[i][j];
                } else if (i < k) {
                    result = whiteFirstPrefixCountChessBoard[i][j] - whiteFirstPrefixCountChessBoard[i][j - k];
                } else if (j < k) {
                    result = whiteFirstPrefixCountChessBoard[i][j] - whiteFirstPrefixCountChessBoard[i - k][j];
                } else {
                    result = whiteFirstPrefixCountChessBoard[i][j] - whiteFirstPrefixCountChessBoard[i - k][j] - whiteFirstPrefixCountChessBoard[i][j - k] + whiteFirstPrefixCountChessBoard[i - k][j - k];
                }
                b = Math.min(b, result);
            }
        }

        int min = Math.min(a, b);

        bw.write(String.valueOf(min));
        bw.flush();
        bw.close();
    }
}
