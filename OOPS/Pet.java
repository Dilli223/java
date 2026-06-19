class Pet
{
    void sound()
    {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Pet
{
    void bark()
    {
        System.out.println("Dog barks");
    }

    public static void main(String[] args) 
    {
        Dog d=new Dog();

        d.sound();
        d.bark();
        
    }

}