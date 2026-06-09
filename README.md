# Historias Clínicas - Grupo 61
### Parcial Práctico — Arquitectura de Software

Servicio web GraphQL para gestión de historias clínicas hospitalarias.
**Stack:** Spring Boot 3 · GraphQL Java · MySQL 8 · Docker

---

## Levantar el proyecto

```bash
docker-compose up --build
```

Una vez levantado, abrir GraphiQL en:
```
http://localhost:8080/graphiql
```

---

## Ejemplos de uso

### Mutation — Registrar historia clínica

```graphql
mutation {
  registrarHistoriaClinica(input: {
    paciente: {
      nombre: "Carlos"
      apellido: "Gómez"
      cedula: "1020304050"
      edad: 35
      genero: "Masculino"
    }
    doctor: {
      nombre: "Dra. Lucía Martínez"
      cedulaProfesional: "MED-9876"
      especialidad: "Medicina General"
    }
    motivoConsulta: "Dolor de cabeza persistente"
    diagnostico: "Migraña tensional"
    tratamiento: "Ibuprofeno 400mg cada 8 horas por 5 días"
    fecha: "2024-05-20"
  }) {
    id
    paciente {
      nombre
      apellido
      cedula
    }
    doctor {
      nombre
      especialidad
    }
    motivoConsulta
    diagnostico
    tratamiento
    fecha
  }
}
```

### Query — Buscar por cédula

```graphql
query {
  historiaClinicaPorCedula(cedula: "1020304050") {
    id
    paciente {
      nombre
      apellido
      edad
      genero
    }
    doctor {
      nombre
      cedulaProfesional
      especialidad
    }
    motivoConsulta
    diagnostico
    tratamiento
    fecha
  }
}
```

### Query — Listar todas las historias

```graphql
query {
  todasLasHistorias {
    id
    paciente {
      nombre
      cedula
    }
    doctor {
      nombre
      especialidad
    }
    fecha
  }
}
```

---

## Estructura del proyecto

```
src/
├── config/          # Configuración GraphQL
├── dto/             # Inputs del esquema GraphQL
├── entity/          # Entidades JPA (Paciente, Doctor, HistoriaClinica)
├── repository/      # Repositorios Spring Data
├── resolver/        # Controllers GraphQL (@QueryMapping, @MutationMapping)
└── service/         # Lógica de negocio
```

---

## Modelo de base de datos

| Tabla               | Relaciones                          |
|---------------------|-------------------------------------|
| `pacientes`         | —                                   |
| `doctores`          | —                                   |
| `historias_clinicas`| FK → pacientes.id, FK → doctores.id |
