


import model.Orden;
import model.Pizza;
import model.Producto;
import model.Sucursal;
import service.IDAO;
import service.ImplDAO;

import java.time.LocalDate;
import java.util.List;


public class Main {

    private static final IDAO dao = new ImplDAO();

    public static void caso1() {
        Pizza s = new Pizza();
        s.setName("Jamon y Hongo");
        s.setDescription("Jamon y Hongo");
        dao.insert(s);
        System.out.println("Sucursal");
        List<Sucursal> lista = dao.getAll("Sucursal.All",Sucursal.class);
        lista.forEach(System.out::println);
        System.out.println("Pizza");
        List<Pizza> lista1 = dao.getAll("Pizza.All",Pizza.class);
        lista1.forEach(System.out::println);
    }

    public static void caso3(){
        Producto p = new Producto();
        p.setNombre("Pizza2");
        p.setDescripcion("Pizza2");
        dao.insert(p);
    }

    public static void caso2() {
        Orden orden = new Orden();
        orden.setFecha(LocalDate.now());
        orden.setNombreCliente("Fernanda");
        orden.setTotal(2000.00);
        dao.insert(orden);
        List<Orden>  lista = dao.getAll("Orden.All",Orden.class);
        lista.forEach(System.out::println);
    }

    public static void main(String[] args) {
        caso3();
    }
}
