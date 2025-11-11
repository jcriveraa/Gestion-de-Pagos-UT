package com.systempaymentut.proyecto_fullstack_backend_ut.web;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.systempaymentut.proyecto_fullstack_backend_ut.entities.Estudiante;
import com.systempaymentut.proyecto_fullstack_backend_ut.entities.Pago;
import com.systempaymentut.proyecto_fullstack_backend_ut.enums.PagoStatus;
import com.systempaymentut.proyecto_fullstack_backend_ut.enums.TypePago;
import com.systempaymentut.proyecto_fullstack_backend_ut.repository.EstudianteRepository;
import com.systempaymentut.proyecto_fullstack_backend_ut.repository.PagoRepository;
import com.systempaymentut.proyecto_fullstack_backend_ut.services.PagoService;

//define la clase como un controlador REST
@RestController
@CrossOrigin("*")//permite que esta API sea accesible desde cualquier dominio
public class pagoController {
    
    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private PagoService pagoService;

    //METODOS PARA EL MANEJO DE ESTUDIANTES

    //metodo que me devuelva la lista con todos los estudiantes
    @GetMapping("/estudiantes")
    public List<Estudiante> listarEstudiantes(){
        return estudianteRepository.findAll();//retorna todos los estudiantes desde la bd
    }

    //metodo que devuelva un estudiante en especifico
    @GetMapping("/estudiantes/{codigo}")
    public Estudiante listarEstudiantePorCodigo(@PathVariable String codigo){
        return estudianteRepository.findByCodigo(codigo);//busca el estudiante por su codigo 
    }

    //metodo que lista estudiantes segun el programa academico
    @GetMapping("/estudiantesPorPrograma")
    public List<Estudiante> listarEstudiantesPorPrograma(@RequestParam String programaId){
        return estudianteRepository.findByProgramaId(programaId);//busca el estudiante por su codigo 
    }

    //METODOS PARA EL MANEJO DE PAGOS       
    
    //METODO QUE DEVUELVA LA LISTA CON TODOS LOS PAGOS REGISTRADOS
    @GetMapping("/pagos")
    public List<Pago> listarPagos(){
        return pagoRepository.findAll();//retorna todos los pagos desde la bd
    }

    //metodo que devuelva un pago en especifico segun su id
    @GetMapping("/pagos/{id}")
    public Pago listartPagoPorId(@PathVariable Long id){
        return pagoRepository.findById(id).get(); //busca un pago por su ID
    }

    //metodo que lista los pagos hechos por un estudiante en especifico segun su codigo
    @GetMapping("/estudiantes/{codigo}/pagos")
    public List<Pago> listarPagosPorCodigoEstudiante(@PathVariable String codigo){
        return pagoRepository.findByEstudianteCodigo(codigo);//retorna todos los pagos desde la bd
    }

    //metodo que liste los pagos segun su estado (CREADO, VALIDADO, RECHAZADO)
    @GetMapping("/pagosPorStatus")
    public List<Pago> listarPagosPorstatus(@RequestParam PagoStatus status){
        return pagoRepository.findByStatus(status);
    }

     //metodo que liste los pagos segun su tipo (EFECTIVO, CHEQUE, TRANSFERENCIA, DEPOSITO)
     @GetMapping("/pagos/porTipo")
     public List<Pago> listarPagosPorType(@RequestParam TypePago typePago){
         return pagoRepository.findByType(typePago);
     }

     //metodo para actualizar un estado de pago
     @PutMapping("pagos/{pagoId}/actualizarPago")
     public Pago actualizarStatusDePago(@RequestParam PagoStatus status, @PathVariable Long pagoId){
        return pagoService.actualizarPagoPorStatus(status,pagoId);//llama al servicio actualizar el esstado del pago
     }
     
     //metodo para registrar un pago con archivo adjunto pdf como comprobante
     @PostMapping(path = "/pagos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
     public Pago guardarPago(
        @RequestParam("file") MultipartFile file, //archivo adjunto
        double cantidad,
        TypePago type,
        LocalDate date,
        String codigoEstudiante)throws IOException{
            return pagoService.savePago(file, cantidad, type, date, codigoEstudiante);//guarda el pago en la bd
        }

    //metodo que devuelve un archvivo asociado en formato pdf
    @GetMapping(value = "/pagoFile/{pagoId}", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] listarArchivoPorId(@PathVariable Long pagoId) throws IOException{
        return pagoService.getArchivoPorId(pagoId);
    }

}




