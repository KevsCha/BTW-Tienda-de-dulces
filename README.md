# Tienda-de-dulces - BTW (Bite The World)
_Proyecto PIM - Acceso a datos DA2D1A._
Proyecto web desarrollado en Java con **Maven**, **JSP / Jakarta EE**, **Hibernate ORM** (mapeo por anotaciones), **MariaDB** y **Apache Tomcat 11**.

---

## 📋 Requisitos previos

Antes de importar el proyecto en tu ordenador, asegúrate de tener instalado:

1. **Java JDK 21** (o JDK 17 como mínimo).
2. **Eclipse IDE for Enterprise Java and Web Developers** (imprescindible la versión *Enterprise / Web* para tener soporte de servidores y JSP).
3. **MariaDB** (local o mediante XAMPP / WAMP / Docker) corriendo en el puerto por defecto `3306`.
4. **Apache Tomcat 11**:
   * Descárgalo desde la [web oficial de Apache Tomcat 11](https://apache.org) en formato **`.zip`** (*Binary Distributions > Core > zip*).
   * **Importante:** Descomprímelo en una ruta local directa de tu disco (por ejemplo, `C:\tomcat11`) y **nunca dentro de OneDrive**, para evitar bloqueos al arrancar.

---

## 🚀 Cómo clonar e importar el proyecto en Eclipse

1. **Clonar el repositorio:**
   * En Eclipse, ve a **File > Import... > Git > Projects from Git > Clone URI**.
   * Pega la URL de este repositorio, selecciona la rama `main` y elige la carpeta local donde guardarlo.
   * En el último paso del asistente, selecciona **Import as general project** y pulsa **Finish**.

2. **Importar el proyecto Maven (`Btw_Tienda_Dulces`):**
   * Ve a **File > Import... > Maven > Existing Maven Projects**.
   * Selecciona la carpeta **`Btw_Tienda_Dulces`** dentro del repositorio que acabas de clonar.
   * Asegúrate de que el `pom.xml` esté marcado y pulsa **Finish**.

3. **Actualizar dependencias y estructura web:**
   * Haz clic derecho sobre el proyecto **`Btw_Tienda_Dulces`** > **Maven > Update Project...** > marca *Force Update of Snapshots/Releases* > **OK**.
   * Verifica que el proyecto tenga el icono del globo terráqueo (*Deployment Descriptor*).

---

## 🗄️ Configuración de Base de Datos (MariaDB + Hibernate)

1. **Arranca tu servidor MariaDB** (puerto `3306`). La base de datos `btw_tienda_dulces` se creará automáticamente al ejecutar el proyecto gracias al parámetro `createDatabaseIfNotExist=true`.
2. **Credenciales locales:** Revisa el archivo `src/main/resources/hibernate.cfg.xml` y asegúrate de que el usuario, contraseña y puerto coincidan con tu instalación local de MariaDB (por defecto: usuario `root` y contraseña vacía).
   * *Nota:* Si modificas tus credenciales locales en `hibernate.cfg.xml` (por ejemplo, si tu usuario tiene contraseña distinta al del resto del equipo), evita subir ese cambio puntual a GitHub para no pisar la configuración común.
3. **Mapeo de entidades:** Las clases del paquete `modelo` se mapean mediante **anotaciones JPA (`jakarta.persistence.*`)** y se registran con `<mapping class="modelo.NombreClase"/>` dentro de `hibernate.cfg.xml`.

---

## ⚙️ Configurar Apache Tomcat 11 en Eclipse
*(Este paso solo se hace una vez en cada ordenador)*

1. Abre la pestaña inferior **Servers** (*Window > Show View > Servers*).
2. Haz clic en **No servers are available. Click this link to create a new server...**.
3. Selecciona **Apache > Tomcat v11.0 Server** y pulsa **Next >**.
4. Pulsa **Browse...** y selecciona la carpeta donde descomprimiste Tomcat (ej. `C:\tomcat11\apache-tomcat-11.0.x`). *(No uses el botón "Download and Install" de Eclipse, ya que da error).*
5. Pulsa **Next >**, pasa **`Btw_Tienda_Dulces`** de la columna izquierda a la derecha (**Add >**) y haz clic en **Finish**.

---

## ▶️ Ejecutar el proyecto

1. Expande `src/main/webapp` dentro del proyecto.
2. Haz clic derecho sobre **`index.jsp`** > **Run As > Run on Server**.
3. Selecciona tu servidor **Tomcat v11.0** y pulsa **Finish**.
4. La web se abrirá automáticamente en: `http://localhost:8080/Btw_Tienda_Dulces/`

---

## 📂 Estructura del proyecto

* `src/main/java/` → Clases Java, entidades anotadas de Hibernate y Servlets (`controlador`, `modelo`, `vista`).
* `src/main/resources/` → Archivo de configuración de conexión y sesión (`hibernate.cfg.xml`).
* `src/main/webapp/` → Páginas `.jsp`, estilos CSS, imágenes y `WEB-INF/web.xml`.
* `pom.xml` → Gestión de dependencias de Maven (Jakarta Servlet/JSP, Hibernate 6, conector MariaDB).

---
---

## ⚠️ Reglas para subir cambios a GitHub

* **Sube únicamente** cambios dentro de `src/` y `pom.xml`.
* **No subas nunca** la carpeta `Servers`, `target/`, ni archivos ocultos de Eclipse (`.project`, `.classpath`, `.settings/`).
