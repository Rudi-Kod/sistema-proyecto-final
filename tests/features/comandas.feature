Feature: Registrar comanda móvil

  Scenario: CP-001-1 Comanda con plato disponible
    Given el mozo "M01" atiende la mesa 4
    When confirma el plato "Parrilla"
    Then la comanda queda asociada al mozo "M01"
    And la mesa pasa a "ESPERANDO PEDIDO"

  Scenario: CP-001-2 Plato agotado
    Given el mozo "M01" atiende la mesa 4
    And el plato "Anticucho" está agotado
    When confirma el plato "Anticucho"
    Then se muestra el mensaje "Producto agotado"
    And no se registra la comanda
