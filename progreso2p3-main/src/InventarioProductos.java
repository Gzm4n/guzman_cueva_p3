import java.util.ArrayList;

public class InventarioProductos {
    private ArrayList<Producto> inventario;

    public InventarioProductos(){
        inventario=new ArrayList<Producto>();
    }

    public ArrayList<Producto> getInventario() {
        return inventario;
    }

    public void setInventario(ArrayList<Producto> inventario) {
        this.inventario = inventario;
    }

    public void setDefault(){
        inventario.add(new Producto(001, "Doritos", 0.65));
        inventario.add(new Producto(002, "Ruffles", 0.45));
        inventario.add(new Producto(003, "Pepsi", 1.30));
        inventario.add(new Producto(004, "Inacake", 1.25));
        inventario.add(new Producto(005, "Marshmallow", 2.5));
    }

    public void addProduct (Producto producto){
        inventario.add(producto);
    }

    public boolean checkId(Producto pChecked){
        for(Producto p: inventario){
            if (p.getId()==pChecked.getId()){
                return false;
            }
        }
        return true;
    }

    public Producto searchByName(String nombre){
        for (Producto p: inventario){
            if (p.getNombre().equals(nombre)){
                return p;
            }
        }
        return null;
    }

    public void ordenarPrecio(){ //Algoritmo Burbuja
        Producto aux;
        for(int i = 0; i < (inventario.size() - 1); i++){
            for(int j=i+1; j<inventario.size(); j++){
                if(inventario.get(i).getPrecio()<inventario.get(j).getPrecio()){
                    aux= inventario.get(i);
                    inventario.set(i, inventario.get(j));
                    inventario.set(j, aux);
                }
            }
        }
    }

    public void ordenarID(){ //Algoritmo Burbuja
        Producto aux;
        for(int i = 0; i < inventario.size() - 1; i++){
            for(int j=i+1; j < inventario.size(); j++){
                if(inventario.get(i).getId()>inventario.get(j).getId()){
                    aux= inventario.get(i);
                    inventario.set(i, inventario.get(j));
                    inventario.set(j, aux);
                }
            }
        }
    }

    public String busqueda(int id){
        int i= 0;
        int s= inventario.size()-1;
        int c;

        while (i <= s){
            c= (i+s)/2;
            if(inventario.get(c).getId()==id){
                return inventario.get(c).toString();
            }else if (id < inventario.get(c).getId()){
                s= c-1;
            }else{
                i= c+1;
            }
        }
        return "";
    }
}

