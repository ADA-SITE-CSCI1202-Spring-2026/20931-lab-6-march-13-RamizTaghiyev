 //i did this 2 tasks in 1 single file to prep for midterm 
// i hope its ok

public class Animal { 

    public static void main(String[] args) {
        Dog dawg = new Dog("MrDog", "Ramiz", 8, "Husky");
        System.out.println(dawg.animalName);
    }




    //instance variables 
    String animalName;
    private String ownerName;
    int age;

    //constructor 
    Animal(String animalName, String ownerName,int age) { 
        this.animalName = animalName;
        this.ownerName = ownerName;
        setAge(age);
    }

      //getters setters - accessors mutators - from the encapsulation topic
     // they provide acces or enable the modification of variables with the access modifier of "protected"
    //this notes 4 myself to prep for mid not cuz o ai :)

    public void setAnimalName(String newAnimalName) {
        this.animalName = newAnimalName;
    }

    public String getAnimalName(){
        return this.animalName;
    }




    public void setOwnerName(String newOwnerName) {
        this.ownerName = newOwnerName;
    }

    public String getOwnerName(){
        return this.ownerName;
    }



    public void setAge(int newAge) {
        if (newAge < 0) {
            throw new IllegalArgumentException("NOOOOO");
        }
        this.age = newAge;
    }

    public int getAge(){
        return this.age;
    }


    @Override
    public String toString() {
        return "Animal{" +
                "animalName='" + animalName + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Animal animal = (Animal) obj;
        return age == animal.age &&
                animalName.equals(animal.animalName) &&
                ownerName.equals(animal.ownerName);
    }
}

    class Dog extends Animal {
        
         public String breed;

        Dog(String animalName, String ownerName, int age, String breed){
            super(animalName, ownerName, age);
            this.breed = breed;
        }

        public void setBreed(String newBreed){
            this.breed = newBreed;
        }

        public String getBreed(){
            return this.breed;
        }


    
    @Override
    public String toString() {
        return "[Dog] " + super.toString() + ", Breed: " + breed;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false; 
        }
        
        Dog otherDog = (Dog) obj;
        return this.breed.equals(otherDog.breed);
    }

    }
