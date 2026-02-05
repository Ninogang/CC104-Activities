class TestMathOper
{
    public static void main(String args[])
    {
        MathOper3 object1, object2;
        object1 = new MathOper3();
        
        System.out.println(object1.N1);
        System.out.println(object1.N2);

        System.out.println();

        object1.dispSummary();
       
        object2 = new MathOper3(75,85);

        System.out.println();

        System.out.println(object2.N1);
        System.out.println(object2.N2);

        System.out.println();

        object2.dispSummary();
    }
}
