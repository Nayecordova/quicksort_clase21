# Propuestas Narrativas — Video QuickSort (`clase22u3_quicksort_base`)

**Formato común:** 1920 × 1080, 30 FPS, 45–55 s, sin voz en off, música instrumental tecnológica y efectos de sonido sincronizados.  
**Fuente única de datos:** `src/` (`ParticionadorLomuto.java`, `QuickSortPivotes.java`, `MetricasQuickSort.java`, `Main.java`) y su salida real verificada con `java -cp out Main`:

- Partición Lomuto de `[18, 7, 25, 4, 15, 10]` → `pivoteIdx = 2`, resultado `[7, 4, 10, 18, 15, 25]` (`comp=5`, `intercambios=3`).
- `aleatorio = {38, 27, 43, 3, 9, 82, 10}` → ordenado `[3, 9, 10, 27, 38, 43, 82]`:
  - `ordenarPivoteFinal`: `comp=11`, `intercambios=5`
  - `ordenarPivoteCentral`: `comp=17`, `intercambios=9`
- `ordenado = {1, 2, 3, 4, 5, 6, 7, 8}` → ordenado `[1, 2, 3, 4, 5, 6, 7, 8]`:
  - `ordenarPivoteFinal`: `comp=28`, `intercambios=0`
  - `ordenarPivoteCentral`: `comp=13`, `intercambios=8`

---

## Opción A — *La Mesa de Pruebas Lomuto* (**Recomendada**)

- **Dispositivo y forma:** *El objeto es la explicación* + *un solo encuadre que se recompone* (con bifurcación controlada a pantalla dividida).
- **Qué ve y siente el espectador:** Un banco de ingeniería limpio y táctil donde los arreglos de `Main.java` son piezas físicas sobre un riel. La explicación se siente clara, precisa y universitaria: el espectador ve nacer la partición Lomuto en vivo y entiende visualmente por qué cambiar el pivote altera el costo de ordenar.
- **Primeros 2 segundos:** Las 6 fichas `[18, 7, 25, 4, 15, 10]` encajan con peso en el riel de la mesa; la última ficha (`10`) se marca en azul cobalto como pivote junto a la pregunta: *«¿Cuántas comparaciones cuesta ordenar?»*.
- **Beats (~50 s):** Gancho con `[18, 7, 25, 4, 15, 10]` → Partición Lomuto paso a paso (`i`, `j`, `pivote=10` → `pivoteIdx=2`, `[7, 4, 10, 18, 15, 25]`) → El riel se divide en dos ramas: `ordenarPivoteFinal` vs `ordenarPivoteCentral` (`medio = izq + (der - izq) / 2` e intercambio con `der`) → Comparación con `aleatorio` (`11/5` vs `17/9`) → Giro con `ordenado` (`28/0` vs `13/8`) → Cierre en una línea: *«El pivote decide si QuickSort divide… o recorre todo.»*
- **Look:** Estudio editorial claro; fondo piedra cálida (`#F2F0EC`) con retícula técnica sutil (12 %), fichas grafito (`#181A1F`), tinta `#111317`, **un solo acento** azul cobalto (`#1F5EFF`) para el pivote/resultado y naranja óxido (`#D94826`) reservado para el pico `comp=28`. Sin fondo negro con neón ni efectos de cristal.
- **Sonido:** Pulso electrónico minimalista (116–120 BPM) contenido al inicio que se abre al comparar ambos pivotes; clics secos al avanzar `j`, *pop* en cada intercambio (`a != b`) y un *whoosh* grave cuando `28` supera a `13`.

---

## Opción B — *Duelo de Pistas: Final vs. Central*

- **Dispositivo y forma:** *Antes y después / carrera en vivo* + *cortes al ritmo en pantalla dividida*.
- **Qué ve y siente el espectador:** Un tablero de cronometraje técnico de alto ritmo donde ambas estrategias compiten lado a lado en dos carriles paralelos. Se siente dinámico y competitivo, y deja claro el matiz de los datos reales: el pivote central no gana en todos los arreglos, sino que evita el disparo de comparaciones en el arreglo ya ordenado.
- **Primeros 2 segundos:** Pantalla dividida con `{1, 2, 3, 4, 5, 6, 7, 8}` en ambos carriles y el titular cortando sobre el pulso: *«¿Un arreglo ya ordenado puede frenar a QuickSort?»*.
- **Beats (~48 s):** Gancho de la paradoja (`ordenado`) → Regreso rápido al motor: `ParticionadorLomuto` sobre `[18, 7, 25, 4, 15, 10]` → Diferencia exacta de `pivoteCentral` (`medio → der`) → Duelo 1 con `aleatorio` (`Final 11/5` vs `Central 17/9`) → Duelo 2 con `ordenado` (`Final 28/0` vs `Central 13/8`) → Marcador final y aprendizaje: *«Ningún pivote gana siempre; el central evita el peor caso en datos ordenados.»*
- **Look:** Tablero técnico mate de alto contraste; fondo pizarra carbón (`#14171A`, relleno sólido sin degradados con banding), líneas de pista blanco hueso (`#E8ECEF`), carril Final en ámbar (`#F5A623`) y carril Central en menta técnico (`#26C281`), cifras tabulares grandes para `comp` e `intercambios`.
- **Sonido:** Electrónica rítmica tipo *synth pulse* (124 BPM) con cortes en cada compás; *tick* sincronizado por comparación acelerada, *whoosh* breve en cambios de pista e impacto único al detenerse el marcador en `28 vs 13`.

---

## Opción C — *Por Dentro del Código* (Opción audaz)

- **Dispositivo y forma:** *La tipografía y el código llevan el argumento* + *un solo viaje de cámara / zoom continuo*.
- **Qué ve y siente el espectador:** Una pieza editorial arquitectónica que entra literalmente en el código Java real de `src/`. El espectador siente que está viendo el algoritmo ejecutarse por dentro: los datos salen de las variables `arr[der]`, `i` y `j` y recorren el flujo de `ParticionadorLomuto` → `QuickSortPivotes` → `Main`.
- **Primeros 2 segundos:** Zoom directo sobre `int pivote = arr[der];` de `ParticionadorLomuto.java`; el número `10` se desprende de `arr[der]` y separa físicamente al arreglo `[18, 7, 25, 4, 15]`.
- **Beats (~52 s):** Entrada por la firma de `particionar` → Recorrido del ciclo `for (j)` y la condición `arr[j] <= pivote` sobre `[18, 7, 25, 4, 15, 10]` hasta `return i + 1` (= `2`) → Paneo hacia `QuickSortPivotes.java` contrastando `ordenarPivoteFinal` con las 2 líneas extra de `ordenarPivoteCentral` → Salida hacia `Main.java` donde los resultados `11/5 vs 17/9` y `28/0 vs 13/8` se levantan como columnas métricas → Cierre: *«Dos líneas de código. Dos destinos para el mismo arreglo.»*
- **Look:** Azul tinta mate (`#0E1B2A`) con textura sutil de papel (2 %), tipografía editorial y código crema (`#F4F1EA`), acento bermellón (`#E5484D`) únicamente en la línea activa de ejecución y en la barra crítica `comp=28`.
- **Sonido:** *Ambient tech* minimalista con arpegios limpios (108–112 BPM) que gana energía al llegar a `Main.java`; *soft key ticks* al resaltar líneas de código, *pop* en cada intercambio y un *riser* breve hacia el cierre `28 vs 13`.
