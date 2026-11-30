# Simulador de Historial de Navegación Web

Proyecto final — Algoritmos y Estructuras de Datos
Tema: Grupo 6 — Sistema de Historial de Navegación Web

## Descripción
Simula los botones **atrás** y **adelante** de un navegador usando **pilas**.

- `pilaAtras`: páginas anteriores a la actual.
- `pilaAdelante`: páginas a las que se puede volver a avanzar tras retroceder.
- Visitar una página nueva guarda la actual en `pilaAtras` y **vacía** `pilaAdelante`.

## Funciones
1. Visitar una nueva página
2. Retroceder
3. Avanzar
4. Mostrar página actual
5. Mostrar historial completo (orden cronológico)
6. Limpiar historial

## Estructura
```
src/
├── HistorialNavegacion.java   # lógica (pilas)
└── Main.java                  # menú de consola
```

## Compilar y ejecutar (JDK 8 o superior)
```bash
javac -d out src/*.java
java -cp out Main
```

## Ejemplo
```
Opcion: 1  -> URL: https://youtube.com
Opcion: 1  -> URL: https://utp.edu.pe
Opcion: 2  -> Retrocediste a: https://youtube.com
Opcion: 3  -> Avanzaste a: https://utp.edu.pe
```
