@Regression @Checkout
Feature: checkout en la app Swag Labs

  Background:
    Given el usuario esta en la pantalla de login de Swag Labs
    And el usuario ingresa username y password
    And hace click en el boton Login

  @CheckoutExitoso @Smoke
  Scenario: Compra exitosa
    And el usuario agrega 'Sauce Labs Backpack' al carrito
    And el usuario agrega 'Sauce Labs Onesie' al carrito
    And el usuario entra en su carrito
    When hace click en Checkout
    And completa firstname con 'pepe'
    And completa lastname con 'lolo'
    And completa codigo postal con '2222'
    And hace click en Continue
    And verifica que en Overview estan cargados los productos 'Sauce Labs Backpack' y 'Sauce Labs Onesie' agregados
    And hace click en Finish
    Then verifico el mensaje de 'Thank you for your order!'
    And verifico el mensaje de 'Your order has been dispatched, and will arrive just as fast as the pony can get there!'



