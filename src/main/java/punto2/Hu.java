package punto2;

import java.util.ArrayList;
import java.util.List;

public class Hu implements ItemProyecto {

    private List<ItemProyecto> items;

    public Hu() {
        this.items = new ArrayList<>();
    }

    public void agregarItem(ItemProyecto item) {
        this.items.add(item);
    }

    @Override
    public double tiempoEstimado() {

        double total = 0;

        for (ItemProyecto item : items) {
            total += item.tiempoEstimado();
        }

        return total;
    }
}
