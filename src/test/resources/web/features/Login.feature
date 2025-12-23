@login @Regression
Feature: login en la app Swag Labs

  Background:
    Given el usuario esta en la pantalla de login de Swag Labs

  @loginExitoso @Smoke
  Scenario Outline: login exitoso
    When el usuario ingresa username con <username> y password correcta
    And hace click en el boton Login
    Then verifico que el usuario es redirigido al home
    Examples:
      | username                |
      | standard_user           |
      | problem_user            |
      | performance_glitch_user |
      | error_user              |
      | visual_user             |

  @loginFallido
  Scenario Outline: login fallido por <motivo>
    When el usuario ingresa username con <username> y password con <password>
    And hace click en el boton Login
    Then verifico el mensaje de error "<mensaje>"

    Examples:
      | motivo                         | username      | password | mensaje                                                                   |
      | password incorrecto            | standard_user | 1111111  | Epic sadface: Username and password do not match any user in this service |
      | password y usuario incorrectos | usuarioInc    | 1111111  | Epic sadface: Username and password do not match any user in this service |

  @loginFallido2
  Scenario Outline: login fallido por <motivo>
    When el usuario ingresa username con <username> y password correcta
    And hace click en el boton Login
    Then verifico el mensaje de error "<mensaje>"
    Examples:
      | motivo             | username        | mensaje                                             |
      | usuario incorrecto | locked_out_user | Epic sadface: Sorry, this user has been locked out. |
      | usuario vacio      |                 | Epic sadface: Username is required                  |


