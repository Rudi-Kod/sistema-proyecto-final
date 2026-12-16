Feature: Cobro de la cuenta del cliente

  Scenario: CP-002-1 Pago completo
    Given la mesa 5 tiene una cuenta de 120 soles
    When el cajero registra un pago de 120 soles
    Then la mesa queda en estado "LIBRE"

  Scenario: CP-002-2 Pago incompleto
    Given la mesa 5 tiene una cuenta de 120 soles
    When el cajero registra un pago de 100 soles
    Then la mesa queda en estado "OCUPADA"
    And el saldo pendiente es 20 soles
