package com.example.Examen4B.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateReportDTO {
    @NotBlank(message="El nombre del producto es obligatorio")
    @Size(min=2,max=50,message="El nombre debe tener entre 2 y 50 caracteres")
    private String productName;

    @NotBlank(message="La descripcion es obligatoria")
    @Size(min=2,max=50,message="El nombre debe tener entre 2 y 50 caracteres")
    private String problemDescription;

    @NotBlank(message="La fecha es obligatoria")
    @Size(min=2,max=50,message="debes poner la fecha")
    private String reportDate;

    public CreateReportDTO() {}

    public CreateReportDTO(String productName, String problemDescription, String reportDate) {
        this.productName = productName;
        this.problemDescription = problemDescription;
        this.reportDate = reportDate;
    }
    //getters y setters
    public String getProductName() {return productName;}
    public void setProductName(String productName) {this.productName = productName;}

    public String getProblemDescription() {return problemDescription;}
    public void setProblemDescription(String problemDescription) {this.problemDescription = problemDescription;}

    public String getReportDate() {return reportDate;}
    public void setReportDate(String reportDate) {this.reportDate = reportDate;}

}
