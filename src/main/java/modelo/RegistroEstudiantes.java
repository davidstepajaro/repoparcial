package modelo;

import java.util.ArrayList;

public class RegistroEstudiantes {

    private ArrayList<Estudiante> lista;

    public RegistroEstudiantes() {
        lista = new ArrayList<>();
    }

   
    // Registrar estudiante
 
    public void registrarEstudiante(Estudiante e) {
        lista.add(e);
    }

  
    
    public ArrayList<Estudiante> obtenerOrdenadosPorDefinitiva() {

        ArrayList<Estudiante> copia = new ArrayList<>(lista);

        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = i + 1; j < copia.size(); j++) {

                if (copia.get(i).calcularNotaDefinitiva()
                        > copia.get(j).calcularNotaDefinitiva()) {

                    Estudiante temp = copia.get(i);
                    copia.set(i, copia.get(j));
                    copia.set(j, temp);
                }
            }
        }
        return copia;
    }

   
    public ArrayList<Estudiante> filtrarPorNota(double limite) {

        ArrayList<Estudiante> resultado = new ArrayList<>();

        for (Estudiante e : lista) {
            if (e.calcularNotaDefinitiva() > limite) {
                resultado.add(e);
            }
        }
        return resultado;
    }


    public void incrementarNotaDesarrollo(double incremento) {

        for (Estudiante e : lista) {
            double nueva = e.getNotaDesarrollo() + incremento;

            if (nueva > 5.0) {
                nueva = 5.0;
            }
            e.setNotaDesarrollo(nueva);
        }
    }

  
    // Modificar notas por código
 
    public boolean modificarNotas(String codigo, double nd, double nm) {

        for (Estudiante e : lista) {
            if (e.getCodigo().equals(codigo)) {
                e.setNotaDesarrollo(nd);
                e.setNotaMatematica(nm);
                return true;
            }
        }
        return false;
    }

    
    // Getter tests 
  
    public ArrayList<Estudiante> getLista() {
        return lista;
    }
}