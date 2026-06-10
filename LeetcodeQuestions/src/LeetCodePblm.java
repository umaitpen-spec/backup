import java.util.*;

public class LeetCodePblm {
    static int[] prime = new int[100002];
    static void main() {
        calcsieveOfEranthesis();
        int arr[] = {30, 2, 1024, 210, 3, 6};
        sortByNoOfPrimes(arr);
        //Output : 16 27 6 12
        int[] arr1 = {12, 16, 27, 6};
        sortByNoOfPrimes(arr1);
        //Output : 2 1024 3 6 30 210

        //printNPrime(4);
        //printNPrime(11);
        //BinaryToHex("110001110");
        //BinaryToHex("1111001010010100001.010110110011011");
        //HexToBinary("1AC5");
        //HexToBinary("5D1F");
        //currencyNotes(800);
        //currencyNotes(2456);
    }

    private static void calcsieveOfEranthesis() {
        for(int i=2;i<100002;i++)
        {
            if(prime[i] == 0) {
                prime[i]++;
                for (long j = (long)i * i; j < 100002; j += i)
                    prime[(int)j]++;
            }
        }
        ArrayList<> ans = new ArrayList<Integer>();
    }

    private static void sortByNoOfPrimes(int[] arr) {
        Integer[] nums = Arrays.stream(arr).boxed().toArray(Integer[]::new);
        Arrays.sort(nums,(a,b)->prime[a]-prime[b]);
        for(int num:nums)
            System.out.print(num + " ");
        System.out.println();
    }

    private static void printNPrime(int n) {
        List<Integer> prime = new ArrayList<>();
        prime.add(2);
        int num = 3;
        while(prime.size()<n)
        {
            boolean isPrime = true;
            for(int i=0;i<prime.size();i++)
                if(num%prime.get(i) == 0)
                    isPrime = false;
            if(isPrime)
                prime.add(num);

            num += 2;
        }
        for(int n1:prime)
            System.out.print(n1+" ");
        System.out.println();
    }

    private static void BinaryToHex(String number) {
        int n = number.length();
        Map<String, Character> map = getCharacterMap();
        StringBuilder sb = new StringBuilder();
        String str = "";
        int i = number.length();
        int t = -1;
        if(number.indexOf('.') != -1) {
            i = number.indexOf('.');
            t = i;
        }
        for(;i>=0;i=i-4)
        {
            if(i-4 < 0)
                str = number.substring(0,i);
            else
                str = number.substring(i-4,i);
            while(str.length() % 4 != 0)
                str = "0"+str;

            sb.insert(0,map.get(str));
        }
        if(t != -1)
        {
            sb.append('.');
            i = t + 1;
            for(;i<n;i=i+4)
            {
                if(i+4 >= n)
                    str = number.substring(i,n);
                else
                    str = number.substring(i,i+4);
                while(str.length() % 4 != 0)
                    str = str+"0";
                sb.append(map.get(str));
            }
        }
        System.out.println(sb.toString());
    }

    private static Map<String, Character> getCharacterMap() {
        Map<String,Character> map = new HashMap<>();
        map.put("0000",'0');
        map.put("0001",'1');
        map.put("0010",'2');
        map.put("0011",'3');
        map.put("0100",'4');
        map.put("0101",'5');
        map.put("0110",'6');
        map.put("0111",'7');
        map.put("1000",'8');
        map.put("1001",'9');
        map.put("1010",'A');
        map.put("1011",'B');
        map.put("1100",'C');
        map.put("1101",'D');
        map.put("1110",'E');
        map.put("1111",'F');
        return map;
    }

    private static void HexToBinary(String s) {
        StringBuilder sb = new StringBuilder();
        for(char ch:s.toCharArray())
        {
            switch (ch)
            {
                case '0':
                    sb.append("0000");
                    break;
                case '1':
                    sb.append("0001");
                    break;
                case '2':
                    sb.append("0010");
                    break;
                case '3':
                    sb.append("0011");
                    break;
                case '4':
                    sb.append("0100");
                    break;
                case '5':
                    sb.append("0101");
                    break;
                case '6':
                    sb.append("0110");
                    break;
                case '7':
                    sb.append("0111");
                    break;
                case '8':
                    sb.append("1000");
                    break;
                case '9':
                    sb.append("1001");
                    break;
                case 'A':
                case 'a':
                    sb.append("1010");
                    break;
                case 'B':
                    sb.append("1011");
                    break;
                case 'C':
                    sb.append("1100");
                    break;
                case 'D':
                    sb.append("1101");
                    break;
                case 'E':
                    sb.append("1110");
                    break;
                case 'F':
                    sb.append("1111");
                    break;
            }
        }
        System.out.println(sb.toString());
    }


    public static void currencyNotes(int n)
    {
        int[] denom = {2000, 500, 200, 100, 50, 20, 10, 5, 1};
        System.out.println("Currency  Count ");
        for(int i=0;i<denom.length;i++)
        {
            int count = n/denom[i];
            if(count != 0)
                System.out.println(denom[i] + ":"+count);
            n-=(count * denom[i]);
        }
    }
}
