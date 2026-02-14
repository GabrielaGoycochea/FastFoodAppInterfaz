![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluación Formativa Semana 6 – Desarrollo Orientado a Objetos II

## 👤 Autor del proyecto
- **Nombre completo:** Gabriela Goycochea
- **Sección:** 002A
- **Carrera:** Analista Programador Computacional
- **Sede:** Duoc Online

---

## 📘 Descripción general del sistema

El sistema FastFoodAppInterfaz Es una interfaz donde refleja un menu de iteración con el usuario, es posible realizar 4 acciones:
- Registrar Pedido
- Lista de Pedidos
- Asignar repartidor e Iniciar Entrega
- Salir



---

## 🧱 Estructura general del proyecto

```plaintext

 FastFoodAppInterfaz
 ├── .idea/
 ├── .mvn
 ├── src/
 │    ├── main
 │    │     ├── java
 │    │     │    └──com.duoc.Sistema.FastFood.Interfaz
 │    │     │             ├── Gestor
 │    │     │             │     └──ControladorPedido
 │    │     │             │
 │    │     │             ├── Model
 │    │     │             │     └──EstadoPedido
 │    │     │             │     └──Pedido
 │    │     │             │     └──PedidoComida
 │    │     │             │     └──PedidoEnvio
 │    │     │             │     └──PedidoExpress
 │    │     │             │     └──Repartidor
 │    │     │             │     └──Requerimiento
 │    │     │             │     
 │    │     │             │       
 │    │     │             └── UI                  
 │    │     │                  └── Main
 │    │     │                  └──VentanaAsignarRepartidor
 │    │     │                  └──VentanaListaPedidos
 │    │     │                  └──VentanaPrincipal     
 │    │     │                  └──VentanaRegistroPedido
 │    │     │ 
 │    │     │
 │    │     ├──resources    
 │    │     └──README.md                  
 │    │
 │    └──test
 │
 └──  .gitignore
   

````

# com.duoc.Sistema.FastFood.Interfaz

El sistema contiene 3 paquetes Gestor - Model - UI

En gestor especificamente se controlan los pedidos gestionar la lista y repartidores.
Permite el acceso manual de repartidores y automaticos

La clase Repartidor permite ingreso de datos y validar los requerimientos para validar entregas.

Luego tenemos Pedido y los tipos pedidos que cada uno tiene sus caracteristicas y heredan desde pedido lo requerido.
EstadoPedido y Requerimientos muestras el estado en el que se encuentra el pedido y requerimiento es para verificar que cumpla
lo necesario para el reparto.

La clase UI es la que tiene las gestion de ventanas y el main.
Cada una de las ventanas aplica a un despliegue para la misma y estas en total son 4 ventanas separadas para modificar.
El Main sirve para ejecutar el proyecto completo.

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/GabrielaGoycochea/FastFoodAppInterfaz.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Ejecuta el archivo `Main.java` desde el paquete `UI` para resultados en consola.

4. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).


---

**Repositorio GitHub:** https://github.com/GabrielaGoycochea/FastFoodAppInterfaz.git
**Fecha de entrega:** 14/02/2026

---

© Duoc UC | Escuela de Informática y Telecomunicaciones |  