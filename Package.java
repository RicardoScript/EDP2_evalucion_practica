public class Package<T> implements Identifiable {

    // Tipos de paquete disponibles
    public enum Type {
        FRAGILE,
        STANDARD,
        EXPRESS
    }

    private String id;        // Identificador unico
    private T content;        // Contenido del paquete
    private Type type;        // Tipo de envio
    private int priority;     // Nivel de prioridad

    public Package(String id, T content, Type type, int priority) {
        this.id = id;
        this.content = content;
        this.type = type;
        this.priority = priority;
    }

    // Retorna el ID del paquete
    @Override
    public String getId() {
        return id;
    }

    // Retorna la prioridad del paquete
    public int getPriority() {
        return priority;
    }

    // Dos paquetes son iguales si tienen el mismo ID
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Package)) return false;
        Package<?> other = (Package<?>) obj;
        return id.equals(other.id);
    }

    // Representacion en texto del paquete
    @Override
    public String toString() {
        return "Package ID: " + id +
               " | Type: " + type +
               " | Priority: " + priority;
    }
}
