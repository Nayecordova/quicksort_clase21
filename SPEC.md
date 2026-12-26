# SPEC — La Mesa de Pruebas Lomuto (`clase22u3_quicksort_base`)

```text
GOAL:    El espectador entiende cómo funciona el particionamiento Lomuto, qué diferencia
         en código separa a ordenarPivoteFinal de ordenarPivoteCentral, y por qué en
         los casos reales de Main.java el pivote central evita el pico de 28
         comparaciones en el arreglo ordenado sin ser una garantía universal.
OUTPUT:  HyperFrames, 1920 x 1080, 30 fps (sin renderizar hasta confirmar FFmpeg/FFprobe y audio)
TIME:    50 s x 30 fps = 1500 frames; pulso objetivo 120 BPM (15 frames por beat, 60 por compás)
LOOK:    Estudio editorial claro de ingeniería.
         - Ground: piedra cálida sólida #F2F0EC con retícula técnica #181A1F al 6% (celdas 80 px),
           sin degradados oscuros ni banding.
         - Surface: riel/panel blanco puro #FFFFFF con borde sólido 2 px #D6D2CA y radio 14 px.
         - Tile: ficha grafito mate #181A1F con texto #F8F7F4 y base física sólida (0 8px 0 #D6D2CA).
         - Ink: #111317 principal; #575B63 secundario.
         - Accent: azul cobalto #1F5EFF (pivote, pivoteIdx, mejor métrica en cada caso).
         - Alert: naranja óxido #D94826 (reservado únicamente al pico comp=28 en arreglo ordenado).
         - Display: Outfit (700/800), 64–92 px, tracking -0.03em.
         - Body: Inter (400/700), 28–38 px.
         - Code/Numbers: JetBrains Mono (500/700), tabular-nums, 28–44 px.
OBJECTS: - Riel de pruebas (banda física graduada con índices 0..n-1).
         - Fichas grafito numeradas que se desplazan, se marcan y se intercambian sobre el riel.
         - Cursores físicos `i` (borde de ≤ pivote) y `j` (explorador) con flecha geométrica.
         - Fragmentos reales de src/ParticionadorLomuto.java y src/QuickSortPivotes.java.
         - Barras métricas a escala común 0..28 para comparar comp e intercambios entre escenas.
MOTION:  - Entradas (enter): expo.out / power4.out (0.35–0.55 s).
         - Desplazamientos / swaps (move): power3.inOut (0.42–0.55 s) con elevación en arco (-68 px y +42 px).
         - Salidas (exit): power3.in (0.20–0.28 s), más cortas que la entrada.
         - Títulos: aterrizan y quedan inmóviles hasta su salida (sin respiración ni flotación).
         - Stagger de fichas: 60–80 ms.
BANNED:  - Fondo negro o azul marino vacío con elementos flotando.
         - Glow, bloom, neón, lens flares, partículas decorativas.
         - Degradados morados/azules, mesh gradients, tarjetas glassmorphism.
         - Etiquetas "01 / 02", chips tipo cápsula innecesarios, bordes HUD en esquinas.
         - Tres tarjetas en fila, logo fijo en una esquina, voz en off.
         - Títulos que siguen moviéndose después de aterrizar o fades uniformes en todo.
QA:      Frames clave: 0.8 s (hook), 4.0 s (hook final), 8.5 s (j=1 swap), 13.5 s (j=3 swap),
         18.5 s (pivoteIdx=2), 24.5 s (pivote central swap), 32.5 s (aleatorio 11 vs 17),
         41.5 s (ordenado 28 vs 13), 48.0 s (cierre + salvedad universal).
```

## Fuente única de datos (verificada con `java -cp out Main`)

| Prueba de `Main.java` | Entrada | Resultado | `comp` | `intercambios` |
| --- | --- | --- | ---: | ---: |
| `particionar(muestra, 0, 5)` | `[18, 7, 25, 4, 15, 10]` | `pivoteIdx=2` → `[7, 4, 10, 18, 15, 25]` | 5 | 3 |
| `ordenarPivoteFinal(aleatorio)` | `[38, 27, 43, 3, 9, 82, 10]` | `[3, 9, 10, 27, 38, 43, 82]` | 11 | 5 |
| `ordenarPivoteCentral(aleatorio)` | `[38, 27, 43, 3, 9, 82, 10]` | `[3, 9, 10, 27, 38, 43, 82]` | 17 | 9 |
| `ordenarPivoteFinal(ordenado)` | `[1, 2, 3, 4, 5, 6, 7, 8]` | `[1, 2, 3, 4, 5, 6, 7, 8]` | 28 | 0 |
| `ordenarPivoteCentral(ordenado)` | `[1, 2, 3, 4, 5, 6, 7, 8]` | `[1, 2, 3, 4, 5, 6, 7, 8]` | 13 | 8 |

### Traza exacta de `ParticionadorLomuto` en `[18, 7, 25, 4, 15, 10]`
- Inicial: `pivote = arr[5] = 10`, `i = -1`, `comp = 0`, `intercambios = 0`
- `j = 0` (`18 <= 10` → No): `comp = 1`, `i = -1`
- `j = 1` (`7 <= 10` → Sí): `comp = 2`, `i = 0`, `intercambiar(0, 1)` → `[7, 18, 25, 4, 15, 10]`, `intercambios = 1`
- `j = 2` (`25 <= 10` → No): `comp = 3`, `i = 0`
- `j = 3` (`4 <= 10` → Sí): `comp = 4`, `i = 1`, `intercambiar(1, 3)` → `[7, 4, 25, 18, 15, 10]`, `intercambios = 2`
- `j = 4` (`15 <= 10` → No): `comp = 5`, `i = 1`
- Final: `intercambiar(i + 1 = 2, der = 5)` → `[7, 4, 10, 18, 15, 25]`, `intercambios = 3`, retorna `pivoteIdx = 2`

## Guion de escenas y frames (`Video/compositions/`)

| Escena | Tiempo (s) | Frames | Acción hero y texto legible | Cues de audio (planificados tras aprobación) |
| --- | ---: | ---: | --- | --- |
| `hook` | `0.0 – 5.5` | `0 – 165` | Fichas `[18, 7, 25, 4, 15, 10]` caen al riel; `10` se resalta en cobalto (`pivote = arr[5]`). Título: *«¿Cuántas comparaciones cuesta ordenar?»* | Inicio cama musical suave; 6 clics discretos de aterrizaje; acento en `10`. |
| `lomuto` | `5.5 – 20.5` | `165 – 615` | Recorrido real `j = 0..4` con punteros `i` y `j`, evaluación `arr[j] <= 10`, swaps `(0,1)`, `(1,3)` y cierre `(2,5)` hasta `pivoteIdx = 2` (`comp=5, intercambios=3`). | *Whoosh* transición (5.5 s); *click* por cada evaluación `j` (7.1, 8.9, 11.4, 13.0, 15.6 s); *pop* por cada intercambio real (9.6, 13.7, 17.0 s). |
| `pivotes` | `20.5 – 28.0` | `615 – 840` | Riel bifurcado: `ordenarPivoteFinal` (usa `arr[der]`) vs `ordenarPivoteCentral` (`medio = izq + (der - izq) / 2` e `intercambiar(arr, medio, der)` en `[18, 7, 25, 4, 15, 10]` → `medio=2`, `25 ↔ 10`). | *Whoosh* apertura (20.5 s); *key tick* en las 2 líneas clave (22.6, 23.8 s); *pop* en swap central→final (24.9 s). |
| `aleatorio` | `28.0 – 36.0` | `840 – 1080` | `{38, 27, 43, 3, 9, 82, 10}` → `[3, 9, 10, 27, 38, 43, 82]`. Barras escala `0..28`: Final **`comp=11, intercambios=5`** vs Central `comp=17, intercambios=9`. | *Whoosh* (28.0 s); *tick* conteo de barras (30.2–32.2 s); *pop* marcador ganador `11` (32.5 s). |
| `ordenado` | `36.0 – 45.0` | `1080 – 1350` | `{1, 2, 3, 4, 5, 6, 7, 8}`. Muestra partición inicial desbalanceada (`7 | 0` con `pivote=8`) frente a equilibrada (`3 | 4` con `medio=3, pivote=4`). Barras escala `0..28`: Final **`comp=28, intercambios=0`** (óxido) vs Central **`comp=13, intercambios=8`** (cobalto). | *Whoosh* + *riser* breve (36.0–39.5 s); impacto seco único cuando `comp=28` toca tope (40.2 s); *pop* en `13` (40.8 s). |
| `cierre` | `45.0 – 50.0` | `1350 – 1500` | Tabla resumen exacta de `Main.java`, idea final *«El pivote define cómo se divide el trabajo.»* y salvedad explícita: *«Ventaja del pivote central observada en nuestros casos de prueba, no una garantía universal.»* | Cierre musical con *fade-out* en los últimos 1.8 s (48.2–50.0 s). |

## Estado de audio y render

- **Audio:** integrado en `Video/index.html`:
  - Música: `assets/audio/tech-live.mp3` (*Tech Live* — Kevin MacLeod, **CC BY 4.0** verificada, `data-volume="0.22"`, `fade-in=0.6`, `fade-out=2.0`, pista `2`).
  - Efectos UI: `assets/audio/kenney-interface-sounds/Audio/*.ogg` (*Interface Sounds 1.0* — Kenney, **CC0 1.0** verificada, pista `3`, 25 clips sin solapamiento).
  - Nota: *Synthesized Whooshes* de Qvantor (Freesound, CC0) **no se descargó** porque Freesound requiere iniciar sesión para descargar el original. Transiciones temporales: `open_001.ogg`–`open_004.ogg` y `confirmation_002.ogg` (CC0).
  - Atribuciones completas en `Video/assets/audio/ATRIBUCIONES.md` y `README.md`.
- **Render:** pendiente hasta que FFmpeg y FFprobe estén instalados (`winget install --id Gyan.FFmpeg -e`) y el usuario apruebe la vista previa interactiva.
