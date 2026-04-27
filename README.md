# Sistema de Parques y Cultura de Medellín

## Cómo abrir en VS Code

1. Descomprime el ZIP
2. Abre VS Code → File → Open Folder → selecciona `ParquesMedellin`
3. Instala la extensión **Extension Pack for Java** si no la tienes
4. Ve a `src/main/java/com/example/Main.java` y presiona ▶ Run

## Estructura del proyecto

```
ParquesMedellin/
└── src/main/java/com/example/
    ├── EspacioCultural.java   ← Interfaz
    ├── JardinBotanico.java    ← Clase 1
    ├── MuseoDeAntioquia.java  ← Clase 2
    ├── ParqueExplora.java     ← Clase 3
    └── Main.java              ← Main / Prueba
```

## Salida esperada

```
Lugar: Jardín Botánico
Horario: 9:00 AM - 4:30 PM
Requisito: Entrada libre (algunos eventos requieren registro)
Actividad: Caminando por el Bosque Tropical...
--------------------------------------------------
Lugar: Museo de Antioquia
Horario: 10:00 AM - 5:30 PM
Requisito: Boleta pagada (descuento para estudiantes con carné)
Actividad: Recorriendo las obras de Fernando Botero y colecciones permanentes...
--------------------------------------------------
Lugar: Parque Explora
Horario: 8:00 AM - 6:00 PM
Requisito: Boleta pagada (acceso al acuario requiere tiquete adicional)
Actividad: Interactuando con experimentos de ciencia y tecnología...
--------------------------------------------------
```
