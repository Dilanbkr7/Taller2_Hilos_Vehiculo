package modelo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Vehiculo {

    private String placa;
    private String marca;
    private String modelo;
    private String color;
    private int anio;

    public Vehiculo(String placa, String marca, String modelo, String color, int anio) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.anio = anio;
    }
}