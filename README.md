# HomeControl - Sistema de Automatización del Hogar

HomeControl es un sistema desarrollado en Java (Maven) que permite la gestión centralizada de dispositivos inteligentes en el hogar (luces, cerraduras y termostatos). El proyecto fue diseñado aplicando rigurosamente patrones de diseño GoF, principios SOLID y patrones GRASP para garantizar un bajo acoplamiento y alta cohesión.

## 🛠️ Tecnologías Utilizadas
*   **Lenguaje:** Java
*   **Gestor de dependencias:** Apache Maven
*   **Entorno:** Apache NetBeans

## 🧩 Patrones de Diseño Aplicados (GoF)

### Creacionales
*   **Singleton:** `HubCentral` (único punto de coordinación).
*   **Factory Method:** `DispositivoFactory` (creación de dispositivos por tipo).
*   **Abstract Factory:** `FabricaDispositivosInteligentes` y `FabricaDispositivosLegacy` (creación de familias de dispositivos).
*   **Prototype:** `Escena` (clonación de configuraciones de escenas).
*   **Builder:** `Escena.Builder` (construcción paso a paso de escenas complejas).

### Estructurales
*   **Adapter:** `CerraduraAdapter` y `TermostatoAdapter` (integración de equipos legados).
*   **Facade:** `HomeControlFacade` y `GestorDeEscenas` (interfaz simplificada para el cliente).
*   **Proxy:** `CerraduraProxy` (control de acceso y seguridad).
*   **Bridge:** `ControlRemoto` (desacoplamiento de protocolos Wi-Fi/Zigbee).
*   **Decorator:** `DecoradorBitacora` y `DecoradorConsumo` (añadir responsabilidades dinámicamente).
*   **Composite:** `GrupoDispositivos` (tratar grupos y dispositivos individuales de forma uniforme).

### De Comportamiento
*   **State:** Manejo del estado de los dispositivos (Encendido/Apagado).
*   **Observer:** `SensorMovimiento` notifica a luces y notificadores.
*   **Command:** `ControlComandos` y comandos específicos (con opción de deshacer).
*   **Memento:** `HistorialTermostato` (restauración de estados anteriores).

## 🏗️ Principios de Diseño
*   **SOLID:** Se aplicaron SRP, OCP, LSP, ISP y DIP (sin uso de inyección de dependencias por constructor, manteniendo la instanciación interna).
*   **GRASP:** Se aplicaron Experto, Creador, Bajo Acoplamiento, Alta Cohesión y Controlador.

## 🚀 Cómo ejecutar el proyecto
1. Clona el repositorio.
2. Abre el proyecto en Apache NetBeans (o tu IDE favorito).
3. Compila el proyecto usando Maven:
   ```bash
   mvn clean install