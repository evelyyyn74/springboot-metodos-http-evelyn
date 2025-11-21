package mx.edu.utez.demo.controller;

import mx.edu.utez.demo.DTOs.CreateMascotaDTO;
import mx.edu.utez.demo.Service.MascotaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

    @RestController
    @RequestMapping("/api/mascota")
    public class ControllerMascota {
        @GetMapping("")
        public ResponseEntity<Object> getAll(){
            MascotaService mascotaService = new MascotaService();
            Map<String, Object> mapResponse = mascotaService.getAllMascotas();
            //return ResponseEntity.ok("lista de tods las mascotas");
            return new ResponseEntity<>(mapResponse, HttpStatus.OK);
        }

        @GetMapping("/{id}")
        public ResponseEntity<Object> getById(@PathVariable Integer id){
            return ResponseEntity.ok("Mascota con id: " + id);
        }

        @PostMapping("")
        public ResponseEntity<Object> create(@RequestBody CreateMascotaDTO createMascotaDTO){
            System.out.println(createMascotaDTO.getNombre());
            System.out.println(createMascotaDTO.getEdad());
            System.out.println(createMascotaDTO.getDueno());
            return ResponseEntity.ok("Crear una nueva mascota");
        }

        @PutMapping("/{id}")
        public ResponseEntity<Object> update(
                @PathVariable Integer id,
                @RequestBody CreateMascotaDTO createMascotaDTO
        ){
            return ResponseEntity.ok("Actualizar mascota con id "+ id);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Object> delete(@PathVariable Integer id){
            return ResponseEntity.ok("Eliminar mascota con id " + id);
        }

        /*
         * public Map<String, Object> getPersonById(Integer id){
         *
         * }
         *
         *
         * */




    }
