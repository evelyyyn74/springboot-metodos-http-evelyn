package mx.edu.utez.demo.Service;

import mx.edu.utez.demo.DTOs.CreatePersonaDTO;
import mx.edu.utez.demo.model.Persona;
import mx.edu.utez.demo.repository.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PersonaService {

    PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository){
        this.personaRepository = personaRepository;
    }


    public Map<String, Object> getAllPersonas(){
        Map<String, Object> mapResponse = new HashMap<>();


        List listPersons = personaRepository.findAll();

        Persona unaPersona = new Persona();
        unaPersona.setId(1);
        unaPersona.setNombre("Juan");
        unaPersona.setApellidos("Perez");
        Persona unaPersona2 = new Persona();
        unaPersona2.setId(2);
        unaPersona2.setNombre("Ale");
        unaPersona2.setApellidos("Ramirez");
        listPersons.add(unaPersona);
        listPersons.add(unaPersona2);

        mapResponse.put("listpersons", listPersons);
        mapResponse.put("Mensaje", "Resultado exitoso");
        return mapResponse;
    }

    public Map<String, Object>getPersonaById(Integer id){
        Map<String, Object> mapResponse = new HashMap<>();
        Persona unaPersona = new Persona();
        unaPersona.setId(id);
        unaPersona.setNombre("Evelyn");
        unaPersona.setApellidos("Barragan");

        mapResponse.put("person", unaPersona);

        return mapResponse;
    }


    public Map<String, Object> actualizarPersona(Integer id, CreatePersonaDTO createPersonaDTO) {

        Map<String,Object> mapResponse = new HashMap<>();
        mapResponse.put("mensaje", "Persona actualizada exitosamente");
        mapResponse.put("person", createPersonaDTO);
        return mapResponse;
    }
}
