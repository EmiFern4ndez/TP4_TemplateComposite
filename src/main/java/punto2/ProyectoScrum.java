package punto2;

import java.util.ArrayList;
import java.util.List;

public class ProyectoScrum implements ItemProyecto {
    private List<ItemProyecto> items;

    public ProyectoScrum() {
        this.items = new ArrayList<>();
    }

    public void agregarItem(ItemProyecto item){
        this.items.add(item);
    }

    @Override
    public double tiempoEstimado() {
        double tiempoTiempo = 0;
        for (ItemProyecto item : this.items) {
            tiempoTiempo += item.tiempoEstimado();
        }
        return tiempoTiempo;
    }
}
