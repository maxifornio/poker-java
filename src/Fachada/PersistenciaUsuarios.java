package Fachada;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaUsuarios {

    private static final String ARCHIVO = System.getProperty("user.home") + File.separator + "poker_usuarios.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static class UsuarioDTO {
        public String cedula;
        public String password;
        public String nombreCompleto;
        public boolean esAdmin;
        public int saldo;

        public UsuarioDTO(String cedula, String password, String nombreCompleto, boolean esAdmin, int saldo) {
            this.cedula = cedula;
            this.password = password;
            this.nombreCompleto = nombreCompleto;
            this.esAdmin = esAdmin;
            this.saldo = saldo;
        }
    }

    public static void guardar(List<UsuarioDTO> usuarios) {
        try (Writer writer = new FileWriter(ARCHIVO)) {
            gson.toJson(usuarios, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar usuarios: " + e.getMessage());
        }
    }

    public static List<UsuarioDTO> cargar() {
        File f = new File(ARCHIVO);
        if (!f.exists()) {
            return new ArrayList<>();
        }
        try (Reader reader = new FileReader(f)) {
            Type tipo = new TypeToken<List<UsuarioDTO>>() {}.getType();
            List<UsuarioDTO> lista = gson.fromJson(reader, tipo);
            return lista != null ? lista : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error al cargar usuarios: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
