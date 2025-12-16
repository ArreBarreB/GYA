package klasserEgna;

public class Person {
    private String namn;
    private String hairColor;
    private String shoes;
    private int age;



    public Person(String namn, int age) {
        this.namn = namn;
        this.age = age;
    }

    public Person(String namn, String hairColor, String shoes, int age) {
        this.namn = namn;
        this.hairColor = hairColor;
        this.shoes = shoes;
        this.age = age;
    }

    public Person() {
    }

    public String getNamn() {
        return namn;
    }

    public void setNamn(String namn) {
        this.namn = namn;
    }

    public String getHairColor() {
        return hairColor;
    }

    public void setHairColor(String hairColor) {
        this.hairColor = hairColor;
    }

    public String getShoes() {
        return shoes;
    }

    public void setShoes(String shoes) {
        this.shoes = shoes;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "namn='" + namn + '\'' +
                ", hairColor='" + hairColor + '\'' +
                ", shoes='" + shoes + '\'' +
                ", age=" + age +
                '}';
    }

    public static void main(String[] args) {
        Person p1 = new Person ("Lars", 18);
        Person p2 = new Person("Arvid", "Brunt","Dojor typ", 18);
        Person p3 = new Person();
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }
}
