# \# Evaluación Android PRT-170

# 

# Solución de los dos ejercicios, en Java con vistas XML. Versión mínima: Android 8.0 (API 26).

# 

# \## Ejercicio 1 · FotosTGS

# 

# Permite tomar una fotografía, asignarle nombre y descripción, y guardar la ruta de la imagen en SQLite.

# 

# | Ventana | Clase |

# |---|---|

# | Menú | `MainActivity` |

# | Cámara | `CamaraActivity` |

# | Fotografía | `FotografiaActivity` |

# | Formulario (crear y consultar) | `FormularioActivity` |

# | Listado de fotos | `ListadoActivity` |

# 

# \- La imagen se guarda como archivo en el almacenamiento privado de la app.

# \- En la tabla `fotos` se guardan `id`, `nombre`, `descripcion` y `ruta` (`FotoDbHelper`).

# \- La cámara usa la librería CameraX.

# 

# \## Ejercicio 2 · ClimaTGS

# 

# Al presionar "Leer REST", consulta un servicio REST y muestra temperatura, humedad y viento de Bogotá.

# 

# \- Petición GET con `HttpURLConnection`, en un hilo aparte para no bloquear la pantalla.

# \- Si no hay conexión, muestra un mensaje de error.

# \- Datos del tiempo: \[Open-Meteo](https://open-meteo.com/).

# 

# \## Cómo ejecutarlos

# 

# 1\. Clonar el repositorio.

# 2\. En Android Studio: \*\*File > Open\*\* y elegir la carpeta `FotosTGS` o `ClimaTGS`. Cada una es un proyecto independiente.

# 3\. Esperar la sincronización de Gradle y ejecutar en un emulador o celular.

