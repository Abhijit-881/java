class Student{
    int id;
    String name;
    Student(int id , String name){
        this.id = id;
        this.name = name;

    }
    void display(){
        System.out.println("ID : " + id  + " Name: " + name);

    }

    public static void main(String[] args) {
        Student s = new Student(101,"Abhi");
        s.display();
    }


}
