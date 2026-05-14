package test;
import org.junit.jupiter.api.Test;
import punto2.Hu;
import punto2.ProyectoScrum;
import punto2.Spike;
import punto2.Tarea;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class testPunto2 {
    @Test
    public void calculoTiempo(){
        Tarea tarea = new Tarea(20);
        Spike spike = new Spike(10);
        Hu hu = new Hu();
        ProyectoScrum proyecto = new ProyectoScrum();

        assertEquals(20, tarea.tiempoEstimado(), 0);
        assertEquals(10, spike.tiempoEstimado(), 0);
        assertEquals(0, hu.tiempoEstimado(), 0);
        assertEquals(0, proyecto.tiempoEstimado(), 0);
    }

    @Test
    public void calculoTiempoConComposite(){
        Tarea tarea1 = new Tarea(20);
        Tarea tarea2 = new Tarea(20);
        Spike spike1 = new Spike(10);
        Spike spike2 = new Spike(100);
        Hu hu = new Hu();
        hu.agregarItem(tarea1);
        hu.agregarItem(tarea2);
        ProyectoScrum proyecto = new ProyectoScrum();
        proyecto.agregarItem(hu);
        proyecto.agregarItem(spike1);
        proyecto.agregarItem(spike2);
        assertEquals(150, proyecto.tiempoEstimado(), 0);
    }
}
