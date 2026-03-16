package itsqmet.Controller;

import itsqmet.Entity.AuditoriaVehiculo;
import itsqmet.Entity.Vehiculo;
import itsqmet.Repository.AuditoriaRepository;
import itsqmet.Repository.VehiculosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.List;

@Controller
@RequestMapping("/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculosRepository vehiculoRepository;

    @Autowired
    private AuditoriaRepository auditoriaRepository;

    @Autowired
    private DataSource dataSource;

    @GetMapping
    public String listarVehiculos(Model model) {
        model.addAttribute("vehiculo", new Vehiculo());
        model.addAttribute("vehiculos", vehiculoRepository.findAll());
        List<AuditoriaVehiculo> auditoria = auditoriaRepository.findTop20ByOrderByFechaAccionDesc();
        model.addAttribute("auditoria", auditoria);
        return "vehiculos";
    }

    // Usa el procedimiento registrar_vehiculo — resuelve las FKs internamente
    @PostMapping("/guardar")
    public String guardarVehiculo(@ModelAttribute Vehiculo vehiculo) {
        try (Connection conn = dataSource.getConnection();
             CallableStatement stmt = conn.prepareCall(
                     "CALL registrar_vehiculo(?,?,?,?,?,?,?,?)")) {

            stmt.setString(1, vehiculo.getPlaca());
            stmt.setString(2, vehiculo.getMarca());
            stmt.setString(3, vehiculo.getTipo());
            stmt.setString(4, vehiculo.getModelo());
            stmt.setInt   (5, vehiculo.getAnio());
            stmt.setString(6, vehiculo.getColor());
            stmt.setString(7, vehiculo.getPropietario());
            stmt.setString(8, vehiculo.getTelefono());
            stmt.execute();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/vehiculos";
    }

    @GetMapping("/editar/{id}")
    public String editarVehiculo(@PathVariable Long id, Model model) {
        Vehiculo v = vehiculoRepository.findById(id).orElseThrow();
        model.addAttribute("vehiculo", v);
        model.addAttribute("vehiculos", vehiculoRepository.findAll());
        List<AuditoriaVehiculo> auditoria = auditoriaRepository.findTop20ByOrderByFechaAccionDesc();
        model.addAttribute("auditoria", auditoria);
        return "vehiculos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarVehiculo(@PathVariable Long id) {
        vehiculoRepository.deleteById(id);
        return "redirect:/vehiculos";
    }
}