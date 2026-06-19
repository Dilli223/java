class Animal
{
    String name;

    Animal(String name)
    {
        this.name=name;
        System.out.println("Animal Constructor is called... ");
    }

    void sound()
    {
        System.out.println("Animal Makes Sound....");
    }

    void eat()
    {
        System.out.println(name+ " is eating");
    }
}

class Dog extends Animal
{
    String breed;

    Dog(String name, String breed)
    {
       super(name);
       this.breed=breed;
       System.out.println("Dog Constructor called...");
    }

    @Override
    void sound()
    {
        System.out.println("Dog Barks");
    }
     void display()
     {
        System.out.println("Name: "+ name);
        System.out.println("Breed: "+ breed);
     }
}

class Puppy extends Dog
{
    int age;

    Puppy(String name, String breed, int age)
    {
        super(name, breed);
        this.age=age;
        System.out.println("Puppy constructor is called....");
    }
     void play()
     {
        System.out.println(name +"is playing");
     }
}

class Main
{
  public static void main(String[] args) 
  {
   System.out.println("Animal class-----");
   Animal s=new Animal("Miller");
   s.sound();

   System.out.println("--------------");
   Animal a=new Dog("dog","labrador" );
   a.sound();
   a.eat();

   System.out.println("--------------");
   System.out.println("Dog class----");
   Dog d=new Dog("Allen", "Retriver");
   d.sound();
   d.display();

   System.out.println("--------------");
   System.out.println("Puppy class----");
   Puppy p=new Puppy("adams", "Pincher", 2);
   p.play();   
   p.sound();
   p.eat();
  }
}