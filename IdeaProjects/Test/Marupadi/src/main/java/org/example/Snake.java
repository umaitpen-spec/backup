package org.example;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Snake {
    char[][] board;
    int n;
    Queue<Node> q = new LinkedList<>();
    Scanner sc = new Scanner(System.in);
    public Snake(int n) {
        this.n = n;
        board = new char[n][n];
        board[1][2] = 'X';
        board[2][2] = 'X';
        board[4][5] = 'X';
        board[5][3] = 'X';
        printBoard();
        q.add(new Node(0,0));
        playSnake(0,0);
    }

    public void playSnake(int row,int col)
    {
        if(row >=0 && row < n && col >=0 && col<n)
        {
            if(board[row][col] == '.')
            {
                System.out.println("Game Over!");
                System.exit(0);
            }
            q.add(new Node(row,col));
            if(board[row][col] != 'X')
            {
                Node node = q.poll();
                board[node.row][node.col] = '\0';
            }
            board[row][col] = '.';
            while(!q.isEmpty())
            {
                printBoard();
                System.out.println("Enter the direction:('U D R L'):");
                char inp = sc.next().charAt(0);
                switch(inp)
                {
                    case 'U':
                        playSnake(--row,col);
                        break;
                    case 'D':
                        playSnake(++row,col);
                        break;
                    case 'L':
                        playSnake(row,--col);
                        break;
                    case 'R':
                        playSnake(row,++col);
                        break;
                    default:
                        System.out.println("Entered wrong Direction");
                        System.exit(0);
                }
            }
        }
        else
        {
            System.out.println("Invalid Move!");
            System.exit(0);
        }
    }

    public void printBoard()
    {
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    class Node
    {
        int row,col;
        Node(int row,int col)
        {
            this.row = row;
            this.col = col;
        }
    }
}
