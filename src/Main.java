
public class Main {
    public static void main(String[] args) {


        MyHashMap<Integer, String> map = new MyHashMap<>();
        map.put(1, "one");
        map.put(2, "two");
        map.put(3, "three");
        map.put(4, "four");
        map.put(5, "five");




//Было интересно добавить стрим
        map.stream()
                .forEach(e -> System.out.println(e.getKey() + " = " + e.getValue()));
        Integer testKey = 2;
        map.stream()
                .filter(e -> e.getKey().equals(2))
                .findFirst()
                .ifPresent(e -> System.out.println("Значение ключа "+ testKey +" = " + e.getValue()));

        map.remove(testKey);

        map.stream()
                .filter(e -> e.getKey().equals(testKey))
                .findFirst()
                .ifPresentOrElse(
                        e -> System.out.println("Значение ключа "+ testKey +" = " + e.getValue()),
                        () -> System.out.println("Значение ключа "+ testKey +" =  null")
                );
    }

}