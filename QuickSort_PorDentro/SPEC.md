# SPEC — QuickSort: Duelo de Pistas

```text
GOAL:    Mostrar en una carrera visual por qué el pivote central evita el pico de 28
         comparaciones en datos ordenados, sin afirmar que gana siempre.
OUTPUT:  HyperFrames, 1920 x 1080, 30 fps, 45 s.
LOOK:    Tablero técnico mate.
         Ground: #171A1F sólido. Final: #F5A623. Central: #26C281.
         Ink: #F4F1EA. Display: Outfit 700/800. Cifras: JetBrains Mono 700.
OBJECTS: Dos pistas horizontales, fichas numeradas, barras métricas y marcadores 11/17/28/13.
MOTION:  Entradas expo.out, intercambios power3.inOut, cierres hold 1.2 s.
BANNED:  Fondo con degradado, neón, glow, partículas, tres tarjetas en fila,
         voz en off, logos dockeados, fades uniformes, tarjetas glassmorphism.
QA:      1 s arreglo de salida; 8 s motor Lomuto; 20 s final 11 vs central 17;
         28 s pico 28; 31 s central 13; 42 s conclusión.
```

| Pista | Entrada | Resultado | Comparaciones | Intercambios |
|---|---|---:|---:|---:|
| Final | aleatorio `{38,27,43,3,9,82,10}` | ordenado | 11 | 5 |
| Central | aleatorio `{38,27,43,3,9,82,10}` | ordenado | 17 | 9 |
| Final | ordenado `[1,2,3,4,5,6,7,8]` | ordenado | 28 | 0 |
| Central | ordenado `[1,2,3,4,5,6,7,8]` | ordenado | 13 | 8 |
