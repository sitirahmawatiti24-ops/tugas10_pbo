import java.io.*;

public class LatihanException8 {
    public void methodA(){
        System.out.println("Method A");
    }
    public void methodB() throws IOException
    {
        System.out.println(20/0);
        System.out.println("Method B");
    }
}

class Utama8
{
    public static void main(String[] args) throws IOException
    {
        LatihanException8 c = new LatihanException8();
        c.methodA();
        c.methodB();
    }
}