public class Rectangle
{
    public static void main(String[] args)
    {
        Rectangle ob1 = new Rectangle(0.0, 10.0);
        System.out.println("Width: " + ob1.getWidth());
        System.out.println("Length: " + ob1.getLength());
        System.out.println("Area: " + ob1.calcArea());
        System.out.println("Check Area: "+ob1.checkArea());
    }
    private double width;
    private double length;

    public Rectangle (double w , double l)
    {
        width = w;
        length = l;
    }

    public void setWidth(double w)
    {
        width = w;
    }

    public void setLength( double l)
    {
        length = l;
    }

    public double getWidth()
    {
        return width;
    }

    public double getLength()
    {
        return length;
    }

    public double calcArea()
    {
        return width * length;
    }

    public double checkArea()
    {
        if (calcArea() <= 0)
        {
            System.out.println("the area is invalid");
        }
        else if ( calcArea() < 30)
        {
            System.out.println("The are is too small");
        }
        else 
        {
            System.out.println("The are is too large");
        }
        return calcArea();
    }


}