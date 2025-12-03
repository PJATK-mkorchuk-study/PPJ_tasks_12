import java.util.Arrays;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Name: " + this.name + ", age: " + this.age;
    }

    public int compareTo(Person person) {
        int res = 0;
        if(person.age > age) {
            res = -1;
        } else if(person.age == age) {
            res = 0;
        } else if(person.age < age) {
            res = 1;
        }
        return res;
    }


    public static void sort(Person[] arr) {
        for(int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for(int j = i + 1; j < arr.length; j++) {
                if(arr[j].age < arr[minIndex].age) {
                    minIndex = j;
                }
            }

            Person tmp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = tmp;
        }


    }
}
