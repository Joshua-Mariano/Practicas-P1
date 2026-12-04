/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author lilia
 */
public class ProcesarDatos {
        
        //Atributos privados:
        private String nombres = "";
        private String apellidos = "";
        private String matricula = "";
        private String cuatrimestre = "";
        
        // Metodo de capturar datos:
        
        public void capturarDatos(String matricula, String nombres, String apellidos, String cuatrimestre){
            this.matricula = matricula.trim(); // Por si el usuario ingresa un espacio en algun campo
            this.nombres = nombres.trim();
            this.apellidos = apellidos.trim();
            this.cuatrimestre = cuatrimestre.trim();
        }
        
        // Metodo de presentar los Datos:
        
        public String presentarDatos(){
            
            String mostrarM = matricula.isEmpty() ? "(sin datos)" : matricula;
            String mostrarN = nombres.isEmpty() ? "(sin datos)" : nombres;
            String mostrarA = apellidos.isEmpty() ? "(sin datos)" : apellidos;
            String mostrarC = cuatrimestre.isEmpty() ? "(sin datos)" : cuatrimestre;
            return "Matricula: " + mostrarM + "\nNombres: " + mostrarN + "\nApellidos: " + mostrarA + "\nCuatrimestre: " + mostrarC;
        }
        
        // Metodo para ver si hay datos o no:
        
        public boolean hayDatos(){
            if (!matricula.isEmpty() || !nombres.isEmpty() || !apellidos.isEmpty() || !cuatrimestre.isEmpty())
                return true;
            else
                return  false;
        }
}
