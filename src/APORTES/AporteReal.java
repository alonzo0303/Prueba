/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package APORTES;

/**
 *
 * @author usuario
 */
public class AporteReal {
    private double monto;
    private String fecha;
    private String Obs;
    private String IntegranteDNI;

    public AporteReal(double monto, String fecha, String obs, String IntegranteDNI){
        this.monto=monto;
        this.fecha=fecha;
        this.Obs=Obs;
        this.IntegranteDNI=IntegranteDNI;
    }
    public Double getmonto(){
        return monto;
    }
    public void setmonto(double monto){
        this.monto=monto;
    }
    public String getfecha(){
    return fecha;
}
    public void setfecha(String fecha){
        this.fecha=fecha;
    }
    public String getObs(){
        return Obs;
    }
    public void setOBs(String Obs){
        this.Obs=Obs;
    }
    public String getIntegranteDNI(){
        return IntegranteDNI;
    }
@Override
    public String toString() { //usando para cambiar ese metodo madre de object(public class integrantes)
        return "monto: " + monto + " | fecha: " + fecha + 
               " | Obs: " + Obs + " | IntegranetDNI: S/" + IntegranteDNI;
               
    }
}

