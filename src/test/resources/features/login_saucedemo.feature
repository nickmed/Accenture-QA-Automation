# language: es
Característica: Inicio de sesión en SauceDemo
  Como usuario de la tienda SauceDemo
  Quiero iniciar sesión con mis credenciales
  Para poder ver el catálogo de productos

  Escenario: Inicio de sesión exitoso
    Dado que el usuario abre la pagina de SauceDemo
    Cuando el ingresa sus credenciales "standard_user" y "secret_sauce"
    Entonces el deberia ver el titulo "Swag Labs" en la pagina principal

  Escenario: Intento de inicio de sesion con usuario bloqueado
    Dado que el usuario abre la pagina de SauceDemo
    Cuando el ingresa sus credenciales "locked_out_user" y "secret_sauce"
    Entonces deberia ver un mensaje de error indicando que el usuario esta bloqueado

  Escenario: Agregar un producto al carrito de compras
    Dado que el usuario abre la pagina de SauceDemo
    Y el ingresa sus credenciales "standard_user" y "secret_sauce"
    Cuando el agrega un producto al carrito
    Entonces deberia ver que el carrito tiene "1" producto


