# ♠ Poker Java

Juego de Poker multijugador de escritorio desarrollado en Java con interfaz gráfica Swing. Permite que múltiples jugadores se conecten a mesas de juego, realicen apuestas y compitan en tiempo real dentro de la misma sesión.

---

## Capturas de pantalla

![Login](screenshots/Login.png)
![Ingresar a mesa](screenshots/Ingresar%20a%20mesa.png)
![Sala de espera](screenshots/Sala%20espera.png)
![Juego](screenshots/JuegoPoker.png)
![Admin](screenshots/Admin.png)

---

## Características

- Registro e inicio de sesión de jugadores con persistencia en JSON
- Múltiples jugadores simultáneos en la misma sesión
- Sala de espera en tiempo real hasta completar el cupo de la mesa
- Sistema de apuestas completo (iniciar, pagar, pasar)
- Pedido de nuevas cartas por mano
- Detección automática de figuras: Póker, Escalera, Pierna, Par, Sin figura
- Panel de administración para crear y gestionar mesas
- UI temática estilo casino (verde mesa, acentos dorados)

---

## Patrones de diseño aplicados

| Patrón | Uso |
|--------|-----|
| **Facade** | `Fachada.java` centraliza el acceso a toda la lógica del sistema |
| **State** | Estado de la mesa (Abierta → Iniciada → Finalizada) y de la mano |
| **Observer** | Notificaciones entre mesa, manos y vistas en tiempo real |
| **Strategy / Polymorphism** | Evaluación de figuras (`Poker`, `Escalera`, `Pierna`, `Par`, `SinFigura`) |
| **Adapter** | `CartaAddapter` adapta la carta interna a la interfaz de la librería externa |
| **Inheritance** | Jerarquía de usuarios (`Usuario` → `Jugador` / `Administrador`) |

---

## Tecnologías

- **Java 21**
- **Java Swing** — interfaz gráfica de escritorio
- **Apache Ant / NetBeans** — build system
- **Gson 2.10.1** — persistencia de usuarios en JSON
- **PanelCartasPoker** — librería externa para renderizado de cartas

---

## Cómo ejecutar

### Requisitos
- JDK 21 o superior
- NetBeans (recomendado) o cualquier IDE compatible con proyectos Ant

### Pasos
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/maxifornio/poker-java.git
   ```
2. Abrir el proyecto en NetBeans: **File → Open Project**
3. Click derecho en el proyecto → **Run**

### Usuarios precargados
| Rol | Cédula | Contraseña |
|-----|--------|------------|
| Administrador | 100 | 100 |
| Jugador | 1 | 1 |
| Jugador | 2 | 2 |
| Jugador | 3 | 3 |

Para probar multijugador, iniciá sesión con distintos jugadores y unilos a la misma mesa.

---

## Estructura del proyecto

```
src/
├── Fachada/                        # Facade + controladores centrales + persistencia
├── HerenciaUsuario/                # Clases Usuario, Jugador, Administrador
├── InterfazGraficaLogicaLogIn/     # Pantallas de login y registro
├── LogicaCasoDeUsoJugarAlPoker/    # Sala de espera + pantalla de juego
├── LogicaCasoDeUsoIngresarAUnaMesa/
├── LogicaCasoDeUsoCrearMesa/
├── LogicaCasoDeUsoAdministrarMesas/
├── LogicaPoker/                    # Lógica central: cartas, mazo, apuestas
├── PolimorfismoFigura/             # Evaluación de figuras de póker
├── StateEstadoMesa/                # Estados de la mesa (State pattern)
├── StateEstadoMano/                # Estados de la mano (State pattern)
├── UI/                             # Tema visual centralizado (UITheme)
└── observador/                     # Implementación Observer
lib/
├── PanelCartasPoker.jar            # Librería de cartas
└── gson-2.10.1.jar                 # Serialización JSON
```

---

## Autor

**Maxi Fornio**  
[github.com/maxifornio](https://github.com/maxifornio)
