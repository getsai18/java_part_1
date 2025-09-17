package models;
public class Carro{
    private String nombre;
    private String modelo;

    public Carro(String nombre, String modelo){
        this.nombre = nombre;
        this.modelo = modelo;
    }

    public Carro(){
        
    }

    public String getNombre(){
        return nombre;
    }

    public String getModelo(){
        return modelo;
    }



    public void imprimir(Carro carro){
        System.out.println("El nombre del carro es: "+carro.getNombre()+" Y el modelo es: "+carro.getModelo());
    }
}