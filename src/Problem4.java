public class Problem4 {
    static void main(String[] args) {
        Person p1 = new Person("Max", 21);
        Person p2 = new Person("Nate", 23);
        Person p3 = new Person("Igor", 18);

        Person[] arr = {p1, p2, p3};
        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        Person.sort(arr);


    }
}
