package com.david.web.app.manejodesesiones.models;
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

}
