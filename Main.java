public class Main {

    public static void main(String[] args) {

        // Crear paquetes
        Package<String> p1 = new Package<>("P001", "Ropa", Package.Type.STANDARD, 3);
        Package<String> p2 = new Package<>("P002", "Zapatos", Package.Type.EXPRESS, 1);
        Package<String> p3 = new Package<>("P003", "Bolso", Package.Type.FRAGILE, 2);

        // Probar RouteManager
        RouteManager<Package<String>> route = new RouteManager<>();
        route.add(p1);
        route.add(p2);
        route.add(p3);

        System.out.println("Buscar P002:");
        System.out.println(route.get("P002"));

        // Probar InventoryMap
        InventoryMap<String, Package<String>> inventory = new InventoryMap<>(10);
        inventory.put(p1.getId(), p1);
        inventory.put(p2.getId(), p2);
        inventory.put(p3.getId(), p3);

        System.out.println("\nDesde InventoryMap:");
        System.out.println(inventory.get("P003"));

        // Probar PrioritySorter
        Package<?>[] packages = { p2, p2, p3 };
        PrioritySorter sorter = new PrioritySorter();

        sorter.insertionSort(packages);

        System.out.println("\nPaquetes ordenados por prioridad:");
        for (Package<?> p : packages) {
            System.out.println(p);
        }
    }
}
