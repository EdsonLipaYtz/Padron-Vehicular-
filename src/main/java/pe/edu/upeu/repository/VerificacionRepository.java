package pe.edu.upeu.repository;

import pe.edu.upeu.model.Verificacion;
import java.util.ArrayList;
import java.util.List;

public class VerificacionRepository {
    // Una lista simple para guardar los datos en la memoria
    private List<Verificacion> lista = new ArrayList<>();

    public void agregar(Verificacion v) {
        lista.add(v);
    }

    public List<Verificacion> obtenerTodas() {
        return lista;
    }
}
