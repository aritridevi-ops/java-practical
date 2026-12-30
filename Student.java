class Student {
    String name;
    int id;

    Student(String n, int i) {
        name = n;
        id = i;
    }

    void display() {
        System.out.println("Name = " + name);
        System.out.println("ID = " + id);
    }

    public static void main(String[] args) {
        Student s = new Student("Ariri", 101);
        s.display();
    }
}
