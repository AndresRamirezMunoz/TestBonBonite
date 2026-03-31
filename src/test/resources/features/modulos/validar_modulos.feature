#language: es

Característica: Navegación funcional
  Como cliente frecuente de la tienda
  quiero recorrer los módulos principales y visualizar los items disponibles en cada sección
  para gestionar mi experiencia en la tienda.

  @auto @modulos_principales
  Esquema del escenario: Validar acceso visual de modulos en el menu principal
    Dado que el cliente esta en la pagina principal
    Cuando desde el menu principal navega al modulo "<modulo>"
    Entonces debe visualizar productos del modulo "<modulo>"

    Ejemplos:
      | modulo     |
      | Zapatos    |
      | Bolsos     |
      | Cinturones |
      | Accesorios |
      | Outlet     |
      | Mi cuenta  |
      | Carrito    |