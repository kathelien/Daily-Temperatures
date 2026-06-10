import java.util.Scanner;
import java.util.Stack;

public class DailyTemperatures
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        int[] temp = new int[n];
        int[] ans = new int[n];

        System.out.println("Enter temperatures:");

        for(int i = 0; i < n; i++)
        {
            temp[i] = sc.nextInt();
        }

        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < n; i++)
        {
            while(!stack.isEmpty() && temp[i] > temp[stack.peek()])
            {
                int index = stack.pop();
                ans[index] = i - index;
            }

            stack.push(i);
        }

        System.out.println("Output:");

        for(int i = 0; i < n; i++)
        {
            System.out.print(ans[i] + " ");
        }
    }
}
