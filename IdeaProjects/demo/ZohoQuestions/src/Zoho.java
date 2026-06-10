import java.util.*;

public class Zoho {
    static void main() {

//        int[][] denominations = {{500,2}, {200,3}, {100,5}, {50,2}, {20,3}, {10,5}};
//        calculateDenominations(denominations , 580);
        //Output: 500×1, 50×1, 20×1, 10×1 = 4 notes  (580 = 500+50+20+10)

//        denominations = new int[][]{{500,1}, {200,2},{100,1}, {50,3}, {10,2}};
//        calculateDenominations(denominations , 370);
//        //Output: 200×1, 100×1, 50×1, 10×2 = 5 notes  (370 = 200+100+50+10+10)
//
//        denominations = new int[][]{{500,1}, {200,1}, {50,1}};
//        calculateDenominations(denominations , 100);
//        //Output: "Not possible"

//        int[] arr = {1, 5, 3, 2, 4, 3, 5};
//        uniquePairs(arr,6);//        Output: [1,5], [2,4], [3,3]
//
//        arr = new int[]{2, 4, 6, 8};
//        uniquePairs(arr,10);//  Output: [2,8], [4,6]
//
//        arr = new int[]{1, 1, 1, 1};
//        uniquePairs(arr,2);// Output: [1,1]
//        int[] arr = {1, 3, 5, 2, 4};
//        printPairsCount(arr,6); //4        Pairs: [1,3], [1,2], [1,4], [3,2]
//
//        arr = new int[]{2, 4, 6, 8};
//        printPairsCount(arr,7); //1   Output: [2,4]
//
//        arr = new int[]{1, 2, 3};
//        printPairsCount(arr,10);//    3    Output: [1,2], [1,3], [2,3]  (all pairs qualify)
        // Sort by Prime Factors
//        int[] arr1 = {12, 5, 7, 15, 4};
//        sortByPrimeFactors(arr1); //Output: [5, 7, 4, 12, 15]
//        arr1  = new int[]{30, 2, 6, 1};
//        sortByPrimeFactors(arr1);//Output: [1, 2, 6, 30]

//          algebricExp("2x+3y+4x-y+5z");//Output: "6x+2y+5z"
//          algebricExp("3a-2b+a+4b-5a");//Output: "-a+2b"
//          algebricExp("x+x+x");//Output: "3x"
//          algebricExp("5x-5x+3y");// Output: "3y"

//        alienDict("bcdefghijklmnopqrstuvwxyza","ifmmp"); //        Output: "hello"
//        alienDict("qwertyuiopasdfghjklzxcvbnm","rtqegyyqeb"); // Output: "defense" (try it!)
//        alienDict("abcdefghijklmnopqrstuvwxyz","hello"); //        Output: "hello" (same order = no change)

//        Map<String,String> shortHandDict = new HashMap<>();
//        shortHandDict.put("zo","zoho");
//        shortHandDict.put("bg","billing");
//        shortHandDict.put("a","and");
//        shortHandDict.put("chek","checkout");
//        shortHandDict.put("inv","invoice");
//        shortHandDict.put("pg","page");
//
//        shortHand(shortHandDict,"zoinvpg"); //   Output: "zoho invoice page"
//        shortHand(shortHandDict,"zobga");   // Output: "zoho billing and"
//        shortHand(shortHandDict,"xyz");     //  Output: "unknown"

//        tokenEncryption("zoho",3);//Output: "krcr"
//        tokenEncryption("hello",2);//Output: "gjqnn"
//        tokenEncryption("abc",27);//Output: "dcb"

        //longestnonrepeatremovek("abxcdxef",2);// → Output: 7
        //longestnonrepeatremovek("abcab",1);// → Output: 3
        //longestnonrepeatremovek("aabccbb",2);// → Output: 3

        //spiralFibonnaci(3);
        //spiralFibonnaci(2);

//        int[] arr = {2, 2, 4, 4};
//        Game2048(arr,'L');//Output: [4, 8, 0, 0]
//
//        arr = new int[]{0, 2, 2, 0};
//        Game2048(arr,'L');//  Output: [4, 0, 0, 0]
//
//        arr = new int[]{2, 4, 4, 2};
//        Game2048(arr,'R');//Output:  [0, 2, 8, 2]
//
//        arr = new int[]{2, 2, 2, 2};
//        Game2048(arr,'L');//   Output: [4, 4, 0, 0]
//
//        arr = new int[]{0, 0, 2, 2};
//        Game2048(arr,'R');// Output: [0, 0, 0, 4]

//        String[] balls = {"1","2","4","6","W","3","W","1","6"};
//        calculateScore(balls);
//        String[] balls1 = {"6","6","W","4","W","2"};
//        calculateScore(balls1);
//            String t1 = "05:45:30", t2 = "03:25:45";
//            timeAddition(t1,t2);
//            String t3 = "10:30:00", t4 = "15:45:00";
//            timeAddition(t3,t4);
//        patternPrint(5);
//        patternPrint(4);
//        patternPrint(3);
//        splitDSort("654321");
//        splitDSort("192837");
//        splitDSort("000999");

//        int[][] adjList = {{0,1},{1,2},{2,3},{4,5}};
//        countBreached(adjList,6,0);//        Output: 4
//
//        adjList = new int[][]{{0,1},{1,2},{0,2},{3,4}};
//        countBreached(adjList,5,3);//        Output: 2
//
//        adjList = new int[][]{{0,1},{1,2},{2,3}};
//        countBreached(adjList,4,1);//        Output: 4

//        int[][] grid1 = {
//                {1, 1, 2},
//                {1, 2, 2},
//                {3, 3, 1}
//        };
//        int k1 = 3;
//// Expected Output:
//// 1 1 2
//// 1 2 2
//// 1 1 2
//
//        int[][] grid2 = {
//                {1, 1, 2},
//                {1, 2, 2}
//        };
//        int k2 = 2;
//// Expected Output: no change
//// 1 1 2
//// 1 2 2
//
//        int[][] grid3 = {
//                {1, 2, 1},
//                {1, 1, 2},
//                {2, 2, 1}
//        };
//        int k3 = 3;
//// Regions:
////   1s: (0,0),(1,0),(1,1) → size 3
////   2s: (0,1)             → size 1 → recolor
////   1s: (0,2)             → size 1 → recolor
////   2s: (2,0),(2,1)       → size 2 → recolor
////   1s: (2,2)             → size 1 → recolor
//// Expected Output:
//// 1 1 1
//// 1 1 2
//// 1 1 1
//
//        int[][] grid4 = {
//                {1, 1, 1},
//                {1, 1, 1},
//                {1, 1, 1}
//        };
//        int k4 = 2;
//// All same color, one region size 9 → no recolor
//// Expected Output: no change
//        colorRegions(grid1,k1);
//        char[][] grid1 = {
//                {'0', '0', '1', '0'},
//                {'0', '1', '0', 'M'},
//                {'0', '0', '0', '0'},
//                {'M', '0', '1', '0'}
//        };
//        int[] start1 = {0, 0};
//// Expected Output: 3
//
//        char[][] grid2 = {
//                {'0', '0', '0'},
//                {'0', '1', '0'},
//                {'0', '0', 'M'}
//        };
//        int[] start2 = {0, 0};
//// Expected Output: 4
//
//        char[][] grid3 = {
//                {'M', '0', '0'},
//                {'0', '1', '0'},
//                {'0', '0', '0'}
//        };
//        int[] start3 = {0, 0};
//// Expected Output: 0
//
//        char[][] grid4 = {
//                {'0', '1', 'M'},
//                {'1', '1', '0'},
//                {'0', '0', '0'}
//        };
//        int[] start4 = {0, 0};
//// Expected Output: -1 (M not reachable)
//        minDistance(grid1,start1);
//        minDistance(grid2,start2);
//        minDistance(grid3,start3);
//        minDistance(grid4,start4);

        char[][] grid1 = {
                {'a', 'b', 'a'},
                {'b', 'a', 'b'},
                {'a', 'b', 'a'}}
            ;
        //palindromeinGrid(grid1);
        char[][] grid2 = {
                {'a', 'b'},
                {'c', 'a'}
        };
        //palindromeinGrid(grid2);
        //uniqueStringCount(grid1);
        //uniqueStringCount(grid2);
        zecondroffTheorem(10);
        zecondroffTheorem(20);
        zecondroffTheorem(30);
        zecondroffTheorem(7);
        zecondroffTheorem(1);
        zecondroffTheorem(100);
    }

    private static void zecondroffTheorem(int n) {
        List<Integer> fib = calculateFibonnaci(n);
        StringBuilder sb = new StringBuilder();
        for(int i=fib.size()-1;i>=0 && n>0;i--)
        {
            if(fib.get(i) <= n)
            {
                n -= fib.get(i);
                sb.append(fib.get(i) + "+");
            }
        }
        System.out.println(sb.substring(0,sb.length()-1));
    }

    private static List<Integer> calculateFibonnaci(int n) {
        List<Integer> fib = new ArrayList<>();
        int num1 = 1, num2 = 0,sum = 0;
        while(sum < n)
        {
            sum = num1 + num2;
            fib.add(sum);
            num1 = num2;
            num2 = sum;
        }
        return fib;
    }

    private static void uniqueStringCount(char[][] grid) {
        int n = grid.length,m = grid[0].length;
        int count = 0;
        count = chkPalindromeUnique(grid,n,m);
        System.out.println(count);
    }

    private static int chkPalindromeUnique(char[][] grid, int n, int m) {
        if(grid[0][0] != grid[n-1][m-1])
            return 0;
        int count = 0;
        Set<String> set = backTrackUnique(grid,0,0,n,m,new HashSet<>(),"");
        for(String str:set)
        {
            int l = 0,r = str.length()-1;
            boolean flag = true;
            while(l<r)
            {
                if(str.charAt(l) == str.charAt(r))
                {
                    l++;
                    r--;

                }
                else
                {
                    flag = false;
                    break;
                }
            }
            if(flag)
                count++;
        }
        return count;
    }

    private static Set<String> backTrackUnique(char[][] grid, int row, int col, int n, int m,Set<String> set,String curr) {
        if(row == n-1 && col == m-1)
        {
            set.add(curr+grid[row][col]);
            return set;
        }
        if(row >= n || col >= m)
            return set;
        set = backTrackUnique(grid,row+1,col,n,m,set,curr+grid[row][col]);
        set = backTrackUnique(grid,row,col+1,n,m,set,curr+grid[row][col]);
        return set;
    }

    private static void palindromeinGrid(char[][] grid) {
        int n = grid.length,m = grid[0].length;
        int count = 0;
        count = chkPalindrome(grid,n,m);
        System.out.println(count);
    }

    private static int chkPalindrome(char[][] grid,int n,int m) {
        int count = 0;
        if(grid[0][0] != grid[n-1][m-1])
            return 0;
        List<String> str = backTrack(grid,0,0,n,m,"",new ArrayList<>());
        for(String s:str) {
            int l = 0, r = s.length() - 1;
            boolean flag = true;
            while (l <= r) {
                if(s.charAt(l) == s.charAt(r))
                {
                    l++;
                    r--;
                }
                else
                {
                    flag = false;
                    break;
                }
            }
            if(flag)
                count++;
        }
        return count;
    }

    private static List<String> backTrack(char[][] grid,int row,int col,int n,int m,String curr,List<String> ans) {
        if(row == n-1 && col == m-1)
        {
            ans.add(curr+grid[row][col]);
            return ans;
        }
        if(row >= n || col >= m)
            return ans;
        ans = backTrack(grid,row,col+1,n,m,curr+grid[row][col],ans);
        ans = backTrack(grid,row+1,col,n,m,curr+grid[row][col],ans);
        return ans;
    }

    private static void minDistance(char[][] grid, int[] start) {
        Queue<int[]> q = new LinkedList<>();
        int n = grid.length,m = grid[0].length;
        if(grid[start[0]][start[1]] == 'M') {
            System.out.println("Nearest Distance:0");
            return;
        }
        q.add(start);
        int[] dx = {-1,1,0,0};
        int[] dy = {0,0,-1,1};
        int count = 0;
        while(!q.isEmpty())
        {
            int n1 = q.size();
            count++;
            for(int i=0;i<n1;i++) {
                int[] node = q.poll();
                grid[node[0]][node[1]] = '-';
                for (int k = 0; k < 4; k++) {
                    int row = node[0] + dx[k];
                    int col = node[1] + dy[k];
                    if (row >= 0 && row < n && col >= 0 && col < m && (grid[row][col] == '0' || grid[row][col] == 'M')) {
                        if (grid[row][col] == 'M') {
                            System.out.println("Nearest Distance:" + count);
                            return;
                        }
                        q.add(new int[]{row, col});
                    }
                }
            }
        }
        System.out.println("-1");
    }

    private static void colorRegions(int[][] grid, int k) {
        int n = grid.length, m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int[][] regionId = new int[n][m];
        List<int[]> regions = new ArrayList<>(); // {id, color, size}
        int currentId = 0;

        // Step 1: find all regions
        for(int i=0;i<n;i++)
            for(int j=0;j<m;j++)
                if(!visited[i][j]) {
                    int count = dfs(grid,i,j,n,m,visited,regionId,currentId);
                    regions.add(new int[]{currentId, grid[i][j], count});
                    currentId++;
                }

        // Step 2: find neighbours (second pass)
        int[] dx = {-1,1,0,0};
        int[] dy = {0,0,-1,1};
        Map<Integer,Set<Integer>> neighbours = new HashMap<>();
        for(int i=0;i<n;i++)
            for(int j=0;j<m;j++)
                for(int d=0;d<4;d++) {
                    int nr=i+dx[d], nc=j+dy[d];
                    if(nr>=0&&nr<n&&nc>=0&&nc<m
                            &&regionId[nr][nc]!=regionId[i][j])
                        neighbours.computeIfAbsent(regionId[i][j],
                                a->new HashSet<>()).add(regionId[nr][nc]);
                }


        // Step 3: recolor small regions
        Map<Integer,Integer> recolor = new HashMap<>(); // regionId → new color
        for(int[] region : regions) {
            int id=region[0], color=region[1], size=region[2];
            if(size < k) {
                int maxSize=0, newColor=color;
                for(int nId : neighbours.getOrDefault(id, new HashSet<>())) {
                    int[] nRegion = regions.get(nId);
                    if(nRegion[2] > maxSize ||
                            (nRegion[2]==maxSize && nRegion[1]<newColor)) {
                        maxSize = nRegion[2];
                        newColor = nRegion[1];
                    }
                }
                recolor.put(id, newColor);
            }
        }

        // Step 4: apply recolor
        for(int i=0;i<n;i++)
            for(int j=0;j<m;j++)
                if(recolor.containsKey(regionId[i][j]))
                    grid[i][j] = recolor.get(regionId[i][j]);

        // Print
        for(int[] row : grid) {
            for(int val : row) System.out.print(val+" ");
            System.out.println();
        }
    }

    private static int dfs(int[][] grid, int i, int j, int n, int m,
                           boolean[][] visited, int[][] regionId, int id) {
        visited[i][j] = true;
        regionId[i][j] = id;
        int count = 1;
        int[] dx = {-1,1,0,0};
        int[] dy = {0,0,-1,1};
        for(int d=0;d<4;d++) {
            int nr=i+dx[d], nc=j+dy[d];
            if(nr>=0&&nr<n&&nc>=0&&nc<m
                    &&!visited[nr][nc]&&grid[nr][nc]==grid[i][j])
                count += dfs(grid,nr,nc,n,m,visited,regionId,id);
        }
        return count;
    }

    private static void countBreached(int[][] connections, int n,int start) {
        List<List<Integer>> adjList = createAdjList(connections,n);
        boolean[] visited = new boolean[n];
        visited[start] = true;
        System.out.println(dfs(adjList,start,1,visited));
    }

    private static int dfs(List<List<Integer>> adjList, int start,int count,boolean[] visited) {

        for(int node: adjList.get(start))
        {
            if(!visited[node])
            {
                count++;
                visited[node] = true;
                count = dfs(adjList,node,count,visited);
            }
        }
        return count;
    }

    private static List<List<Integer>> createAdjList(int[][] connections, int n) {
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<n;i++)
                adjList.add(new ArrayList<>());
        for(int i=0;i<connections.length;i++)
        {
            adjList.get(connections[i][0]).add(connections[i][1]);
            adjList.get(connections[i][1]).add(connections[i][0]);
        }
        return adjList;
    }

    private static void splitDSort(String number) {
        int n1 = Integer.parseInt(number.substring(0,3));
        int[] a1 = new int[3];
        int i = 0;
        int[] a2 = new int[3];

        int n2 = Integer.parseInt(number.substring(3));
        for(i=0;i<3;i++)
        {
            a1[i] = n1 % 10;
            n1 = n1/10;
            a2[i] = n2 % 10;
            n2 = n2/10;
        }
        Arrays.sort(a1);
        Arrays.sort(a2);
        StringBuilder sb = new StringBuilder();
        for(i=0;i<3;i++)
            sb.append(a1[i]);
        sb.append(" ");
        for(i=0;i<3;i++)
            sb.append(a2[i]);
        System.out.println(sb.toString());
    }

    private static void patternPrint(int n) {
        for(int i=1;i<=n;i++)
        {
            for(int j=0;j<i;j++)
                System.out.print("*");
            System.out.println();
        }
        for(int i=n-1;i>0;i--)
        {
            for(int j=0;j<i;j++)
                System.out.print("*");
            System.out.println();
        }

    }

    private static void timeAddition(String t1, String t2) {
        String[] time1 = t1.split(":");
        String[] time2 = t2.split(":");
        StringBuilder sb = new StringBuilder();
        int carry = 0;
        for(int i=2;i>=0;i--)
        {
            int curr = Integer.parseInt(time1[i]) + Integer.parseInt(time2[i]) + carry;
            int mod = (i == 0) ? 24 : 60;
            int str = (curr%mod);
            String s = "";
            if(str < 10)
                s = "0";
            sb.insert(0, s + str +":");

            if(curr >= 60)
                carry = 1;
            else
                carry = 0;
        }
        System.out.println(sb.substring(0,sb.length()-1));
    }

    private static void calculateScore(String[] balls) {
        int count = 1,total = 0;
        for(int i=0;i< balls.length;i++)
        {
            if(balls[i].equals("W")) {
                System.out.println("BatsMan " + count++ + ":" + total);
                total = 0;
            }
            else
                total += Integer.parseInt(balls[i]);
        }
        System.out.println("BatsMan " + count++ + ":" + total);
    }

    private static void Game2048(int[] arr, char move) {
        int n = arr.length;
        if(move == 'L')
        {
            shiftLeft(arr);
            mergeLeft(arr);
            shiftLeft(arr);
        }
        else
        {
            shiftRight(arr);
            mergeRight(arr);
            shiftRight(arr);
        }
        System.out.println(Arrays.toString(arr));
    }

    private static void shiftRight(int[] arr) {
        int n = arr.length,j = n-1;
        for(int i=0;i<n;i++)
            if(arr[i] != 0)
                arr[j--] = arr[i];
        for(;j>=0;j--)
            arr[j] = 0;
    }

    private static void mergeRight(int[] arr) {
        int n = arr.length;
        for(int i=n-2;i>0;i--)
        {
            if(arr[i] == arr[i+1]) {
                arr[i + 1] += arr[i];
                arr[i] = 0;
            }
            else if(arr[i] == arr[i-1])
            {
                arr[i] += arr[i-1];
                arr[i-1] = 0;
            }
        }
    }

    private static void mergeLeft(int[] arr) {
        int n = arr.length;
        for(int i=1;i<n-1;i++)
        {
            if(arr[i] == arr[i-1]) {
                arr[i - 1] += arr[i];
                arr[i] = 0;
            }
            else if(arr[i] == arr[i+1])
            {
                arr[i] += arr[i+1];
                arr[i+1] = 0;
            }
        }
    }

    private static void shiftLeft(int[] arr) {
        int j = 0,n = arr.length;
        for(int i=0;i<n;i++)
            if(arr[i] != 0)
                arr[j++] = arr[i];
        for(;j<n;j++)
            arr[j] = 0;
    }

    private static void spiralFibonnaci(int n) {
        int[][] matrix = new int[n][n];
        int i = 0,j = 0;
        int[] dx = {0,1,0,-1};
        int[] dy = {1,0,-1,0};
        int n1 = 0,n2 = 1,count = 0,k = 0;
        while(count < n * n)
        {
            count++;
            if(i == 0 && j == 1)
                n1 = 0;
            matrix[i][j] = n1 + n2;
            n1 = n2;
            n2 = matrix[i][j];
            i += dx[k];
            j += dy[k];
            if(i < 0 || i >=n || j< 0 || j >= n ||matrix[i][j] != 0)
            {
                i -= dx[k];
                j -= dy[k];
                k++;
                k %= 4;
                i += dx[k];
                j += dy[k];
            }
        }
        for(i=0;i<n;i++)
        {
            for(j=0;j<n;j++)
                System.out.print(matrix[i][j] +" ");
            System.out.println();
        }
    }


    private static void calculateDenominations(int[][] denominations, int target) {
        ArrayList<int[]> ans = new ArrayList<>();
        for(int[] d:denominations) {
            if(target > 0 && target >= d[0])
            {
                int[] n = new int[2];
                n[0] = d[0];
                int req = target/d[0];
                if(req <= d[1])
                    n[1] = req;
                else
                    n[1] = d[1];
                target -= (n[1] * d[0]);
                ans.add(n);
            }
        }

        if(target != 0) {
            System.out.println("Not Possible");
            return;
        }
        System.out.println("Total count:"+ans.size());
        for(int[] n:ans)
            System.out.print(n[0]+","+n[1]+" ");
        System.out.println();
    }

    private static void uniquePairs(int[] arr, int target) {
        int n = arr.length;
        int i = 0,j = n-1;
        Arrays.sort(arr);
        ArrayList<int[]> ans = new ArrayList<>();
        while(i<j)
        {
            int sum = arr[i] + arr[j];
            if(sum == target)
            {
                ans.add(new int[]{arr[i],arr[j]});
                i++;
                j--;
                while(i<j && arr[i] == arr[i-1])
                    i++;
                while(i<j && arr[j] == arr[j+1])
                    j--;

            }
            else if(sum < target)
                i++;
            else
                j--;
        }
        for(int[] ansA:ans)
            System.out.print("["+ansA[0]+","+ansA[1]+"]  ");
        System.out.println();
    }

    private static void printPairsCount(int[] arr, int k) {
        Arrays.sort(arr);
        int count = 0,n = arr.length;
        int left = 0,right = n-1;
        while(left < right)
        {
            if(arr[left] + arr[right] < k) {
                count += (right - left);
                left++;
            }
            else
                right--;
        }
        System.out.println(count);
    }

    private static void sortByPrimeFactors(int[] arr) {
        int n = arr.length;
        int max = arr[0];
        for(int i=1;i<n;i++)
            max = Math.max(max,arr[i]);
        int[] prime = new int[max+1];
        calculatePrime(prime);
        arr = Arrays.stream(arr).boxed()
                        .sorted(Comparator.comparingInt(a->prime[a]))
                .mapToInt(Integer::intValue)
                                .toArray();
        System.out.println(Arrays.toString(arr));
    }

    private static void calculatePrime(int[] prime) {
        for(int i=2;i<prime.length;i++)
        {
            if(prime[i] == 0)
            {
                for(int j=i;j<prime.length;j+=i)
                    prime[j]++;
            }
        }
    }


    private static void algebricExp(String str) {
        TreeMap<Character,Integer> map = new TreeMap<>();
        int num = 0,sign = 1;
        StringBuilder ans = new StringBuilder();
        for(char ch:str.toCharArray())
        {
            if(Character.isDigit(ch))
                num = (num * 10) + ch - '0';
            else if(Character.isLetter(ch))
            {
                //System.out.println(ch+","+num);
                if(num == 0)
                    num = 1;

                map.put(ch,(map.getOrDefault(ch,0) + (sign * num)));
                num = 0;
                sign = 1;
            }
            else if(ch == '-')
                sign = -1;
            else if(ch == '+')
                sign = 1;
        }
        for(Map.Entry<Character,Integer> m:map.entrySet())
        {
            //System.out.println(m.getValue()+","+m.getKey());
            if(m.getValue() != 0)
            {
                if(m.getValue() < 0)
                    ans.append("-");
                else
                    ans.append("+");
                if(m.getValue() == 1 || m.getValue() == -1 || m.getValue() == 0) {
                    ;
                }
                else
                    ans.append(m.getValue());

                ans.append(m.getKey());
                //System.out.println(m.getKey());
            }
        }
        if(ans.toString().startsWith("-"))
            System.out.println(ans.substring(0,ans.length()));
        else
            System.out.println(ans.substring(1,ans.length()));

    }

    private static void alienDict(String dict, String inpStr) {
        StringBuilder ans = new StringBuilder();
        char[] alpha = new char[26];
        for(int i=0;i<26;i++)
            alpha[dict.charAt(i)-'a'] = (char)(i+'a');
        for(char ch:inpStr.toCharArray())
            ans.append(alpha[ch-'a']);
        System.out.println(ans.toString());
    }

    private static void shortHand(Map<String, String> shortHandDict, String str) {
        StringBuilder ans = new StringBuilder();
        int len = 0;
        for(String value :shortHandDict.keySet())
            len = Math.max(len,value.length());
        for(int i=0;i<str.length();i++)
        {
            String s = str.substring(i,Math.min(i+len,str.length()));
            boolean flag = false;
            while(true) {
              //  System.out.println(s);

                for (Map.Entry<String, String> map : shortHandDict.entrySet()) {
                    if (s.equals(map.getKey())) {
                        ans.append(map.getValue()).append(" ");
                        i += s.length()-1;
                        flag = true;
                        break;
                    }
                }
                if(flag || s.isEmpty())
                    break;
                s = s.substring(0,Math.max(0,s.length()-1));
            }
        }
        System.out.println(ans.isEmpty()?"No Output":ans.toString());
    }

    private static void tokenEncryption(String str, int k) {
            StringBuilder sb = new StringBuilder();

            //Shift By k
            int n = k;
            k = k % 26;
            for(int i=0;i<str.length();i++)
            {

                char ch = str.charAt(i);
                ch += k;
                if(ch - 'a' > 26)
                    ch = (char) (ch - 26);
                sb.append(ch);
            }

            //Rotate By k
            int len = str.length();
            if(len < n)
                k = len % n;
            StringBuilder ans = new StringBuilder(sb.substring(k, len));
            ans.append(sb, 0, k);
            //Reverse By k
            sb = ans.reverse();
            System.out.println(sb.toString());
    }

    private static void longestnonrepeatremovek(String str, int k) {
        int ans = 0,left = 0,n = str.length();
        Map<Character,Integer> map = new HashMap<>();
        for(int right = 0;right<n;right++)
        {
            char ch = str.charAt(right);
            map.put(ch,map.getOrDefault(ch,0)+1);
            while(right-left+1-map.size() > k)
            {
                char ch1 = str.charAt(left++);
                map.put(ch1,map.get(ch1)-1);
                if(map.get(ch1) == 0)
                    map.remove(ch1);
            }
            ans = Math.max(ans,map.size());
        }
        System.out.println(ans);
    }
}
