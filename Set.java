import java.util.HashSet;

// Простой класс для демонстрации множества
public class SimpleSet {
    HashSet<String> elements; // Используем стандартную коллекцию HashSet

    // Конструктор
    public SimpleSet() {
        elements = new HashSet<>();
    }

    // Добавление элемента в множество
    public void add(String element) {
        elements.add(element);
    }

    // Проверка принадлежности элемента множеству
    public boolean contains(String element) {
        return elements.contains(element);
    }

    // Вывод содержимого множества
    public void showElements() {
        System.out.println(elements.toString());
    }

    // Главное приложение
    public static void main(String[] args) {
        SimpleSet set = new SimpleSet();
        set.add("apple");
        set.add("banana");
        set.add("cherry");
        set.showElements(); // Выведет: [apple, banana, cherry]

        System.out.println(set.contains("banana")); // true
        System.out.println(set.contains("grape"));  // false
    }
}