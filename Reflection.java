package exmodulo27;

import java.lang.reflect.Method;
import java.util.List;

public class Reflection {

    public static void main(String[] args) throws Exception {

        Class<?> clazz = Class.forName("java.util.ArrayList");

        List<?> lista = (List<?>) clazz.getDeclaredConstructor().newInstance();

        Method add = clazz.getMethod("add", Object.class);

        add.invoke(lista, "Luan");
        add.invoke(lista, "Fran");
        add.invoke(lista, "Arthur");

        Method size = clazz.getMethod("size");
        Method get = clazz.getMethod("get", int.class);

        int quantidade = (int) size.invoke(lista);

        for (int i = 0; i < quantidade; i++) {
            System.out.println(get.invoke(lista, i));
        }
    }
}