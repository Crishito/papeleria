package com.david.web.app.manejodesesiones.repositorio;

import java.sql.SQLException;
import java.util.List;

public interface Repository<T> {
    //implemento un metodo para listar los productos.
    List<T> listar() throws SQLException;
    //implementamos un metodo para buscar un producto por id
    T porId(Long id) throws SQLException;
    //implementamos un metodo para guardar la informacion en la bbdd
    void guardar(T t)throws  SQLException;
    //implementamos un metodo para eliminar.
    void eliminar(Long id) throws SQLException;
    //implementar un metodo para desactivar el producto.
    void desactivar(Long id) throws SQLException;
    //implementar un metodo para activar el producto.
    void activar(Long id) throws SQLException;


}
