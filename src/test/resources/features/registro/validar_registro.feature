#language: es

Característica: : Registro y administracion basica de cuenta de cliente
  Como area de Mercadeo y Ventas
  quiero validar el registro y el acceso de clientes
  para garantizar una experiencia confiable en el sitio web.

  Antecedentes:
    Dado que el visitante ingresa al portal Bon-Bonite

  @auto @registro_exitoso
  Escenario: Crear una cuenta con datos validos
    Dado que el cliente abre el formulario de registro
    Cuando completa el registro con datos validos y confirma la creacion de cuenta
    Entonces el sistema debe mostrar confirmacion de cuenta creada

  @auto @campos_obligatorios
  Esquema del escenario: Intentar registrar una cuenta sin datos obligatorios
    Dado que el cliente abre el formulario de registro
    Cuando intenta registrarse sin completar los campos obligatorios "<campos>"
    Entonces el sistema no avanza en el registo
    Ejemplos:
      | campos        |
      | CEDULA,CORREO |

  @auto @correo_duplicado
  Escenario: Intentar registrar una cuenta con correo ya existente
    Cuando intenta registrarse con un correo ya existente
    Entonces el sistema debe informar que el correo ya esta registrado
