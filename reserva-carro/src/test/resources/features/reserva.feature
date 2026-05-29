#language: pt

Funcionalidade: Reserva de carros de acordo com a área de cobertura
    Como passageiro de um aplicativo de transporte,
    Quero reservar um carro informando meu local,
    Para que eu possa me deslocar com comodidade e segurança.
  
    Cenário: Realizar reserva com sucesso
        Dado que o sistema de reserva foi inicializado
        Quando o usuário solicitar uma reserva para a cidade de "Contagem" e o endereço "Rua dos testadores, 1"
        Então a reserva deve ser realizada com sucesso
        E a mensagem retornada deve ser "Motorista a caminho"
    
    Cenário: Realizar reserva para área fora da cobertura
        Dado que o sistema de reserva foi inicializado
        Quando o usuário solicitar uma reserva para a cidade de "Campinas" e o endereço "Rua dos testadores, 99"
        Então a reserva não deve ser realizada
        E a mensagem retornada deve ser "Área fora da cobertura"
    