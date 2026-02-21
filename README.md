# Sistema de Inventario

¡Bienvenido/a! Este es un sistema robusto de gestión de inventarios desarrollado en Java, diseñado para optimizar el control de stock y proporcionar visión estratégica a través de un módulo de métricas avanzadas. 

El proyecto fue construido utilizando NetBeans bajo el patrón MVC (Modelo-Vista-Controlador), garantizando un código organizado, escalable y profesional. Orientado a objetos.


## 🚀 Características Principales

* Módulo de Inventario (CRUD): Gestión completa de productos con validación de datos en tiempo real.
* Panel de Métricas y Analítica: Visualización de KPIs como productos más vendidos, niveles de stock crítico y valor total del inventario.
* Interfaz Gráfica (GUI):** Diseñada con Java Swing para una experiencia de usuario fluida.
* 📧 Notificaciones Inteligentes: Integración con SendGrid API para el envío automático de alertas de stock bajo al correo del administrador.
* 📄 Generación de Reportes: Uso de Apache PDFBox para exportar reportes detallados de inventario y análisis de métricas en formato PDF.
* Persistencia de Datos: Implementación mediante SQLite para el almacenamiento seguro.

## 🛠️ Stack Tecnológico

* Lenguaje: Java JDK 18+
* IDE: NetBeans
* Librerías Clave:
    * SendGrid:** Gestión de correos electrónicos transaccionales.
    * Apache PDFBox:** Generación y manipulación de documentos PDF.
    * JavaSwing
* Arquitectura:** Patrón Modelo-Vista-Controlador (MVC). Orientado a objetos.

## 📊 Módulo de Métricas
Este proyecto va más allá de un CRUD básico mediante:

1.  Stock Alert: Algoritmo de detección automática de productos bajo el punto de reorden con aviso vía email.
2.  Inventory Valuation:  Cálculo en tiempo real del valor del activo basado en costo y existencias.
3.  Data Export: Transformación de datos lógicos a documentos físicos (PDF) para toma de decisiones.

## Credenciales de acceso

El sistema incluye dos usuarios preconfigurados:

- Usuario: operador1  
  Clave: 2  
  Rol: Operador

- Usuario: admin  
  Clave: 123456  
  Rol: Administrador

## Librerías incluidas

Se adjunta una carpeta llamada `libs/` que contiene todas las dependencias necesarias para ejecutar el sistema correctamente. Entre ellas se encuentran:

## Instrucciones para incorporar las librerías

1. Abre el proyecto en tu IDE (NetBeans, IntelliJ, etc.).
2. Ve a la configuración del proyecto y selecciona "Añadir librerías externas".
3. Navega hasta la carpeta `libs/` y selecciona todos los archivos `.jar`.
4. Asegúrate de que estén incluidos en el classpath del proyecto.
5. Limpia y compila el proyecto para verificar que no haya errores de dependencia.

## Creditos

Daniela Aponte Estudiante de Ingeniería Informática - UCAB. Desarrolladora de Software | AI Implementer

☕ Apoyo y Colaboraciones
Si este proyecto te resulta útil o deseas apoyar mi formación académica, puedes dejar una colaboración voluntaria.
 ¡Tu apoyo me motiva a seguir creando código de calidad!

Binance: danielaapontecws@gmail.com