public class marks
{
    public static void main(String[] args)
    {
        double[] marks={50.5,64.3,79.8,82.0,56.5};
        double sum=0;
        for(int i=0;i<=4;i++)
        {
            sum=sum+marks[i];
        }
        double avg=sum/5;
        System.out.println("Aerage="+avg);
    }
}
