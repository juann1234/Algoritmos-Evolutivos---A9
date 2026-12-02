# Planificación plurianual de un plantel de fútbol con Algoritmos Evolutivos

Proyecto final del curso **Algoritmos Evolutivos** (Facultad de Ingeniería,
UdelaR, 2026).
Integrantes: Juan Ignacio Apolo y Alen Cukier.

- Informe final: [`informe/Informe_Final_AE_Plantel.pdf`](informe/Informe_Final_AE_Plantel.pdf)
- Propuesta inicial: [`docs/Informe_Inicial_v2.pdf`](docs/Informe_Inicial_v2.pdf)

## El problema

Dado el plantel actual de un club, un mercado de candidatos, un presupuesto de
traspasos y un tope salarial, se busca un plan para **3 temporadas (6 ventanas
de pases)**. Para cada jugador el plan elige una acción en el horizonte:

- **propios:** mantener, renovar, vender, ceder a préstamo o liberar;
- **mercado:** ignorar, comprar o incorporar a préstamo.

Cada gen es la tupla `(acción, ventana, duración, multiplicador salarial,
cláusula, prioridad de minutos µ)`, con codificación mixta entera y real.

El fitness no tiene fórmula cerrada: se obtiene simulando las tres temporadas
N veces, con evolución del nivel de cada jugador según su edad y sus minutos,
lesiones, negociaciones que pueden fracasar y clubes rivales que ofertan,
ejecutan cláusulas y fichan del mismo mercado. Esa es la justificación central
del AE, junto con la epistasis entre genes y el tamaño del espacio de búsqueda.

El simulador se calibró con datos reales (FIFA y Transfermarkt) y se evaluó
sobre el plantel del FC Barcelona 2020-2023, comparando el plan del AE con el
que el club efectivamente ejecutó.

Cómo compilar, validar y reproducir cada experimento: [`docs/REPRODUCIR.md`](docs/REPRODUCIR.md).
