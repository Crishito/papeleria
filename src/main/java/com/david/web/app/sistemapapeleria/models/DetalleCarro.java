package com.david.web.app.sistemapapeleria.models;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DetalleCarro {
    private List<ItemCarro> items;
    private static final double IVA_TASA = 0.15;
    public DetalleCarro() {
        this.items = new ArrayList<>();
    }
    public void addItem(ItemCarro itemCarro) {
        if (this.items.contains(itemCarro)){
            Optional<ItemCarro> opcionalItem = this.items.stream().filter(i->i.equals(itemCarro)).findAny();
            if(opcionalItem.isPresent()){
                ItemCarro i = opcionalItem.get();
                i.setCantidad(i.getCantidad()+itemCarro.getCantidad());
            }
        }else{
            this.items.add(itemCarro);
        }
    }

    public List<ItemCarro> getItems() {
        return items;
    }
    public double getSubtotal() {
        return items.stream().mapToDouble(ItemCarro::getSubtotal).sum();
    }
    public double getIva(){
        return getSubtotal()*IVA_TASA;
    }

    public double getTotal() {
        return getSubtotal()*(1+IVA_TASA);
    }

    public void updateCantidad(Long idProducto, int delta) {
        // Buscamos el item en la lista
        Optional<ItemCarro> itemOptional = items.stream()
                .filter(i -> i.getProducto().getIdProducto() == idProducto) // Ojo: getIdProducto() o getId() según tu modelo
                .findAny();

        if (itemOptional.isPresent()) {
            ItemCarro item = itemOptional.get();
            int nuevaCantidad = item.getCantidad() + delta;

            if (nuevaCantidad > 0) {
                item.setCantidad(nuevaCantidad);
            } else {
                // Si la cantidad llega a 0, quitamos el producto del carro
                items.remove(item);
            }
        }
    }

    // Método para eliminar un producto directamente (Botón de basura)
    public void eliminarItem(Long idProducto) {
        items.removeIf(i -> i.getProducto().getIdProducto() == idProducto);
    }

}
