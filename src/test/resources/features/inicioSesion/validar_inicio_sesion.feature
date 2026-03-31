#language: es

Característica: Inicio de sesion y edición de datos en cuenta
  Como cliente registrado
  quiero iniciar sesión con mis credenciales y actualizar mis datos de contacto
  para gestionar mi experiencia en la tienda.

  Antecedentes:
    Dado que el cliente esta en la pagina principal

  @auto @inicio_sesion
  Escenario: Iniciar sesion con credenciales validas
    Dado que el cliente inicio sesion con una cuenta existente
    Entonces el cliente debe visualizar su panel de cuenta

  @auto @edicion_datos
  Esquema del escenario: Modificar datos de la cuenta registrada
    Dado que el cliente inicio sesion con una cuenta existente
    Cuando actualiza el campo "<campos>" de contacto en Mi cuenta
    Entonces el sistema debe confirmar que los datos fueron actualizados
    Ejemplos:
      | campos                                                           |
      | NOMBRES, APELLIDOS, FECHA_NACIMIENTO, CORREO,  GENERO,  TELEFONO |

