import java.util.*;

public class GradeAnalyzer
{
    public static void main(String args[])
    {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the number of Grades : ");
        int y = input.nextInt();

        int[] grades = new int[y];
        int sum = 0;
        int highest = grades[0];

        for(int i = 0; i < grades.length; i++)
        {
            int grade = 0;
            System.out.print("Enter Grades :");
            grades[i] = input.nextInt();

            sum += grade;
            if(grade > highest)
            {
                highest = grade;
            }        
        }

        double average = (double)sum / grades.length;
        System.out.println();
        System.out.println("Average Grade : " + average);
        System.out.println("Highest Grade : " + highest);
    }
}

/*        for(int grade : grades)
        {
            sum += grade;
            if(grade > highest)
            {
                highest = grade;
            }        
        }*/

