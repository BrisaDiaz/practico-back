package ar.edu.utn.frc.restaurantes.context;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.Optional;

public class ApplicationContext {
    private final Map<String, Object> store;

    // 1. Implementación Singleton con Lazy Holder (creación diferida y thread-safe)
    private ApplicationContext() {
        this.store = new ConcurrentHashMap<>();
    }

    private static class ContextHolder {
        private static final ApplicationContext INSTANCE = new ApplicationContext();
    }

    public static ApplicationContext getInstance() {
        return ContextHolder.INSTANCE;
    }

    // --- Métodos de API ---

    /**
     * put(String key, Object value): Inserta o actualiza un valor (upset).
     */
    public void put(String key, Object value) {
        if (key == null || value == null) {
            throw new IllegalArgumentException("Key and value must not be null.");
        }
        store.put(key, value);
    }

    /**
     * get(String key): Recupera el valor bruto (Object).
     */
    public Optional<Object> get(String key) {
        return Optional.ofNullable(store.get(key));
    }

    /**
     * <T> T get(String key, Class<T> type): Recupera con cast centralizado, fallando si el tipo es incorrecto.
     */
    public <T> Optional<T> get(String key, Class<T> type) {
        Object value = store.get(key);
        if (value == null) {
            return Optional.empty();
        }
        if (type.isInstance(value)) {
            // Cast seguro ya que se verificó con isInstance
            return Optional.of(type.cast(value));
        } else {
            throw new ClassCastException(
                "El objeto asociado a la clave '" + key + 
                "' es de tipo " + value.getClass().getName() + 
                " y no puede ser casteado a " + type.getName()
            );
        }
    }

    /**
     * set(String key, Object newValue): Reemplaza solo si la clave ya existe (semántica estricta).
     */
    public void set(String key, Object newValue) {
        if (!store.containsKey(key)) {
            throw new IllegalStateException("No se puede reemplazar. La clave '" + key + "' no existe en el contexto.");
        }
        if (newValue == null) {
            throw new IllegalArgumentException("New value must not be null.");
        }
        store.put(key, newValue);
    }

    /**
     * remove(String key): Remueve un elemento del contexto.
     */
    public void remove(String key) {
        store.remove(key);
    }

    /**
     * contains(String key): Verifica si una clave existe.
     */
    public boolean contains(String key) {
        return store.containsKey(key);
    }
}