# silva-post1-u6

## Descripcion del antipatron identificado

La version inicial implementa el antipatron **God Object** en `GestorBiblioteca`, concentrando responsabilidades de catalogo, socios, prestamos y reportes en una sola clase. Este diseno aumenta acoplamiento y reduce mantenibilidad.

## Responsabilidades encontradas (razones de cambio)

`GestorBiblioteca` tenia 4 razones distintas para cambiar:

1. **Gestion del catalogo de libros**: agregar, buscar y listar disponibles.
2. **Gestion de socios**: registrar, validar y buscar socios.
3. **Gestion de prestamos**: prestar y devolver libros.
4. **Generacion de reportes**: resumen general del sistema.

## Arquitectura y patron aplicado

Se aplico **SRP (Single Responsibility Principle)** y se separo el dominio en servicios especializados.

### Clases de dominio

- `Libro`
- `Socio`

### Interfaces de servicios

- `CatalogoLibrosService`
- `RegistroSociosService`
- `PrestamosService`
- `ReportesService`

### Implementaciones

- `CatalogoLibros` implementa `CatalogoLibrosService`
- `RegistroSocios` implementa `RegistroSociosService`
- `ServicioPrestamos` implementa `PrestamosService`
- `GeneradorReportes` implementa `ReportesService`

### Inyeccion de dependencias por constructor

- `ServicioPrestamos(CatalogoLibrosService, RegistroSociosService)`
- `GeneradorReportes(CatalogoLibrosService, RegistroSociosService, PrestamosService)`

## Como ejecutar el proyecto

Desde la raiz del repositorio:

```bash
cd refactoring-lab
mvn compile
mvn -q exec:java
```

## Capturas de ejecucion (antes y despues)

- Antes (God Object):
  
	![Antes - God Object](capturas/01-antes-god-object.png)

- Despues (Refactor SRP):
  
	![Despues - Refactor](capturas/02-despues-refactor.png)

- Historial de commits:
  
	![Commits](capturas/03-commits.png)

- Build exitoso:
  
	![Build Success](capturas/04-build-success.png)

### Antes (God Object)

```text
Libro agregado: Clean Code
Libro agregado: Design Patterns
Socio registrado: Ana Torres
Prestamo realizado: libro L01 a socio S01
=== REPORTE BIBLIOTECA ===
Libros registrados: 2
Libros disponibles: 1
Socios registrados: 1
Prestamos activos: 1
==========================
Libro devuelto: Clean Code
=== REPORTE BIBLIOTECA ===
Libros registrados: 2
Libros disponibles: 2
Socios registrados: 1
Prestamos activos: 0
==========================
```

### Despues (SRP + clases especializadas)

```text
Libro agregado: Clean Code
Libro agregado: Design Patterns
Socio registrado: Ana Torres
Prestamo realizado: Clean Code -> socio S01
=== REPORTE BIBLIOTECA ===
Libros registrados : 2
Libros disponibles : 1
Socios registrados : 1
Prestamos activos  : 1
==========================
Libro devuelto: Clean Code
=== REPORTE BIBLIOTECA ===
Libros registrados : 2
Libros disponibles : 2
Socios registrados : 1
Prestamos activos  : 0
==========================
```

## Commits requeridos

El historial de este laboratorio contiene commits descriptivos del proceso:

1. `feat: implementar GestorBiblioteca como God Object (version inicial)`
2. `feat: agregar clases de dominio Libro y Socio`
3. `refactor: dividir GestorBiblioteca en CatalogoLibros, RegistroSocios, ServicioPrestamos y GeneradorReportes`
4. `docs: agregar README del laboratorio`
