package com.quiet.empaques.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "disenos_empaque")
public class DisenoEmpaque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del diseño es obligatorio")
    @Size(min = 3, max = 50, message = "El nombre del diseño debe tener entre 3 y 50 caracteres")
    @Column(name = "nombre_diseno", nullable = false, length = 50)
    private String nombreDiseno;

    @NotBlank(message = "El tipo de empaque es obligatorio")
    @Column(name = "tipo_empaque", nullable = false, length = 30)
    private String tipoEmpaque;

    @NotBlank(message = "El material es obligatorio")
    @Column(nullable = false, length = 30)
    private String material;

    @NotBlank(message = "El color principal es obligatorio")
    @Size(max = 30, message = "El color principal no puede superar 30 caracteres")
    @Column(name = "color_principal", nullable = false, length = 30)
    private String colorPrincipal;

    @Min(value = 1, message = "La cantidad debe ser mínimo 1")
    @Column(nullable = false)
    private int cantidad;

    @Size(max = 200, message = "La descripción no puede superar 200 caracteres")
    @Column(length = 200)
    private String descripcion;

    public DisenoEmpaque() {
    }

    public DisenoEmpaque(Long id, String nombreDiseno, String tipoEmpaque, String material,
                         String colorPrincipal, int cantidad, String descripcion) {
        this.id = id;
        this.nombreDiseno = nombreDiseno;
        this.tipoEmpaque = tipoEmpaque;
        this.material = material;
        this.colorPrincipal = colorPrincipal;
        this.cantidad = cantidad;
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreDiseno() {
        return nombreDiseno;
    }

    public void setNombreDiseno(String nombreDiseno) {
        this.nombreDiseno = nombreDiseno;
    }

    public String getTipoEmpaque() {
        return tipoEmpaque;
    }

    public void setTipoEmpaque(String tipoEmpaque) {
        this.tipoEmpaque = tipoEmpaque;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getColorPrincipal() {
        return colorPrincipal;
    }

    public void setColorPrincipal(String colorPrincipal) {
        this.colorPrincipal = colorPrincipal;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}