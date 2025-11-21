package mx.edu.utez.demo.model;

import java.util.UUID;

public class Mascota {

        private Integer id;
        private String nombreMascota;
        private int edad;
        private String dueno;


        public int getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getNombreMascota() {
            return nombreMascota;
        }

        public void setNombreMascota(String nombreMascota) {
            this.nombreMascota = nombreMascota;
        }

        public Integer getEdad() {
            return edad;
        }

        public void setEdad(int edad) {
            this.edad = edad;
        }

        public String getDueno() {
            return dueno;
        }

        public void setDueno(String dueno) {
            this.dueno = dueno;
        }

}
