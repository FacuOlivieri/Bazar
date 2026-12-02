<div align="center">

# 📦 BAZAR

### El mostrador, el stock y la caja del bazar de barrio, en una sola pantalla

*Guía técnica y manual completo* · [← Volver al README](../README.md)

[![Bazar CD](https://github.com/FacuOlivieri/Bazar/actions/workflows/deploy.yml/badge.svg)](https://github.com/FacuOlivieri/Bazar/actions/workflows/deploy.yml)

![Java](https://img.shields.io/badge/Java-21-1d1a17?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-19-20232A?style=for-the-badge&logo=react&logoColor=61DAFB)
![Vite](https://img.shields.io/badge/Vite-8-646CFF?style=for-the-badge&logo=vite&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)

[🚀 Arrancar](#-arranque-rápido) · [📖 Manual](#-manual-de-uso) · [⌨️ Atajos](#️-atajos-de-teclado) · [🔌 API](#-api-rest) · [🛠️ Desarrollo](#️-desarrollo-local) · [🆘 Ayuda](#-problemas-frecuentes)

</div>

---

## ✨ ¿Qué es?

**Bazar** es un sistema de gestión interna para un bazar de barrio: cientos de artículos chicos y variados, un mostrador con un cliente esperando y la necesidad de saber qué reponer.

| | Pantalla | Para qué sirve |
|:-:|---|---|
| 🛒 | **Mostrador** | Buscar, armar el ticket, aplicar un cupón y cobrar |
| 📦 | **Productos y stock** | Catálogo, precios y pedido al proveedor por marca |
| 👥 | **Clientes** | La libreta de clientes: DNI, teléfono, email y dirección |
| 🎟️ | **Cupones** | Descuentos porcentuales de un solo uso |
| 🧾 | **Ventas** | Historial con filtros por cliente y fecha |
| 🔐 | **Administración** | Usuarios, roles y permisos |

---

## 🚀 Arranque rápido

**Necesitás:** [Docker Desktop](https://www.docker.com/products/docker-desktop/) encendido y **Java 21**.

**1. Cloná el repositorio**

```bash
git clone https://github.com/FacuOlivieri/Bazar.git
cd Bazar
```

**2. Creá un archivo `.env`** en la raíz, al lado de `docker-compose.yml`:

```env
DB_PASSWORD=elegi-una-clave-para-mysql
PRIVATE_SEC_KEY=una-cadena-larga-y-aleatoria-para-firmar-tokens
ADMIN_PASSWORD=la-clave-del-usuario-admin
```

> [!IMPORTANT]
> Completá las tres variables antes del primer arranque. El `.env` ya está ignorado por git: no lo subas.

**3. Compilá el back y levantá todo**

```bash
cd BazarV1
sh mvnw package          # Windows (PowerShell): .\mvnw.cmd package
cd ..
docker compose up -d --build
```

**4. Entrá a <http://localhost>** con el usuario `admin` y la contraseña que pusiste en `ADMIN_PASSWORD`. 🎉

El primer arranque tarda un poco más: MySQL se inicializa antes de que suba el back.

Para apagar: `docker compose down` (los datos quedan guardados).

---

## 📖 Manual de uso

### 🏁 La primera vez

El sistema arranca vacío, con el usuario `admin` y los roles `ADMIN` y `EMPLEADO`. Antes de la primera venta:

1. **Cargá productos** en *Productos* (`F3`).
2. **Cargá al menos un cliente** en *Clientes* (`F4`). Toda venta necesita uno.
3. **Creá los usuarios del local** en *Usuarios*, cada uno con su rol.

### 🔑 Ingresar

Escribí usuario y contraseña. La sesión dura **30 minutos**; al vencer, volvés al login con el aviso «Tu sesión venció».

¿Olvidaste la contraseña? Pedile a un administrador que te asigne una nueva.

### 🛒 Mostrador: cobrar una venta

El mostrador es la pantalla principal (`F1`).

| Paso | Qué hacés |
|:-:|---|
| **1** | Apretá `F2` y buscá por **nombre o marca** |
| **2** | Tocá **Agregar**. Con `+` y `−` ajustás la cantidad |
| **3** | Elegí el **cliente** escribiendo nombre, apellido o DNI |
| **4** | *(Opcional)* Escribí el código del **cupón** y tocá **Aplicar** |
| **5** | Apretá `F12` o el botón **COBRAR** |

Al cobrar, el sistema descuenta el stock, marca el cupón como usado y deja el ticket listo para la próxima venta.

- No podés agregar más unidades de las que hay en stock.
- El total final lo calcula el servidor.
- Los administradores ven al costado la **caja del día**: cantidad de ventas y recaudación.

### 📦 Productos y stock

Cada producto tiene nombre, marca, precio y stock. Los sellos avisan qué pasa:

| Sello | Significa |
|---|---|
| 🟥 **REPONER** | Quedan menos de 5 unidades |
| ⛔ **SIN STOCK** | No queda ninguna |

- La pestaña **Stock bajo** muestra solo lo que falta.
- El panel **Pedido al proveedor** agrupa esos productos por marca.
- Cuando llega la mercadería, un administrador toca **Editar** y actualiza el stock.
- Un producto que ya figura en una venta no se puede borrar.

### 👥 Clientes

Con **Nuevo cliente** cargás nombre, apellido, DNI, teléfono, email y dirección. El DNI no se puede repetir y el teléfono guarda solo números (con `+` opcional adelante).

Podés buscar por nombre, DNI, teléfono o email. Un cliente con ventas registradas no se puede borrar.

### 🎟️ Cupones

Un cupón es un **código** más un **porcentaje de descuento** (mayor a 0 y hasta 100).

1. Tocá **Nuevo cupón** (`F6` para llegar a la pantalla).
2. Escribí el código: se guarda en mayúsculas y sin espacios (`dia del padre` → `DIADELPADRE`).
3. Dictáselo al cliente. Sirve **una sola vez**.

Las pestañas separan **Disponibles**, **Usados** y **Todos**. Un cupón asociado a una venta no se puede borrar.

### 🧾 Ventas

En `F7` está el historial, de la más nueva a la más vieja.

- Filtrá por **cliente**, por **fechas** o por ambos.
- El botón **Hoy** muestra las ventas del día.
- **Ver** abre el ticket: productos, precios al momento de la venta, cupón y total.

Cambiar el precio de un producto **no modifica** las ventas anteriores.

### 🔐 Administración *(solo ADMIN)*

- **Usuarios:** alta, baja y edición. Contraseña de 8 caracteres como mínimo. Podés habilitar, bloquear o vencer una cuenta. No podés borrar tu propio usuario.
- **Roles:** agrupan permisos. No se borra un rol asignado a alguien.
- **Permisos:** no se borra un permiso en uso.

Los cambios de roles se aplican la próxima vez que el usuario inicia sesión.

---

## ⌨️ Atajos de teclado

| Tecla | Acción | Dónde |
|:-:|---|---|
| `F1` | Ir al Mostrador | Todo el sistema |
| `F2` | Buscar producto | Mostrador |
| `F3` | Ir a Productos | Todo el sistema |
| `F4` | Ir a Clientes | Todo el sistema |
| `F6` | Ir a Cupones | Todo el sistema |
| `F7` | Ir a Ventas | Todo el sistema |
| `F12` | **Cobrar** | Mostrador |

> `F5` queda libre porque recarga la página.

---

## 🧑‍💼 ¿Quién puede hacer qué?

| Acción | ADMIN | EMPLEADO |
|---|:-:|:-:|
| Vender y ver el historial | ✅ | ✅ |
| Ver productos | ✅ | ✅ |
| Crear, editar y borrar productos | ✅ | ❌ |
| Crear y editar clientes | ✅ | ✅ |
| Borrar clientes | ✅ | ❌ |
| Gestionar cupones | ✅ | ✅ |
| Ver la caja del día | ✅ | ❌ |
| Corregir o anular ventas *(solo por API)* | ✅ | ❌ |
| Usuarios, roles y permisos | ✅ | ❌ |

> [!NOTE]
> El acceso se decide por **rol** (`ADMIN` o `EMPLEADO`). Los permisos se pueden cargar, pero todavía no restringen nada. Un rol con otro nombre solo puede usar Cupones.

---

## 🏗️ Arquitectura

```mermaid
flowchart LR
    U([🧑 Navegador]) -->|":80"| N["⚛️ frontend<br/>nginx + React"]
    N -->|"/api · /auth"| B["☕ backend<br/>Spring Boot :8080"]
    B -->|JPA| D[("🐬 bazar_db<br/>MySQL 8")]
```

- **Autenticación:** JWT sin estado, firmado con HMAC256. Contraseñas con BCrypt.
- **Back por capas:** `Controller → Service → Repository`, con DTOs y un `Mapper`.
- **Front por capas:** `api/` (HTTP), `domain/` (lógica pura), `hooks/` (estado), `components/` y `pages/` (vista).

```
Bazar/
├── BazarV1/              ☕ API REST (Java + Spring Boot)
├── front/                ⚛️ Interfaz (React + Vite)
├── .github/workflows/    🤖 CI/CD
└── docker-compose.yml    🐳 Los tres servicios
```

El diseño visual, «La caja de proveedor», está documentado en [`front/DESIGN.md`](../front/DESIGN.md).

---

## 🔌 API REST

Primero pedí un token:

```bash
curl -X POST http://localhost/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"TU_CLAVE"}'
```

Después mandalo en cada pedido: `Authorization: Bearer <token>`.

<details>
<summary><b>📚 Ver todos los endpoints</b></summary>

<br>

Los recursos `products`, `clients`, `sales`, `coupons`, `users`, `roles` y `permissions` comparten esta forma, bajo `/api/v1/{recurso}`:

| Método | Ruta | Acción |
|---|---|---|
| `GET` | `/api/v1/{recurso}` | Listar |
| `GET` | `/api/v1/{recurso}/{id}` | Ver uno |
| `POST` | `/api/v1/{recurso}/create` | Crear |
| `PUT` | `/api/v1/{recurso}/{id}` | Editar |
| `DELETE` | `/api/v1/{recurso}/{id}` | Borrar |

Además:

| Método | Ruta | Acción |
|---|---|---|
| `POST` | `/auth/login` | Iniciar sesión |
| `GET` | `/api/v1/products/low_stock` | Productos con menos de 5 unidades |
| `GET` | `/api/v1/products/specificSale/{idVenta}` | Productos de una venta |
| `GET` | `/api/v1/sales/summary/{AAAA-MM-DD}` | Cantidad y recaudación del día |
| `GET` | `/api/v1/coupons/unused` | Cupones disponibles |

Ejemplo de venta (`POST /api/v1/sales/create`); el cupón es opcional:

```json
{
  "date": "2026-12-01",
  "client": { "idClientDTO": 1 },
  "products": [{ "id": 3, "quantity": 2 }],
  "coupon": { "identifier": "DIADELPADRE" }
}
```

</details>

---

## 🛠️ Desarrollo local

**Necesitás:** Java 21, Node 22 y un MySQL corriendo (por ejemplo, el de XAMPP).

**Back** → `http://localhost:8080` (Git Bash, Linux o macOS):

```bash
cd BazarV1
export DB_URL="jdbc:mysql://localhost:3306/bazarV1?createDatabaseIfNotExist=true"
export DB_USER=root
export DB_PASSWORD=                      # vacío si tu root no tiene clave
export USER_SEC=BAZAR-SEC
export PRIVATE_SEC_KEY=clave-larga-de-desarrollo
sh mvnw spring-boot:run
```

**Front** → `http://localhost:5173`:

```bash
cd front
npm install
npm run dev
```

Vite reenvía `/api` y `/auth` al back. Si corre en otra dirección: `BACKEND_URL=http://otra-url:8080 npm run dev`.

**Tests** (usan H2 en memoria, no necesitan MySQL):

```bash
cd BazarV1 && sh mvnw test
```

### ⚙️ Variables de entorno

| Variable | Para qué | Por defecto |
|---|---|---|
| `DB_URL`, `DB_USER`, `DB_PASSWORD` | Conexión a MySQL | — |
| `PRIVATE_SEC_KEY` | Firma de los tokens | — |
| `USER_SEC` | Emisor de los tokens | — |
| `ADMIN_USERNAME` | Usuario inicial | `admin` |
| `ADMIN_PASSWORD` | Clave inicial | `admin` |

> [!WARNING]
> El usuario inicial se crea **solo si la base no tiene usuarios**. Fuera de Docker, definí `ADMIN_PASSWORD` antes del primer arranque o va a quedar `admin` / `admin`.

Con Docker Compose solo definís las tres del `.env`; el resto ya viene en `docker-compose.yml` y el usuario inicial es `admin`.

---

## 🤖 Despliegue continuo

Cada push a `main` ejecuta [`deploy.yml`](../.github/workflows/deploy.yml):

```mermaid
flowchart LR
    A["🧪 Compilar<br/>y testear"] --> B["🐳 Publicar imágenes<br/>en GHCR"] --> C["🚀 Deploy por SSH<br/>al VPS"] --> D["💓 Comprobar<br/>que responde"]
```

Para usarlo en tu propio servidor:

- **En el VPS:** Docker con Compose, `curl` y la carpeta `/opt/bazar` con su `.env`.
- **En GitHub (Secrets):** `VPS_HOST`, `VPS_PORT`, `VPS_USER`, `VPS_SSH_KEY` y `VPS_KNOWN_HOSTS`.
- **En `docker-compose.yml`:** cambiá `ghcr.io/facuolivieri` por tu usuario.

---

## 🆘 Problemas frecuentes

| Síntoma | Solución |
|---|---|
| El puerto 80 está ocupado | Apagá Apache (XAMPP) u otro servidor web |
| El build falla al copiar `BazarV1.jar` | Falta compilar: `sh mvnw package` dentro de `BazarV1` |
| Error 502 apenas arranca | El back todavía está subiendo. Mirá `docker compose logs -f backend` |
| La clave del `.env` no funciona | `ADMIN_PASSWORD` y `DB_PASSWORD` se aplican solo en el primer arranque |
| «Tu sesión venció» | Es normal a los 30 minutos: volvé a entrar |

> [!CAUTION]
> `docker compose down -v` borra el volumen de la base: **se pierden todos los datos**. Usalo solo si querés empezar de cero.

---

## 🧭 Limitaciones conocidas

- La configuración incluida sirve por **HTTP**. Antes de exponerlo a internet, poné HTTPS delante.
- Anular o corregir una venta por API **no ajusta el stock**, y anularla no libera su cupón.
- Los errores de negocio responden `500`, así que la interfaz puede mostrar un mensaje genérico.
- Cualquier usuario con sesión puede gestionar cupones.

La lista completa de pendientes está en [`front/TODO.md`](../front/TODO.md).

---

<div align="center">

Hecho con ☕ y 📦 por [**FacuOlivieri**](https://github.com/FacuOlivieri)

</div>
