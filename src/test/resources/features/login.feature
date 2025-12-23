@login
@smoke
Feature: ingresar al app carrito
  Como usuario de la aplicacion
  Quiero poder iniciar sesion con mis credenciales

  @smoke @happy-path
  Scenario: Login existoso con usuario admin
    Given que este en login
    When ingresa el email "admin@test.com"
    And ingresa el password "123456"
    And hacer clic en el boton IniciarSession
    Then debe estar en pantallaprincipal


  @happy-path
  Scenario: Login existoso con usuario regular
    Given que este en login
    When ingresa el email "user1@test.com"
    And ingresa el password "password1"
    And hacer clic en el boton IniciarSession
    Then debe estar en pantallaprincipal

  @negative
  Scenario: Login fallido con password incorrecto
    Given que este en login
    When ingresa el email "admin@test.com"
    And ingresa el password "wrongpass"
    And hacer clic en el boton IniciarSession
    Then mensaje errror


  @negative
  Scenario: Login fallido con usuario no registrado
    Given que este en login
    When ingresa el email "noexiste@test.com"
    And ingresa el password "123456"
    And hacer clic en el boton IniciarSession
    Then mensaje errror
