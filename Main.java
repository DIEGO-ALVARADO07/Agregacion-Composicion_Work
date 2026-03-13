package Class;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== EJERCICIOS UML =====\n");

        ejercicio1();
        ejercicio2();
        ejercicio3();
        ejercicio4();
        ejercicio5();
        ejercicio6();
        ejercicio7();
        ejercicio8();
        ejercicio9();
        ejercicio10();
    }

    // ===============================
    // 1. CLINICA ODONTOLOGICA
    // ===============================
    static void ejercicio1() {

        Trabajador trabajador = new Trabajador();
        trabajador.nombre = "Carlos";

        Paciente paciente = new Paciente();
        paciente.nombre = "Ana";

        Tratamiento tratamiento = new Tratamiento();
        tratamiento.diagnostico = "Caries";

        Sesion sesion = new Sesion();
        sesion.procedimiento = "Limpieza";

        tratamiento.sesiones.add(sesion);
        paciente.tratamientos.add(tratamiento);
        trabajador.pacientes.add(paciente);

        System.out.println("1. Clinica -> Paciente: " + paciente.nombre +
                " Tratamiento: " + tratamiento.diagnostico);
    }

    // ===============================
    // 2. EMPRESA EVENTOS
    // ===============================
    static void ejercicio2() {

        Evento evento = new Evento();
        evento.nombre = "Conferencia Tech";

        ClienteEvento cliente = new ClienteEvento();
        cliente.nombre = "Empresa X";

        Proveedor proveedor = new Proveedor();
        proveedor.nombre = "AudioPro";

        ActividadEvento actividad = new ActividadEvento();
        actividad.responsable = "Luis";

        evento.cliente = cliente;
        evento.proveedores.add(proveedor);
        evento.actividades.add(actividad);

        System.out.println("2. Evento: " + evento.nombre +
                " Cliente: " + cliente.nombre);
    }

    // ===============================
    // 3. TALLER AUTOMOTRIZ
    // ===============================
    static void ejercicio3() {

        Propietario propietario = new Propietario();
        propietario.nombre = "Pedro";

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.placa = "ABC123";

        OrdenServicio orden = new OrdenServicio();
        orden.descripcionProblema = "Falla motor";

        TrabajoRealizado trabajo = new TrabajoRealizado();
        trabajo.descripcionTrabajo = "Cambio aceite";

        orden.trabajos.add(trabajo);
        vehiculo.ordenes.add(orden);
        propietario.vehiculos.add(vehiculo);

        System.out.println("3. Vehiculo: " + vehiculo.placa +
                " Trabajo: " + trabajo.descripcionTrabajo);
    }

    // ===============================
    // 4. STREAMING
    // ===============================
    static void ejercicio4() {

        Usuario usuario = new Usuario();
        usuario.nombre = "Juan";

        Plan plan = new Plan();
        plan.nombre = "Premium";

        Serie serie = new Serie();
        serie.titulo = "Dark";

        Temporada temporada = new Temporada();
        temporada.numero = 1;

        Episodio episodio = new Episodio();
        episodio.titulo = "Inicio";

        temporada.episodios.add(episodio);
        serie.temporadas.add(temporada);
        usuario.plan = plan;

        System.out.println("4. Usuario: " + usuario.nombre +
                " Serie: " + serie.titulo);
    }

    // ===============================
    // 5. SEGURIDAD
    // ===============================
    static void ejercicio5() {

        Guardia guardia = new Guardia();
        guardia.nombre = "Mario";

        Empresa empresa = new Empresa();
        empresa.nombre = "Banco ABC";

        Servicio servicio = new Servicio();
        servicio.duracion = 8;

        Turno turno = new Turno();
        turno.horaInicio = "08:00";

        servicio.empresa = empresa;
        servicio.guardias.add(guardia);
        servicio.turnos.add(turno);

        System.out.println("5. Servicio empresa: " + empresa.nombre +
                " Guardia: " + guardia.nombre);
    }

    // ===============================
    // 6. COLEGIO
    // ===============================
    static void ejercicio6() {

        Docente docente = new Docente();
        docente.nombre = "Laura";

        Curso curso = new Curso();
        curso.nombre = "Matematicas";

        Evaluacion evaluacion = new Evaluacion();
        evaluacion.porcentaje = 50;

        curso.evaluaciones.add(evaluacion);
        docente.cursos.add(curso);

        System.out.println("6. Curso: " + curso.nombre +
                " Evaluacion: " + evaluacion.porcentaje + "%");
    }

    // ===============================
    // 7. CONSTRUCCION
    // ===============================
    static void ejercicio7() {

        Ingeniero ingeniero = new Ingeniero();
        ingeniero.nombre = "Roberto";

        Proyecto proyecto = new Proyecto();
        proyecto.nombre = "Edificio Centro";

        Etapa etapa = new Etapa();
        etapa.nombre = "Cimentacion";

        ActividadConstruccion actividad = new ActividadConstruccion();
        actividad.descripcion = "Excavacion";

        etapa.actividades.add(actividad);
        proyecto.etapas.add(etapa);
        ingeniero.proyectos.add(proyecto);

        System.out.println("7. Proyecto: " + proyecto.nombre +
                " Etapa: " + etapa.nombre);
    }

    // ===============================
    // 8. GIMNASIO
    // ===============================
    static void ejercicio8() {

        Cliente cliente = new Cliente();
        cliente.nombre = "Andres";

        PlanEntrenamiento plan = new PlanEntrenamiento();
        plan.nombre = "Hipertrofia";

        Rutina rutina = new Rutina();
        rutina.nombre = "Pecho";

        Ejercicio ejercicio = new Ejercicio();
        ejercicio.nombre = "Press banca";

        rutina.ejercicios.add(ejercicio);
        plan.rutinas.add(rutina);
        cliente.planes.add(plan);

        System.out.println("8. Cliente: " + cliente.nombre +
                " Ejercicio: " + ejercicio.nombre);
    }

    // ===============================
    // 9. AGENCIA VIAJES
    // ===============================
    static void ejercicio9() {

        ClienteViaje cliente = new ClienteViaje();
        cliente.nombre = "Sofia";

        Viaje viaje = new Viaje();
        viaje.destino = "Paris";

        ReservaHotel hotel = new ReservaHotel();
        hotel.nombreHotel = "Hilton";

        ActividadViaje actividad = new ActividadViaje();
        actividad.nombre = "Tour Eiffel";

        viaje.reservas.add(hotel);
        viaje.actividades.add(actividad);
        cliente.viajes.add(viaje);

        System.out.println("9. Viaje a: " + viaje.destino +
                " Hotel: " + hotel.nombreHotel);
    }

    // ===============================
    // 10. EDITORIAL
    // ===============================
    static void ejercicio10() {

        Autor autor = new Autor();
        autor.nombre = "Gabriel Garcia Marquez";

        Libro libro = new Libro();
        libro.titulo = "Cien años de soledad";

        Capitulo capitulo = new Capitulo();
        capitulo.titulo = "Capitulo 1";

        libro.capitulos.add(capitulo);
        autor.libros.add(libro);

        System.out.println("10. Libro: " + libro.titulo +
                " Capitulo: " + capitulo.titulo + "\n");
    }
}

// ===============================
// CLASES
// ===============================

class Sesion {
    String fecha;
    String procedimiento;
}

class Tratamiento {
    String fechaInicio;
    String diagnostico;
    double costoEstimado;
    List<Sesion> sesiones = new ArrayList<>();
}

class Paciente {
    String nombre;
    String documento;
    String telefono;
    List<Tratamiento> tratamientos = new ArrayList<>();
}

class Trabajador {
    String nombre;
    String especialidad;
    String numeroTarjetaProfesional;
    List<Paciente> pacientes = new ArrayList<>();
}

class ActividadEvento {
    String horaInicio;
    int duracion;
    String responsable;
}

class Proveedor {
    String nombre;
    String nit;
    String categoria;
}

class ClienteEvento {
    String nombre;
    String nit;
}

class Evento {
    String nombre;
    String fecha;
    String lugar;
    ClienteEvento cliente;
    List<Proveedor> proveedores = new ArrayList<>();
    List<ActividadEvento> actividades = new ArrayList<>();
}

class TrabajoRealizado {
    String descripcionTrabajo;
    double costo;
}

class OrdenServicio {
    String fecha;
    String descripcionProblema;
    String mecanico;
    List<TrabajoRealizado> trabajos = new ArrayList<>();
}

class Vehiculo {
    String marca;
    String modelo;
    String placa;
    List<OrdenServicio> ordenes = new ArrayList<>();
}

class Propietario {
    String nombre;
    String telefono;
    String numeroIdentificacion;
    List<Vehiculo> vehiculos = new ArrayList<>();
}

class Episodio {
    String titulo;
    int duracion;
}

class Temporada {
    int numero;
    List<Episodio> episodios = new ArrayList<>();
}

class Serie {
    String titulo;
    List<Temporada> temporadas = new ArrayList<>();
}

class Plan {
    String nombre;
    double valor;
    String beneficio;
}

class Usuario {
    String nombre;
    String numeroIdentificacion;
    String telefono;
    Plan plan;
}

class Turno {
    String horaInicio;
    String horaFin;
}

class Guardia {
    String nombre;
    String documento;
}

class Empresa {
    String nombre;
}

class Servicio {
    String fechaInicio;
    int duracion;
    Empresa empresa;
    List<Guardia> guardias = new ArrayList<>();
    List<Turno> turnos = new ArrayList<>();
}

class Evaluacion {
    String fecha;
    int porcentaje;
}

class Curso {
    String nombre;
    String codigo;
    List<Evaluacion> evaluaciones = new ArrayList<>();
}

class Docente {
    String nombre;
    String especialidad;
    List<Curso> cursos = new ArrayList<>();
}

class Estudiante {
    String nombre;
    String documento;
    List<Curso> cursos = new ArrayList<>();
}

class ActividadConstruccion {
    String descripcion;
    int duracion;
}

class Etapa {
    String nombre;
    List<ActividadConstruccion> actividades = new ArrayList<>();
}

class Proyecto {
    String nombre;
    String ubicacion;
    double presupuesto;
    List<Etapa> etapas = new ArrayList<>();
}

class Ingeniero {
    String nombre;
    String especialidad;
    List<Proyecto> proyectos = new ArrayList<>();
}

class Ejercicio {
    String nombre;
    int repeticiones;
}

class Rutina {
    String nombre;
    List<Ejercicio> ejercicios = new ArrayList<>();
}

class PlanEntrenamiento {
    String nombre;
    List<Rutina> rutinas = new ArrayList<>();
}

class Cliente {
    String nombre;
    String documento;
    List<PlanEntrenamiento> planes = new ArrayList<>();
}

class Entrenador {
    String nombre;
    String especialidad;
    List<Cliente> clientes = new ArrayList<>();
}

class ReservaHotel {
    String nombreHotel;
    int noches;
}

class ActividadViaje {
    String nombre;
    String fecha;
}

class Viaje {
    String destino;
    String fecha;
    double costo;
    List<ReservaHotel> reservas = new ArrayList<>();
    List<ActividadViaje> actividades = new ArrayList<>();
}

class ClienteViaje {
    String nombre;
    String documento;
    List<Viaje> viajes = new ArrayList<>();
}

class Capitulo {
    String titulo;
    int numeroPaginas;
}

class Libro {
    String titulo;
    String isbn;
    String fechaPublicacion;
    List<Capitulo> capitulos = new ArrayList<>();
}

class Autor {
    String nombre;
    String nacionalidad;
    List<Libro> libros = new ArrayList<>();
}