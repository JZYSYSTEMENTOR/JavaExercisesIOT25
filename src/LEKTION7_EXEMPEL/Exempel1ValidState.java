package LEKTION7_EXEMPEL;

class Person {
    private String name;
    private int age;
    
    // the constructor force the user to enter a valid state
    public Person(String name, int age) {
        this.name = name;
        setAge(age);
    }

    public int getAge() {
        return age;
    }
    
    // the valid state logic can be applied through a setter
    public void setAge(int age) {
        if (age >= 0 && age <= 125) {
            this.age = age;
        } 
        else {
            throw new IllegalArgumentException("Age must be between 0 and 125 years.");
        }
    }

}



