        Las clases encontradas por proyecto.
    
1.  Clínica Odontológica
    - Clases:
        
        1.1  Trabajador
            - nombre;
            - especialidad;
            - número de tarjeta profesional;

        1.2 Paciente
            - nombre;
            - documento;
            - teléfono;

        1.3 Tratamiento
            - fecha de inicio;
            - diagnóstico;
            - costo estimado;

        1.4 Sesión
            - fecha;
            - procedimiento realizado;

    - Relaciones: 
        
        1.1 Trabajador - Paciente (Agregación)
            - La dependencia la tiene el trabajador, puesto que estamos mirando el software desde el punto de vista de la empresa, por ende, el trabajador requiere conocer los pacientes que tiene por atender y un paciente siempre va a tener el mismo trabajador.
        
        1.2 Paciente - Tratamiento (Agregación)
            - La dependencia la tiene paciente, puesto que el usuario es el que necesita poder en listar o visualizar todos los tratamientos que se le van a realizar, por ende, el usuario requiere conocer los tratamientos que se le van a realizar.

        1.3 Tratamiento - Sesión (Composición)
            - La dependencia entre estas 2 clases es de composicióin, dado a que si un tratamiento se elimina, las sesiones que estas llevan daparecen, cada tratamiento es diferente y contiene un procedimiento diferente, por ende, cuando un tratamiento se elimina, por lógica, se debe de eliminar las sesiones.

2.  Empresa de Eventos
    - Clases: 
        1.1 Eventos: 
            - Nombre;
            - Fecha;
            - Lugar;
        
        1.2 Cliente:
            - Nombre;
            - Nit; 
        
        1.3 Proveedores: 
            - Nombre;
            - Nit;
            - Categoría;
        
        1.4 Actividades: 
            - HoraInicio;
            - Duración;
            - Responsable;

    - Relaciones: 
        1.1 Evento - Cliente (Composición):
            La dependencia entre estas 2 clases es alta, debido a la personalización de cada uno de los eventos por cliente. Esto quiere decir que si un cliente decide no continuar con el servicio solicitado a la empresa, se le eliminara el registro a su evento, debido a que cada cliente va tener su propio evento personalizado. 
        
        1.2 Evento - Proveedor (Agregación):
            La dependencia entre estas 2 clases es baja, debido a que los proveedores no van a dejar de existir por la cancelación de un evento, ellos van a persistir mientras se requiera llamarlos o usarlos nuevamente.
        
        1.3 Evento - Actividad (Composición): 
            La dependencia entre estas 2 clases es alta, debido a que las actividades van a se asignadas a partir de un evento, sin un evento a realizar ninguna actividad va a existir. 

3. Taller Automotríz: 
    Clases: 
        1.1 Vehículos: 
            - Marca;
            - Modelo;
            - Placa;
            
        1.2 Propietario:
            - Nombre;
            - Telefono;
            - NumeroIdentificación;

        1.3 OrdenServicio:
            - Fecha;
            - DescripciónProblema;
            - Mecánico;

        1.4 TrabajoRealizado:
            - DescripciónTrabajo;
            - Costo;

    - Relaciones:
        1.1 Vehículo - Propietario (Composición):
            La dependencia entre estas 2 clases es fuerte, debido a que la clase propietario, aunque puede tener varios vehículos a su nombre, un vehículo solo puede llegar a tene un solo propietario. Es por esto que si el propietario llega a ser eliminado, se debe eliminar el registro de vehículo al no tener un propietario que lo respalde.
        
        1.2 Vehículo - OrdenServicio (Agregación):
            La dependencia entre estas 2 clases es débil, por lo cual cada una de estas clases propias puede existir sin ser interrumpidas una con la otra. La dependencia la llevaría en este caso vehículo.

        1.3 OrdenServicio - TrabajoRealizado (Composicón):
            La dependencia entre estas 2 clases es fuerte, debido a que la clase servicio encierra y empaqueta cada una de los trabajos realizados, es por esto que, si se llega a eliminar OrdenServicio se elimina TrabajoRealizado.

4. Plataforma Streaming: 
    Clases:
        1.1 Usuarios;
            - Nombre
            - NumeroIdentificacion;
            - Telefono;

        1.2 Plan;
            - Nombre;
            - Valor;
            - Beneficio;
        
        1.3 Serie;
            - Titulo;

        1.4 Temporada;
            - Numero;

        1.5 Episodio;
            - Titulo;
            - Duracion;

    - Relaciones:

        1.1 Usuario - Plan (Agregación):
            La dependencia entre estas dos clases es baja, debido a que un plan puede existir en la plataforma sin necesidad de que haya usuarios asociados. Los usuarios únicamente seleccionan un plan disponible, por lo tanto el plan puede seguir existiendo aunque un usuario deje de usar el servicio.

        1.2 Serie - Temporada (Composición):
            La dependencia entre estas clases es fuerte, ya que una temporada solo puede existir si existe previamente una serie. Si la serie se elimina del sistema, todas sus temporadas asociadas deben eliminarse.

        1.3 Temporada - Episodio (Composición):
            La dependencia entre estas clases también es fuerte, debido a que los episodios forman parte de una temporada. Si una temporada es eliminada, todos los episodios que pertenecen a ella desaparecen del sistema.


5. Empresa de Seguridad Privada
    - Clases:

        1.1 Guardia:
            - Nombre;
            - Documento;

        1.2 Servicio:
            - FechaInicio;
            - Duracion;

        1.3 Empresa:
            - Nombre;

        1.4 Turno:
            - HoraInicio;
            - HoraFin;

    - Relaciones:

        1.1 Servicio - Guardia (Agregación):
            La dependencia entre estas clases es baja, ya que los guardias son empleados de la empresa y pueden ser asignados a diferentes servicios. Si un servicio se elimina, los guardias continúan existiendo dentro de la empresa.

        1.2 Servicio - Empresa (Agregación):
            La empresa contratante puede solicitar diferentes servicios en distintos momentos, por lo tanto un servicio depende de una empresa que lo contrata, pero la empresa puede existir sin necesidad de tener servicios activos.

        1.3 Servicio - Turno (Composición):
            La dependencia entre estas clases es fuerte, ya que los turnos existen únicamente dentro de un servicio específico. Si el servicio se elimina del sistema, los turnos asociados también deben eliminarse.


6. Colegio
    - Clases:

        1.1 Estudiante:
            - Nombre;
            - Documento;

        1.2 Docente:
            - Nombre;
            - Especialidad;

        1.3 Curso:
            - Nombre;
            - Codigo;

        1.4 Evaluacion:
            - Fecha;
            - Porcentaje;

    - Relaciones:

        1.1 Docente - Curso (Agregación):
            La dependencia entre estas clases es baja, ya que un docente puede dictar varios cursos durante el año. Si un curso deja de existir, el docente continúa perteneciendo a la institución.

        1.2 Curso - Evaluacion (Composición):
            La dependencia entre estas clases es fuerte, ya que las evaluaciones pertenecen únicamente a un curso específico. Si el curso se elimina, las evaluaciones asociadas también desaparecen.

        1.3 Estudiante - Curso (Agregación):
            La dependencia entre estas clases es baja, porque los estudiantes pueden estar matriculados en varios cursos. Si un curso se elimina, el estudiante sigue existiendo dentro del sistema del colegio.


7. Empresa de Construcción
    - Clases:

        1.1 Proyecto:
            - Nombre;
            - Ubicacion;
            - Presupuesto;

        1.2 Ingeniero:
            - Nombre;
            - Especialidad;

        1.3 Etapa:
            - Nombre;

        1.4 Actividad:
            - Descripcion;
            - Duracion;

    - Relaciones:

        1.1 Ingeniero - Proyecto (Agregación):
            La dependencia entre estas clases es baja, ya que los ingenieros pueden participar en distintos proyectos de construcción. Si un proyecto finaliza o se elimina, el ingeniero continúa trabajando en otros proyectos.

        1.2 Proyecto - Etapa (Composición):
            La dependencia entre estas clases es fuerte, ya que las etapas forman parte de la estructura de un proyecto. Si el proyecto se elimina, las etapas asociadas dejan de existir.

        1.3 Etapa - Actividad (Composición):
            La dependencia entre estas clases también es fuerte, debido a que las actividades forman parte de cada etapa del proyecto. Si una etapa se elimina, todas las actividades relacionadas deben eliminarse.


8. Gimnasio
    - Clases:

        1.1 Cliente:
            - Nombre;
            - Documento;

        1.2 Entrenador:
            - Nombre;
            - Especialidad;

        1.3 PlanEntrenamiento:
            - Nombre;

        1.4 Rutina:
            - Nombre;

        1.5 Ejercicio:
            - Nombre;
            - Repeticiones;

    - Relaciones:

        1.1 Cliente - PlanEntrenamiento (Agregación):
            La dependencia entre estas clases es baja, ya que los clientes pueden contratar diferentes planes de entrenamiento. Si un cliente deja el gimnasio, los planes pueden seguir siendo utilizados por otros clientes.

        1.2 Entrenador - Cliente (Agregación):
            Los entrenadores pueden trabajar con múltiples clientes dentro del gimnasio, por lo tanto la relación no es dependiente. Si un cliente deja de asistir al gimnasio, el entrenador continúa trabajando con otros clientes.

        1.3 PlanEntrenamiento - Rutina (Composición):
            La dependencia entre estas clases es fuerte, ya que las rutinas forman parte de un plan de entrenamiento específico. Si el plan se elimina, las rutinas también desaparecen.

        1.4 Rutina - Ejercicio (Composición):
            Los ejercicios forman parte de una rutina específica, por lo tanto si la rutina se elimina, los ejercicios asociados dejan de existir.


9. Agencia de Viajes
    - Clases:

        1.1 Cliente:
            - Nombre;
            - Documento;

        1.2 Viaje:
            - Destino;
            - Fecha;
            - Costo;

        1.3 ReservaHotel:
            - NombreHotel;
            - Noches;

        1.4 Actividad:
            - Nombre;
            - Fecha;

    - Relaciones:

        1.1 Cliente - Viaje (Agregación):
            La dependencia entre estas clases es baja, ya que un cliente puede reservar varios viajes a lo largo del tiempo. Si un cliente se elimina del sistema, los viajes pueden permanecer registrados en el historial de la agencia.

        1.2 Viaje - ReservaHotel (Composición):
            La dependencia entre estas clases es fuerte, debido a que las reservas de hotel están directamente asociadas a un viaje específico. Si el viaje se cancela o se elimina, las reservas también desaparecen.

        1.3 Viaje - Actividad (Composición):
            Las actividades programadas forman parte del itinerario del viaje. Por lo tanto, si el viaje se elimina, las actividades relacionadas también deben eliminarse.


10. Sistema de Publicación Editorial
    - Clases:

        1.1 Autor:
            - Nombre;
            - Nacionalidad;

        1.2 Libro:
            - Titulo;
            - ISBN;
            - FechaPublicacion;

        1.3 Capitulo:
            - Titulo;
            - NumeroPaginas;

    - Relaciones:

        1.1 Autor - Libro (Agregación):
            La dependencia entre estas clases es baja, ya que un autor puede escribir varios libros a lo largo de su carrera. Si un libro se elimina del sistema, el autor continúa existiendo como escritor dentro de la editorial.

        1.2 Libro - Capitulo (Composición):
            La dependencia entre estas clases es fuerte, ya que los capítulos forman parte de la estructura interna de un libro. Si el libro se elimina del sistema, todos sus capítulos asociados también deben eliminarse.