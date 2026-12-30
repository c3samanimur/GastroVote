# GastroVote

## 1. Descripción del proyecto

**GastroVote** es una aplicación móvil Android desarrollada en Kotlin con Jetpack Compose, cuyo objetivo es permitir a los usuarios valorar las tapas de diferentes establecimientos que participan en una ruta gastronómica.

La aplicación permite consultar información sobre ocho bares, seleccionar tapas, publicar reseñas y llevar un seguimiento del progreso de la ruta.

## 2. Tecnologías utilizadas

- **Lenguaje:** Kotlin.
- **Interfaz:** Jetpack Compose y Material Design 3.
- **Entorno de desarrollo:** Android Studio.
- **SDK mínimo:** API 24 .
- **Control de versiones:** Git y GitHub.

## 3. Funcionalidades de GastroVote

### Catálogo de bares

La aplicación dispone de ocho bares que pueden recorrerse mediante dos botones de navegación.

Cada establecimiento tiene una ficha con información sobre su tapa, descripción, precio y puntuación media.

### Sistema de favoritos

El usuario puede marcar o desmarcar cada bar como favorito pulsando sobre el icono del corazón.

### Publicación de reseñas

El formulario permite:

- Seleccionar entre tapa, media ración y ración.
- Valorar la tapa de 0 a 5 estrellas.
- Puntuar la relación calidad-precio de 0 a 10.
- Seleccionar las etiquetas vegetariana, sin gluten y picante.
- Indicar si le ha gustado la tapa.
- Aplicar un descuento de estudiante del 10 %.
- Escribir un comentario opcional de hasta 200 caracteres.

### Cálculo del precio

El precio se calcula según el tamaño seleccionado:

| Tamaño | Multiplicador |
|---|---|
| Tapa | ×1 |
| Media ración | ×2 |
| Ración | ×3 |

Si el usuario selecciona el descuento de estudiante, se aplica un 10 % al precio calculado.

### Resumen de la última reseña

Al publicar una reseña válida, se guarda la información en un objeto `ReseñaPublicada`.

El resumen muestra los datos guardados y no cambia cuando el usuario modifica posteriormente el formulario.

### Progreso de la ruta

Una barra de progreso representa cuántos de los ocho bares han sido reseñados.

Publicar varias reseñas de un mismo establecimiento no aumenta el progreso.

### Idiomas y temas

La aplicación está disponible en español (idioma por defecto) e inglés, según el idioma del dispositivo. Los nombres de bares y tapas no se traducen. Dispone de tema claro y oscuro con colores propios, que se aplican según la configuración del sistema.

## 4. Funcionamiento de la aplicación

1. El usuario abre GastroVote y selecciona un bar.
2. Consulta la ficha de la tapa disponible.
3. Completa el formulario de valoración.
4. Pulsa «Publicar reseña».
5. La aplicación valida la puntuación, calcula el precio y muestra el resumen.
6. La barra de progreso se actualiza cuando se reseña un establecimiento nuevo.

El botón «Limpiar» permite restablecer el formulario mediante un diálogo de confirmación.

## 5. Entrega 1 — UT2

### 5.1. Objetivo

En esta primera entrega se desarrolla la interfaz principal de GastroVote, incorporando los componentes de Jetpack Compose trabajados en la UT2.

### 5.2. Componentes utilizados

- `Column` y `Row`: organización de la interfaz.
- `Card`: fichas y resumen de reseñas.
- `Button`: navegación y acciones.
- `RadioButton`: selección del tamaño.
- `Checkbox`: etiquetas y descuento.
- `Switch`: valoración de «Me gusta».
- `Slider`: calidad-precio.
- `TextField`: comentario del usuario.
- `AlertDialog`: confirmación de limpieza.
- `LinearProgressIndicator`: progreso de la ruta.
- `verticalScroll`: desplazamiento vertical.
- `FlowRow`: etiquetas y opciones de tamaño, que pasan a la línea siguiente si no caben.
- `Modifier.selectable` y `selectableGroup`: opciones de tamaño pulsables en toda la fila y agrupadas como excluyentes.
- `FilledTonalButton` e `IconButton`: selector de bar y favorito.
- `Modifier.widthIn`: ancho máximo del contenido en pantallas grandes.

### 5.3. Gestión de estados

Se utilizan `remember`, `mutableStateOf` y `mutableStateListOf` para gestionar la información durante la ejecución.

La clase `ReseñaPublicada` almacena una copia de los datos al publicar, evitando que los cambios posteriores del formulario alteren el resumen.

### 5.4. Pruebas realizadas

| # | Condición | Cómo se ha probado | Resultado esperado | Resultado | Observaciones |
|---|---|---|---|---|---|
| 1.1 | Móvil pequeño, vertical | Emulador Pixel 5 | Todo visible desplazando, sin textos cortados | Correcto | Tras cambiar las etiquetas y el tamaño a `FlowRow` (ver 5.5). |
| 1.2 | Tablet, vertical | Emulador Medium Tablet | Todo visible y bien proporcionado | Correcto | Las filas se estiraban a todo el ancho. Se limitó el contenido a 600 dp con `widthIn` y se centró. |
| 2.1 | Tema claro | Tema oscuro del sistema desactivado | Colores propios, texto legible | Correcto | |
| 2.2 | Tema oscuro | Tema oscuro del sistema activado | Colores propios en versión oscura, texto legible | Correcto | En Android 12+ se veían los colores del sistema. Se desactivó `dynamicColor` en `Theme.kt`. |
| 3.1 | Idioma español | Idioma del sistema: Español | Todos los textos en español | Correcto | |
| 3.2 | Idioma inglés | Idioma del sistema: English (US) | Todo en inglés salvo bares y tapas | Correcto | Había erratas y textos sin traducir («Preious bar», «1 of 8 bar», descripción del banner). Corregidos en `values-en/strings.xml`. |
| 4 | Fuente al máximo | Tamaño de fuente del sistema al máximo | Textos legibles, nada se solapa | Correcto | «Picante» y «Ración» se partían; resuelto con `FlowRow`. La barra de calidad-precio se estrecha, pero sigue siendo usable. |
| 5.1 | Recorrer con ▶ | Pulsar ▶ desde el bar 8 | Pasa al bar 1 | Correcto | |
| 5.2 | Recorrer con ◀ | Pulsar ◀ desde el bar 1 | Pasa al bar 8 | Correcto | |
| 5.3 | Publicar sin estrellas | Publicar con 0 estrellas | Toast «Puntúa la tapa antes de publicar» | Correcto | |
| 5.4 | Precio tapa | Bar 1 (2,50 €), sin / con descuento | 2,50 € / 2,25 € | Correcto | |
| 5.5 | Precio media ración | Bar 1, sin / con descuento | 5,00 € / 4,50 € | Correcto | Coincide con el ejemplo del enunciado. |
| 5.6 | Precio ración | Bar 1, sin / con descuento | 7,50 € / 6,75 € | Correcto | |
| 5.7 | Reseñar dos veces el mismo bar | Dos reseñas en el bar 1 | Ruta en «1 de 8 bares» | Correcto | |
| 5.8 | Cancelar el diálogo de Limpiar | Rellenar ▸ Limpiar ▸ Cancelar | El formulario no cambia | Correcto | |
### 5.5 Layout Inspector

**Problema detectado.** En un Pixel 5, la etiqueta «Picante» se partía letra a letra y «Ración» se cortaba en dos líneas.

**Cómo se localizó.** Con el Layout Inspector de Android Studio se vieron los bordes de cada elemento: las tres casillas de etiquetas estaban en un `Row`, y la última recibía solo el ancho que sobraba, demasiado estrecho para su texto. Un `Row` nunca pasa a la línea siguiente.

**Solución aplicada.** Se cambió el `Row` por un `FlowRow`, que pasa a la línea siguiente cualquier elemento que no quepa entero. Se aplicó lo mismo a las opciones de tamaño.

**Resultado.** Las etiquetas y los tamaños bajan completos a una segunda línea cuando no caben, también con la fuente al máximo.

<img src="capturas/inspector.png" width="500">.

### 5.6. Capturas de pantalla

**Móvil · tema claro · español**

| Pantalla principal | Reseña publicada |
|---|---|
| <img src="capturas/principal.png" width="250"> | <img src="capturas/resena.png" width="250"> |

**Modo oscuro e inglés**

| Modo oscuro | Inglés | Inglés · resumen |
|---|---|---|
| <img src="capturas/oscuro.png" width="250"> | <img src="capturas/ingles1.png" width="250"> | <img src="capturas/ingles2.png" width="250"> |

**Tablet y fuente al máximo**

| Tablet | Tablet · reseña | Fuente al máximo |
|---|---|---|
| <img src="capturas/principalTablet.png" width="250"> | <img src="capturas/resenaTablet.png" width="250"> | <img src="capturas/fuenteMaximo.png" width="250"> |
### 5.7. Recursos gráficos

- **Banner:** imagen generada con ChatGPT (OpenAI) a partir de una descripción propia.
- **Icono de la aplicación:** icono por defecto de la plantilla de Android Studio.
- **Iconos de la interfaz** (flechas, estrellas, corazón, botones): [Material Icons](https://fonts.google.com/icons) de Google, con licencia Apache 2.0.

### 5.8. Control de versiones

El desarrollo se gestiona mediante Git y GitHub, utilizando commits para registrar los cambios.

- **Etiqueta:** `entrega1`
- **Release:** `Entrega 1 – UT2`

### 5.9. Ampliaciones opcionales

- **Contador de caracteres del comentario.** Debajo del campo se muestra «N/200», actualizado mientras se escribe. El campo no admite más de 200 caracteres.
- **Logro «Crítico gastronómico».** Al publicar la reseña del tercer bar distinto, un diálogo anuncia el logro. Solo aparece una vez: reseñar de nuevo un bar ya reseñado o seguir con el cuarto no lo vuelve a mostrar.

## 6. Entrega 2 — UT3

### 6.1. Objetivo

En esta entrega GastroVote pasa de una sola pantalla a varias actividades que se comunican entre sí: se pasan datos y devuelven resultados, abren otras apps del móvil, ofrecen un menú en la barra superior, avisan con notificaciones y recuerdan el nombre del usuario y su progreso aunque se cierre la app.

### 6.2. Diagrama de navegación

```
MainActivity (inicio) ──▶ RutaActivity ──▶ DetalleBarActivity ──▶ ResenaActivity
   │                                          │   ▲                     │
   │                                          │   └── setResult() ──────┘  (devuelve la reseña)
   │                                          │
   │                                          └─▶ Llamar · Web · Cómo llegar · Compartir  (intents implícitos)
   │
   └─ menú ⋮ ─▶ AjustesActivity · Acerca de (diálogo) · Compartir GastroVote

Notificación «¡Reseña publicada!» ──(PendingIntent)──▶ DetalleBarActivity del bar reseñado
```

### 6.3. Pantallas

| Actividad | Contenido |
|---|---|
| `MainActivity` | Banner, saludo con el nombre del usuario, progreso de la ruta, estado de la conexión, botón «Ver la ruta» y menú ⋮. |
| `RutaActivity` | Los 8 bares generados con `forEachIndexed` a partir de los `string-array`, con ✓ si está reseñado y ♥ si es favorito. |
| `DetalleBarActivity` | Ficha del bar, dirección y teléfono, conexión, los cuatro intents implícitos, «Tu reseña» y el botón «Escribir reseña». |
| `ResenaActivity` | El formulario de reseña de la E1. El bar llega como extra y la reseña vuelve a la ficha al publicar. |
| `AjustesActivity` | Nombre del usuario y `Switch` de notificaciones. |
| Acerca de | `AlertDialog` con el nombre de la app, la versión y el autor. |

### 6.4. Cómo se ha implementado

- **Intent explícito con extra:** la ruta abre la ficha pasando la posición del bar (`Claves.EXTRA_INDICE_BAR`).
- **Devolver la reseña:** la ficha abre `ResenaActivity` con `rememberLauncherForActivityResult(StartActivityForResult())`. Al publicar, `ResenaActivity` hace `setResult(RESULT_OK)` con la reseña (`ReseñaPublicada` es `Serializable`) y `finish()`.
- **Atrás con confirmación:** `BackHandler` muestra «¿Descartar la reseña?» si el formulario está a medio rellenar.
- **Intents implícitos:** `ACTION_DIAL`, `ACTION_VIEW` (web y `geo:0,0?q=`) y `ACTION_SEND` con selector. Todos se comprueban con `resolveActivity()` y están declarados en `<queries>`.
- **Menú:** `DropdownMenu` en las acciones de la `TopAppBar` del inicio.
- **Estado al girar:** `rememberSaveable` en el formulario y en la reseña mostrada en la ficha.
- **SharedPreferences** (`componentes/Preferencias.kt`): nombre, notificaciones, bares reseñados y favoritos. Los conjuntos se guardan como `Set<String>`. Las pantallas se refrescan al volver con `LifecycleEventEffect(ON_RESUME)`.
- **Notificaciones** (`componentes/Notificaciones.kt`): canal propio `canal_resenas`, permiso `POST_NOTIFICATIONS` pedido con `RequestPermission()` en Android 13+, y aviso solo si está activado en Ajustes.
- **Conexión** (`componentes/Conexion.kt`): `ConnectivityManager` y `NetworkCapabilities` para distinguir Wi-Fi, datos o sin conexión. Sin conexión, el botón Web se desactiva.
- **Constantes:** todas las claves de extras, preferencias y el canal están en el objeto `Claves`.

### 6.5. Pruebas realizadas

| # | Situación | Cómo se ha probado | Resultado esperado | Resultado | Observaciones |
|---|---|---|---|---|---|
| 1 | Recorrido completo | Inicio ▸ Ver la ruta ▸ bar ▸ Escribir reseña ▸ Publicar | La ficha muestra «Tu reseña» y la ruta marca el bar con ✓ | Correcto | El tamaño aparecía como la clave interna («Media»). Se traduce con su `string` («Media ración» / «Half portion»). |
| 2 | Giro con el formulario a medias | Rellenar parte del formulario y girar el emulador | No se pierde ningún dato | Correcto | Gracias a `rememberSaveable`. |
| 3 | Cerrar y volver a abrir | Nombre, favoritos y reseñas ▸ cerrar desde recientes ▸ abrir | Se conservan el saludo, el progreso («4 de 8») y los ♥ | Correcto | Ruta e inicio no se recreaban al volver; se refrescan con `ON_RESUME`. |
| 4.1 | Llamar | Emulador con Google Play | Abre el marcador con el teléfono | Correcto | |
| 4.2 | Web | Emulador con Google Play | Abre Chrome con la web del bar | Correcto | |
| 4.3 | Cómo llegar | Emulador con Google Play | Abre Maps con la dirección | Correcto | |
| 4.4 | Compartir | Emulador con Google Play | Selector con el texto de la tapa y el bar | Correcto | Faltaba `resolveActivity()` y el `<queries>` de `SEND`; añadidos. |
| 5 | Modo avión | Activar modo avión ▸ inicio y ficha | Aviso «Sin conexión» y botón Web desactivado | Correcto | |
| 6.1 | Notificaciones activadas | Permiso concedido, Switch activado ▸ publicar | «¡Reseña publicada! Llevas N de 8 bares» | Correcto | Al llegar a 8, también «¡Ruta completada!» (id distinto para que no se sustituyan). |
| 6.2 | Notificaciones desactivadas | Switch desactivado en Ajustes ▸ publicar | No aparece ninguna notificación | Correcto | |
| 6.3 | Permiso denegado | Reinstalar ▸ denegar el permiso ▸ publicar | No aparece notificación y la app no falla | Correcto | `mostrarNotificacion` comprueba el permiso antes de `notify()`. |
| 6.4 | Volver sin publicar | Escribir reseña ▸ ← sin publicar | No aparece notificación | Correcto | La notificación solo se lanza dentro de `RESULT_OK`. |

### 6.6. Capturas de pantalla

| Inicio | Ruta | Ficha con reseña | Menú ⋮ |
|---|---|---|---|
| <img src="capturas/e2_inicio.png" width="200"> | <img src="capturas/e2_ruta.png" width="200"> | <img src="capturas/e2_ficha_resena.png" width="200"> | <img src="capturas/e2_menu.png" width="200"> |

| Ajustes | Sin conexión | Compartir | Notificación |
|---|---|---|---|
| <img src="capturas/e2_ajustes.png" width="200"> | <img src="capturas/e2_sin_conexion.png" width="200"> | <img src="capturas/e2_compartir.png" width="200"> | <img src="capturas/e2_notificacion.png" width="200"> |

### 6.7. Ampliaciones opcionales

- **La notificación abre la ficha del bar.** Al tocar «¡Reseña publicada!», se abre la ficha del bar reseñado. Se construye un intent explícito a `DetalleBarActivity` con el índice como extra y se envuelve en un `PendingIntent` (`FLAG_IMMUTABLE`, obligatorio desde Android 12), que se asigna con `setContentIntent()`.

### 6.8. Recursos gráficos

- **Icono de la notificación:** `outline_restaurant_24` de [Material Icons](https://fonts.google.com/icons), con licencia Apache 2.0.

### 6.9. Control de versiones

- **Rama de desarrollo:** `entrega2`, fusionada en `master` al terminar.
- **Etiqueta:** `entrega2`
- **Release:** `Entrega 2 – UT3`

## 7. Entrega 3 — UT4

### 7.1. Objetivo

En esta entrega GastroVote guarda todos sus datos en una base de datos local con **Room**. Los bares se cargan desde `assets/bares.json` en la primera ejecución. Las reseñas, los favoritos y los logros se guardan en la base de datos y se conservan al cerrar la app. Se añaden las pantallas **Mis reseñas**, **Favoritos** y **Mis logros**, y un **recordatorio diario con WorkManager**.

### 7.2. Arquitectura

```
Pantalla (Activity + Composables)
        │  collectAsState()
        ▼
ViewModel (AndroidViewModel, StateFlow + viewModelScope)
        │
        ▼
GastroVoteRepositorio
        │
        ▼
GastroVoteDAO  ──▶  Room (gastrovote.db)
```

- Cada pantalla tiene su `AndroidViewModel`. Las pantallas no acceden nunca al repositorio ni al DAO.
- Las lecturas que pinta una pantalla devuelven `Flow`, y el ViewModel las convierte en `StateFlow` con `stateIn`. Así, cualquier cambio en la base de datos actualiza la pantalla sola.
- Las escrituras son funciones `suspend` que se lanzan con `viewModelScope.launch`. No se usa `allowMainThreadQueries()`.
- `GastroVoteDatabase` es un **Singleton** (`getInstance()` con `@Volatile` y `synchronized`).

### 7.3. Esquema de la base de datos

Base de datos `gastrovote.db`, versión 1.

**Tabla `bares`**

| Campo | Tipo | Notas |
|---|---|---|
| `id` | Int | Clave primaria |
| `nombre` | String | |
| `tapa` | String | |
| `descripcion` | String | |
| `precio` | Double | Precio de la tapa |
| `direccion` | String | |
| `telefono` | String | |
| `web` | String | |
| `favorito` | Boolean | `false` por defecto |

**Tabla `resenas`**

| Campo | Tipo | Notas |
|---|---|---|
| `id` | Long | Clave primaria autogenerada |
| `barId` | Int | Clave ajena → `bares.id` (`ON DELETE CASCADE`), con índice |
| `fecha` | Long | Milisegundos desde 1970 |
| `tamano` | String | Tapa, media ración o ración |
| `precioFinal` | Double | Con el multiplicador y el descuento aplicados |
| `puntuacion` | Int | 1 a 5 estrellas |
| `calidadPrecio` | Int | 0 a 10 |
| `etiquetas` | String | Vegetariana, sin gluten, picante |
| `meGusta` | Boolean | |
| `comentario` | String | |

**Tabla `logros`**

| Campo | Tipo | Notas |
|---|---|---|
| `id` | Int | Clave primaria |
| `nombre` | String | |
| `descripcion` | String | |
| `conseguido` | Boolean | `false` por defecto |
| `fecha` | Long? | Fecha en que se consiguió, `null` si está pendiente |

**Relación**

```
bares (1) ────────< (N) resenas
   id                    barId  (FK, ON DELETE CASCADE)
```

Un bar tiene varias reseñas y cada reseña pertenece a un único bar. La tabla `logros` no se relaciona con las demás.

**Clases de resultado (no son tablas)**

| Clase | Para qué | Cómo |
|---|---|---|
| `BarConResenas` | Ficha: un bar con todas sus reseñas | `@Embedded` + `@Relation` + `@Transaction` |
| `BarRuta` | Ruta y Favoritos: bar, media y si está reseñado | `LEFT JOIN` + `GROUP BY` + `AVG` + `COUNT` |
| `ResenaConBar` | Mis reseñas: reseña con el nombre del bar | `INNER JOIN` |

### 7.4. Pantallas nuevas y cambios

```
MainActivity ──▶ RutaActivity ──▶ DetalleBarActivity ──▶ ResenaActivity (nueva o editar)
   │
   └─ menú ⋮ ─▶ Mis reseñas ──▶ editar (ResenaActivity con su id) · borrar (diálogo)
             ─▶ Favoritos ──▶ DetalleBarActivity
             ─▶ Mis logros
             ─▶ Ajustes · Acerca de · Compartir

Notificación del recordatorio ──(PendingIntent)──▶ RutaActivity
```

| Pantalla | Contenido |
|---|---|
| Inicio | Progreso de la ruta calculado en la base de datos (`COUNT(DISTINCT barId)`). |
| Ruta | `LazyColumn` con los 8 bares, su puntuación media, ✓ si está reseñado y ♥ si es favorito. |
| Ficha | Datos del bar, media, botón de favorito guardado en la base de datos y lista de sus reseñas. |
| Nueva reseña | Inserta una reseña nueva o, si llega con el id de una reseña, la carga y la actualiza. |
| **Mis reseñas** | `LazyColumn` con todas las reseñas, de la más reciente a la más antigua. Arriba, un `ExposedDropdownMenuBox` con «Todos los bares» y los 8 bares para filtrar. Al mantener pulsada una reseña (`combinedClickable` + `DropdownMenu`) se puede editar o borrar; el borrado pide confirmación con un `AlertDialog`. |
| **Favoritos** | Los bares marcados como favoritos, con la misma tarjeta de la Ruta. |
| **Mis logros** | `LazyVerticalGrid` de 2 columnas. Los conseguidos, en color y con su fecha; los pendientes, en gris. |

### 7.5. Cómo se ha implementado

- **Carga inicial** (`datos/CargaInicial.kt`): si la tabla `bares` está vacía, se lee `bares.json` con `org.json` en `Dispatchers.IO` y se insertan los 8 bares y los 4 logros.
- **Puntuación media y progreso:** consultas con `AVG(puntuacion)` y `COUNT(DISTINCT barId)`.
- **Favoritos:** `UPDATE bares SET favorito = :favorito WHERE id = :barId`.
- **Logros:** `comprobarLogros()` en el repositorio, que se llama al publicar o borrar una reseña y al marcar un favorito. Usa consultas de recuento y desbloquea cada logro con `UPDATE ... WHERE conseguido = 0`, para que un logro solo se anuncie una vez.

| Logro | Condición |
|---|---|
| Primer bocado | Publicar la primera reseña |
| Crítico gastronómico | Reseñar 3 bares distintos |
| Corazón tapero | Marcar 3 bares como favoritos |
| Ruta completada | Reseñar los 8 bares |

- **Recordatorio** (`worker/RecordatorioWorker.kt`): `CoroutineWorker` programado al abrir la app con `PeriodicWorkRequestBuilder(1, TimeUnit.DAYS)` y `enqueueUniquePeriodicWork(KEEP)`, con la restricción `setRequiresBatteryNotLow(true)`. Si quedan bares por reseñar y las notificaciones están activadas, muestra «Te quedan N bares por probar. ¿Hoy cae alguno?». En Ajustes, el botón «Probar recordatorio» lanza el mismo trabajo una vez con `OneTimeWorkRequest`.
- **SharedPreferences:** solo guarda el nombre del usuario y si las notificaciones están activadas. Se han quitado los `string-array` y las preferencias de reseñados y favoritos.

### 7.6. Pruebas realizadas

| # | Situación | Cómo se ha probado | Resultado esperado | Resultado | Observaciones |
|---|---|---|---|---|---|
| 1 | Primera ejecución | Desinstalar ▸ instalar ▸ abrir | Se cargan los 8 bares y los 4 logros pendientes | Correcto | |
| 2.1 | Publicar | Escribir una reseña en un bar | Sale en la ficha y en Mis reseñas; cambian la media y el progreso | Correcto | |
| 2.2 | Editar | Mis reseñas ▸ mantener pulsada ▸ Editar ▸ cambiar puntuación | La reseña y la media se actualizan | Correcto | |
| 2.3 | Borrar | Mis reseñas ▸ mantener pulsada ▸ Borrar ▸ Cancelar / Sí, borrar | Con Cancelar no cambia nada; con Sí, desaparece y la media se recalcula | Correcto | |
| 3 | Filtrar | Elegir un bar en el desplegable ▸ volver a «Todos los bares» | Solo salen las de ese bar; después vuelven todas | Correcto | |
| 4 | Cerrar y abrir | Reseñas, favoritos y logros ▸ cerrar desde recientes ▸ abrir | Todo sigue igual | Correcto | |
| 5.1 | Logro Primer bocado | Publicar la primera reseña | Diálogo del logro y logro con fecha en Mis logros | Correcto | |
| 5.2 | Logro Crítico gastronómico | Reseñar 3 bares distintos | Diálogo del logro | Correcto | |
| 5.3 | Logro Corazón tapero | Marcar 3 favoritos | Diálogo del logro | Correcto | |
| 5.4 | Logro Ruta completada | Reseñar los 8 bares | Diálogo del logro | Correcto | |
| 6 | Database Inspector | View ▸ Tool Windows ▸ App Inspection | Se ven las tablas `bares`, `resenas` y `logros` con sus datos | Correcto | Captura en 7.7 |
| 7.1 | Recordatorio activado | Ajustes ▸ notificaciones activadas ▸ Probar recordatorio | «Te quedan N bares por probar. ¿Hoy cae alguno?» con el N correcto | Correcto | |
| 7.2 | Recordatorio desactivado | Ajustes ▸ notificaciones desactivadas ▸ Probar recordatorio | No aparece ninguna notificación | Correcto | |

### 7.7. Capturas de pantalla

| Ruta | Ficha | Mis reseñas | Filtro por bar |
|---|---|---|---|
| <img src="capturas/e3_ruta.png" width="200"> | <img src="capturas/e3_ficha.png" width="200"> | <img src="capturas/e3_mis_resenas.png" width="200"> | <img src="capturas/e3_filtro.png" width="200"> |

| Editar o borrar | Confirmar borrado | Favoritos | Mis logros |
|---|---|---|---|
| <img src="capturas/e3_menu_resena.png" width="200"> | <img src="capturas/e3_borrar.png" width="200"> | <img src="capturas/e3_favoritos.png" width="200"> | <img src="capturas/e3_logros.png" width="200"> |

| Logro desbloqueado | Recordatorio | Buscador | Deshacer borrado |
|---|---|---|---|
| <img src="capturas/e3_logro.png" width="200"> | <img src="capturas/e3_recordatorio.png" width="200"> | <img src="capturas/e3_buscador.png" width="200"> | <img src="capturas/e3_deshacer.png" width="200"> |

**Database Inspector**

<img src="capturas/e3_database_inspector.png" width="700">

### 7.8. Ampliaciones opcionales

- **Buscador en la Ruta.** Un campo de texto filtra los bares por nombre o tapa con una consulta `LIKE '%' || :texto || '%'` en el DAO.
- **Ordenar la Ruta.** Desde el icono de la barra superior se elige el orden de la ruta, la mejor puntuación media o el precio más bajo.
- **Deslizar para borrar con deshacer.** En Mis reseñas, al deslizar una tarjeta hacia la izquierda (`SwipeToDismissBox`) se borra la reseña y aparece un `Snackbar` con «Deshacer», que la vuelve a insertar con su mismo id.
- **La notificación abre la Ruta.** Al tocar el recordatorio se abre `RutaActivity` mediante un `PendingIntent`.

### 7.9. Control de versiones

- **Rama de desarrollo:** `entrega3`, fusionada en `master` al terminar.
- **Etiqueta:** `entrega3`
- **Release:** `Entrega 3 – UT4`


## 8. Cómo ejecutar GastroVote

1. Clonar el repositorio.
2. Abrir el proyecto desde Android Studio.
3. Esperar a que finalice la sincronización de Gradle.
4. Seleccionar un emulador o dispositivo Android compatible.
5. Ejecutar la aplicación.

## 9. Mejoras futuras

Como posibles ampliaciones se contempla:

- Sincronizar las reseñas con un servidor para compartirlas entre usuarios.
- Añadir fotos de las tapas a las reseñas.
- Mostrar los bares de la ruta en un mapa.
