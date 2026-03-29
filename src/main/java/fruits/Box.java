package fruits;

import java.util.ArrayList;
import java.util.List;

public class Box<T extends Fruit> {

    private List<T> fruits = new ArrayList<>();

    // 7. Добавление фрукта
    public void addFruit(T fruit) {
        fruits.add(fruit);
    }

    // 4. Вес коробки
    public float getWeight() {
        float weight = 0;
        for (T fruit : fruits) {
            weight += fruit.getWeight();
        }
        return weight;
    }

    // 5. Сравнение коробок
    public boolean compare(Box<?> box) {
        return Math.abs(this.getWeight() - box.getWeight()) < 0.0001;
    }

    // 6. Пересыпание фруктов
    public void transferTo(Box<T> targetBox) {
        targetBox.fruits.addAll(this.fruits);
        this.fruits.clear();
    }

    public int getCount() {
        return fruits.size();
    }
}