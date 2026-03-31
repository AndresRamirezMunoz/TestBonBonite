package co.com.test.bonbonite.utils;

import co.com.test.bonbonite.models.UsuarioRegistro;

import java.io.*;

public class ManejoUsuario {

    public static void guardarUsuario(UsuarioRegistro usuario) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("src/test/resources/usuario.ser"))) {
            oos.writeObject(usuario);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static UsuarioRegistro cargarUsuario() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("src/test/resources/usuario.ser"))) {
            return (UsuarioRegistro) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
