Aplicación para gestion de Docentes y Materias.

Librerias

Lombok.

1. descargue la libreria de Lombok de https://projectlombok.org/download
2. Configure el archivo en la opcion:
    - File>Project Structure

    En este modulo seleccionar Libraries y adicionar el archivo lombok.jar descargado.
    Ver imagen (c1_AsociarLombok.png)

3. Configure el archivo para ejecución;
    - File>Project Structure

    En este modulo seleccionar Modulos y adicionar el archivo lombok.jar descargado.
    Ver imagen (c2_AsociarLombok.png)

H2
Motor de base datos que funciona en memoria.

1. descargue la libreria de h2 de https://www.h2database.com/html/download.html
Siga los pasos de la anterior libreria.


ESTRUCTURA DE LA APLICACION

1. Se definen los DTO de Materia y Docente.
2. Tenemos las clases de gestion
3. Se define almancenamiento en el archivo binario,
4. Se construye el almacenamiento en Base de datos de la informacion almacenada.


Funcionalidades,

Desde la consola se lee la información del docente y se guarda en una lista y se persiste en un archivo plano.
Al iniciar la aplicación se verifica si el archivo de docentes tiene información para cargarlo el el objeto.

En esta rama tenemos el almacenamiento en BD y en archivo Binario.

