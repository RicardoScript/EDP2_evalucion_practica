public interface IContainer<T extends Identifiable> {
    // aniadir elemento
    void add(T element);
    //eliminar elemento
    boolean remove(T element);
    // obtener elemento
    T get(String id);
}
