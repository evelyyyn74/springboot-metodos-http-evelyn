package mx.edu.utez.demo.controller;


import mx.edu.utez.demo.DTOs.CreatePersonaDTO;
import mx.edu.utez.demo.Service.PersonaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/persona")
@CrossOrigin (origins = "*")
public class ControllerPersona {

    PersonaService personaService;

    public ControllerPersona(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping("")
    public ResponseEntity<Object> getAll(){

   Map<String, Object> mapResponse = personaService.getAllPersonas();

        //return ResponseEntity.ok("lista de tods las personas");
        return new ResponseEntity<>(HttpStatus.OK);
    }



    @PostMapping("")
    public ResponseEntity<Object> getById(@PathVariable Integer id){

        Map<String, Object> respuesta = personaService.getPersonaById(id);
        return new ResponseEntity<>(HttpStatus.OK);
        //return ResponseEntity.ok("Persona con id:" + id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(
            @PathVariable Integer id,
            @RequestBody CreatePersonaDTO createPersonaDTO)
    {

        Map<String,Object> Respuesta = personaService.actualizarPersona(id, createPersonaDTO);

        System.out.printf(createPersonaDTO.getNombre());
        System.out.printf(createPersonaDTO.getApellido());
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Integer id){
        return ResponseEntity.ok("Eliminar persona con id "+ id);
    }

    /*
    * public Map<String, Object> getPersonById(Integer id){
    *
    * }
    *
    *
    * */
    


}
