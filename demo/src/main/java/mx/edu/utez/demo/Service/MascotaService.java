package mx.edu.utez.demo.Service;

import mx.edu.utez.demo.model.Mascota;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import java.util.*;

public class MascotaService {
    public Map<String, Object> getAllMascotas(){



        Map<String, Object> mapResponse = new LinkedHashMap<>();
        mapResponse.put("Mensaje", "Tarea de ejemplo");
        List listPets = new ArrayList();



        Mascota unaMascota = new Mascota();
        unaMascota.setId(1);
        unaMascota.setNombreMascota("Kuka");
        unaMascota.setEdad(6);
        unaMascota.setDueno("Evelyn");
        Mascota unaMascota2 = new Mascota();
        unaMascota2.setId(2);
        unaMascota2.setNombreMascota("Roky");
        unaMascota2.setEdad(5);
        unaMascota2.setDueno("Monic");
        listPets.add(unaMascota);
        listPets.add(unaMascota2);



        mapResponse.put("Mascotas", listPets);
        //mapResponse.put("Mensaje", "Mascotas");
        mapResponse.put("UUID", UUID.randomUUID());

        return mapResponse;
    }
}
