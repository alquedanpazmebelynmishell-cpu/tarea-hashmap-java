import java.util.HashMap;

public class TareaHashMap {
    public static void main(String[] args) {
        // Mapa que almacena información personal de Kennedy Aguilar
        HashMap<String, Object> informacionPersonal = new HashMap<>();

        // 1. Datos iniciales
        informacionPersonal.put("nombre", "Kennedy Aguilar");
        informacionPersonal.put("edad", 22);
        informacionPersonal.put("ciudad", "Cuenca");

        // 2. Cambiar ciudad actual y agregar profesión
        informacionPersonal.put("ciudad", "Quito"); // Actualmente vive en Quito
        informacionPersonal.put("profesion", "Arquitecto");

        // 3. Verificar si tiene número de teléfono
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono", "0962189700");
        }

        // 4. Eliminar edad (ya no es necesaria)
        informacionPersonal.remove("edad");

        // 5. Imprimir contenido final del HashMap
        System.out.println(" Información final de Kennedy Aguilar:");
        for (String clave : informacionPersonal.keySet()) {
            System.out.println(clave + " : " + informacionPersonal.get(clave));
        }
    }
}
