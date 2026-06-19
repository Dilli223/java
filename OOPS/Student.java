class Student
{
    int rollno;
    String name;
    int marks;

    void Setdetails(int r,String n, int m)
    {
        rollno= r;
        name= n;
        marks= m;
    }
    String Calculategrade()
    {
        if(marks>90)
          return "A";
        else if(marks>80)
          return "B";
        else if(marks>70)
          return "C";
        else if(marks>60)
          return "D";
        else 
           return "Fail";   
    }
    boolean ispass()
    {
        return marks>=50;
    }

    double Percentage()
    {
        return marks;
    }
     void Updatename(String newname)
    {
        name =newname;
    }

    void display()
    {
        System.out.println("rollno: " +rollno);
        System.out.println("Name: "+ name);
        System.out.println("marks: "+ marks);
        System.out.println("Grade: "+ Calculategrade());
        if(ispass())
           System.out.println("Status: Pass");
        else
           System.out.println("Status: Fail");
        System.out.println("Percentage: "+ Percentage());
        System.out.println("------------------");
    }
    public static void main(String[] args)
    {
        Student s1[]=new Student[3];
        for (int i = 0; i < 3; i++) 
        {
           s1[i]=new Student();  
        }
        s1[0].Setdetails(1002,"Adams",98);
        s1[1].Setdetails(1003,"Allen",57);
        s1[2].Setdetails(1004,"Miller",79);  
     
        s1[2].Updatename("Dilli babu");
        for (int i = 0; i < 3; i++)
        {
             s1[i].display();
        }
       
    }
    
}