Has de contestar en el 06-Espera_wait/Readme.md en format markdown.



1. Per què s'atura l'execució al cap d'un temps?
    Porque cuando ya no quedan plazas, los asistentes que intentan reservar se quedan esperando en wait(). Si al final todos se quedan esperando, ninguno puede cancelar una reserva para liberar una plaza y avisar con notifyAll(). Por eso la consola deja de mostrar mensajes y el programa se queda bloqueado.


2. Què passaria si en lloc de una probabilitat de 50%-50% fora de 70%(ferReserva)-30%(cancel·lar)? I si foren al revés les probabilitats? -> Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos

    Solo cambio el if del run(). random.nextInt(10) saca un número del 0 al 9.

    if (random.nextInt(10) < 7) {
        esdeveniment.ferReserva(this);
    } else {
        esdeveniment.cancelaReserva(this);
    }
    Aquí se intenta cancelar más veces. Muchas cancelaciones fallan porque ese asistente no tiene ninguna reserva. El programa aún se puede bloquear si se llenan las plazas y todos se quedan esperando.

    Ejemplo de salida:
    Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
    Assistent-1 ha fet una reserva. Places disponibles: 4
    Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
    Assistent-1 ha cancel·lat una reserva. Places disponibles: 5

3. Perquè creus que fa falta la llista i no valdria només amb una variable sencera de reserves?
    Porque con un número solo sé cuántas reservas hay. Con la lista también sé quién las ha hecho. Por ejemplo, si el Assistent-0 intenta cancelar y la reserva es del Assistent-1, no se libera ninguna plaza.
