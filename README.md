<div align="center">

# BAZAR

### Vender con rapidez, controlar el stock y conocer el resultado del día.
**Sistema de gestión desarrollado a medida para un bazar de barrio.**

[![Bazar CD](https://github.com/FacuOlivieri/Bazar/actions/workflows/deploy.yml/badge.svg)](https://github.com/FacuOlivieri/Bazar/actions/workflows/deploy.yml)
![Java](https://img.shields.io/badge/Java-21-1d1a17?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-19-20232A?style=flat-square&logo=react&logoColor=61DAFB)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?style=flat-square&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=flat-square&logo=docker&logoColor=white)

[Probar la demo](#probar-la-demo) · [El problema](#el-problema) · [Un día en el bazar](#un-día-en-el-bazar) · [Pantallas](#pantallas) · [Roles y permisos](#roles-y-permisos) · [Detrás de escena](#detrás-de-escena)

</div>

---

## Probar la demo

El sistema se encuentra publicado y puede utilizarse directamente desde el navegador, sin instalar nada.

**Dirección:** [http://129.121.34.54/login](http://129.121.34.54/login)

| Perfil | Usuario | Contraseña | Acceso |
|---|---|---|---|
| **Empleado** | `empleado` | `12345678` | Mostrador, productos (solo lectura), clientes, cupones y ventas |

Las pantallas del perfil de administrador (dueño) se muestran en las capturas de la sección [Pantallas](#pantallas).

**Recorrido sugerido (cinco minutos):**

1. Iniciar sesión con el usuario indicado.
2. En **Productos**, observar el stock y los sellos «Reponer».
3. En **Mostrador**, buscar un producto, agregarlo al ticket, elegir un cliente y presionar **Cobrar**. Si aún no hay clientes cargados, se crean en **Clientes**.
4. En **Ventas**, abrir la operación recién registrada y revisar su ticket.
5. En **Productos**, comprobar que el stock del artículo vendido disminuyó.

---

## El problema

Un bazar de barrio vende cientos de artículos pequeños y de bajo precio: ollas, esponjas, cuadernos, baldes. Con un cliente esperando en el mostrador, el dueño y los empleados necesitan resolver tres situaciones habituales:

| Situación habitual | Con Bazar |
|---|---|
| Buscar un precio y calcular el total a mano | Se busca el producto, se presiona **Agregar** y el total se calcula automáticamente |
| Advertir la falta de un producto cuando el cliente lo solicita | Un sello visible indica qué productos conviene reponer |
| Conocer lo vendido recién al cierre del día | La caja del día está disponible en pantalla en todo momento |

Es un sistema funcional y no una maqueta: incluye inicio de sesión, base de datos y despliegue en un servidor.

---

## Un día en el bazar

El siguiente recorrido muestra el uso del sistema durante una jornada, con capturas de la demo. Los productos, clientes e importes son ejemplos ficticios.

### 9:00 · Apertura

El dueño inicia sesión y abre **Productos**. Los artículos con pocas unidades se marcan con el sello **Reponer**, y el panel lateral arma el **pedido al proveedor**, agrupado por marca.

![Productos y stock, con el sello Reponer y el pedido al proveedor](imagenes/Menu%20Productos.png)

### 11:30 · Venta con cupón

Se agregan al ticket un termo, una jarra y dos bandejas, se selecciona al cliente por nombre o DNI y se ingresa el código de un cupón de 10 %: el total se actualiza al instante.

![Mostrador con el ticket armado, el cliente elegido y el cupón aplicado](imagenes/Pantalla%20nueva%20venta%20datos%20cargados.png)

Al presionar **Cobrar**, el sistema descuenta el stock y marca el cupón como utilizado, ya que solo puede canjearse una vez. El mostrador queda disponible para la siguiente venta.

![Aviso de venta registrada, con el cliente, el cupón y el total cobrado](imagenes/Pantalla%20Venta%20confirmada.png)

### 20:00 · Cierre

El dueño consulta la cantidad de ventas del día y el total recaudado. Ante un reclamo, localiza la operación en el **historial** y abre el ticket original, con los precios vigentes en esa fecha.

![Historial de ventas con filtros por cliente y por fecha](imagenes/Pantalla%20Registros%20de%20Ventas.png)

---

## Pantallas

| Pantalla | Función |
|---|---|
| **Mostrador** | Armar el ticket, aplicar un cupón y cobrar |
| **Productos y stock** | Catálogo, precios, alertas de reposición y pedido al proveedor |
| **Clientes** | Registro de clientes: DNI, teléfono, correo y dirección |
| **Cupones** | Descuentos porcentuales de un solo uso |
| **Ventas** | Historial filtrable por cliente y por fecha |
| **Administración** | Alta y baja de usuarios, y asignación de permisos |

**Clientes**

![Pantalla de clientes con un cliente recién cargado](imagenes/Cliente%20Creado.png)

**Cupones**

![Pantalla de cupones con un cupón disponible](imagenes/Cupon%20Creado.png)

**Administración** *(visible solo para el dueño)*

Cada usuario tiene uno o más roles y un estado de cuenta (habilitada, bloqueada o vencida).

![Edición de un usuario: roles y estado de la cuenta](imagenes/Modificar%20Usuario.png)

Los roles agrupan permisos, que se asignan marcando casillas.

![Edición de un rol: selección de permisos](imagenes/Cargar%20Permisos%20a%20Roles.png)

![Listado de roles con sus permisos ya asignados](imagenes/Menu%20Roles.png)

Cada permiso indica en cuántos roles se utiliza.

![Listado de permisos y los roles que los utilizan](imagenes/Menu%20Permisos.png)

<details>
<summary><b>Ver más capturas</b></summary>

<br>

**Mostrador**

![Mostrador con el ticket vacío, listo para una venta nueva](imagenes/Inicio%20Proceso%20de%20Venta.png)

**Carga de un producto**

![Formulario de nuevo producto, vacío](imagenes/Formulario%20Nuevo%20Producto.png)

![Formulario de nuevo producto completo, con nombre, marca, precio y stock](imagenes/Formulario%20Productos%20cargado.png)

![Aviso de confirmación: el producto se agregó al catálogo](imagenes/Aviso%20Nuevo%20Producto%20Cargado.png)

**Creación de un cupón**

![Formulario de nuevo cupón, con código y porcentaje de descuento](imagenes/Formulario%20Crear%20Cupon.png)

**Administración**

![Listado de usuarios con sus roles y su estado](imagenes/Menu%20Usuarios.png)

![Aviso de confirmación tras guardar los cambios de un rol](imagenes/Roles%20Actualizados.png)

</details>

---

## Características destacadas

- **Operación rápida.** Las acciones frecuentes tienen atajos de teclado: `F2` para buscar y `F12` para cobrar.
- **Stock siempre visible.** Los estados «Reponer» y «Sin stock» se identifican a simple vista, y el sistema no permite vender más unidades de las disponibles.
- **Ventas inalterables.** Una modificación posterior de precios no afecta a las ventas ya registradas, que conservan el importe cobrado.
- **Cupones de un solo uso.** Una vez canjeado, el cupón queda marcado y no puede reutilizarse.
- **Búsqueda flexible.** Los clientes se encuentran por nombre, apellido, DNI, teléfono o correo electrónico.
- **Lenguaje del comercio.** La interfaz utiliza términos cotidianos, como «Cobrar», «Reponer» y «Pedido al proveedor».
- **Adaptación a dispositivos móviles**, para consultar el stock desde el depósito.
- **Diseño propio**, inspirado en la caja de cartón y el sello de proveedor.

---

## Roles y permisos

El sistema distingue dos perfiles, como en un negocio real: el **dueño** (administrador) y los **empleados**.

| Acción | Dueño | Empleado |
|---|:-:|:-:|
| Vender y consultar el historial | Sí | Sí |
| Cargar y editar clientes | Sí | Sí |
| Gestionar cupones | Sí | Sí |
| Modificar precios y stock | Sí | No |
| Consultar la caja del día | Sí | No |
| Eliminar clientes y productos | Sí | No |
| Crear usuarios y asignar permisos | Sí | No |

Cada persona accede con su propio usuario y contraseña. Si alguien deja de trabajar en el local, el dueño puede bloquear su cuenta desde la pantalla de Usuarios.

---

## Detrás de escena

Esta sección describe la construcción del sistema para quienes deseen conocer los detalles técnicos.

```mermaid
flowchart LR
    A(["Navegador"]) --> B["Pantallas<br/>React"]
    B --> C["Lógica del negocio<br/>Java · Spring Boot"]
    C --> D[("Base de datos<br/>MySQL")]
```

| Tema | Detalle |
|---|---|
| **Backend** | API REST en Java 21 y Spring Boot 4, organizada por capas (controladores, servicios y repositorios) |
| **Frontend** | React 19 con Vite, con la lógica de negocio separada de la presentación |
| **Seguridad** | Autenticación con tokens JWT que vencen a los 30 minutos, contraseñas cifradas con BCrypt y permisos por rol en cada operación |
| **Reglas de negocio** | Control de stock, cupones de un solo uso, precios congelados en cada venta y total calculado siempre en el servidor |
| **Despliegue** | Contenedores Docker orquestados con Docker Compose |
| **Automatización** | Cada cambio en `main` se compila, se verifica que la aplicación arranque, se publica en GHCR y se despliega por SSH en un VPS, con una comprobación final |

Para ejecutarlo en un equipo local, ver la [guía técnica](docs/TECNICO.md), que incluye el manual de uso completo, los atajos de teclado y la referencia de la API.

---

## Próximos pasos

Mejoras previstas: categorías y códigos de barras, medio de pago en cada venta, ventas a «consumidor final» sin cliente y conexión segura mediante HTTPS. La lista completa figura en [`front/TODO.md`](front/TODO.md).

---

<div align="center">

Desarrollado por [**FacuOlivieri**](https://github.com/FacuOlivieri)

</div>
