Feature: Límite para modificar pedidos

  Scenario: CP-003-1 Cambio permitido
    Given un plato enviado hace 3 minutos y sin preparar
    When el mozo intenta modificarlo
    Then el cambio es aceptado

  Scenario: CP-003-2 Límite superado
    Given un plato enviado hace 5 minutos y sin preparar
    When el mozo intenta modificarlo
    Then el cambio es bloqueado

  Scenario: CP-003-3 Plato en preparación
    Given un plato enviado hace 1 minutos y en preparación
    When el mozo intenta modificarlo
    Then el cambio es bloqueado
