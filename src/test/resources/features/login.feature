@login
Feature: Inicio de sesión en CiberEnvíos
  Como cliente de CiberEnvíos
  Quiero ingresar a la app con mi usuario y contraseña
  Para consultar y gestionar mis envíos

  @smoke
  Scenario: Ingreso exitoso
    Given que Ana abre CiberEnvíos
    When inicia sesión con el usuario "ana" y la contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  @validaciones
  Scenario Outline: Validaciones del inicio de sesión
    Given que Ana abre CiberEnvíos
    When inicia sesión con el usuario "<usuario>" y la contraseña "<clave>"
    Then debería ver el mensaje de error "<mensaje>"
    And debería seguir en la pantalla de inicio de sesión

    Examples:
      | usuario | clave       | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | Clave999    | Credenciales inválidas       |