package ejerciciop589;

import java.util.Vector;

/**
 *
 * @author Luis Daniel Yepez G
 */
public class ListaContactos {
    private Vector<Contacto> lista;

    public ListaContactos() {
        lista = new Vector<>();
    }

    public void agregarContacto(Contacto contacto) {
        lista.add(contacto);
    }
    
    public Vector<Contacto> getLista() {
        return lista;
    }
}
