# 💍 Middle-Earth POO Exercise
Este proyecto es una implementación en Java Vanilla de los personajes de la mitología de El Señor de los Anillos, diseñado para demostrar el dominio de los pilares de la Programación Orientada a Objetos (POO).

## 🚀 Características del Proyecto
El sistema modela diversas razas de la Tierra Media utilizando una estructura jerárquica robusta:

* **Superclase Abstracta**: Utilización de la clase Character como molde maestro para todos los seres.

* **Herencia**: 5 clases especializadas (Men, Elf, Dwarf, Ainur, Creature) que extienden de la superclase.

* **Polimorfismo**: Implementación del método introduction() que se comporta de forma distinta según la raza del personaje.

* **Encapsulamiento**: Todos los atributos están definidos como private, con acceso controlado mediante métodos Getters y Setters.

## 🛠️ Estructura de Clases
Siguiendo el diseño UML del proyecto, la jerarquía se organiza de la siguiente manera:

* **Character (Abstract)**: Contiene atributos comunes como name, title, weapon, etc.

* **Men**: Añade atributos específicos como kingdom y lineage.

* **Elf**: Incluye características únicas como linaje y habilidades especiales.

* **Dwarf**: Define la pertenencia a las distintas Casas de los Enanos.

* **Ainur**: Modela seres angelicales (Maia/Vala) y su estado de corrupción.

* **Creature**: Gestiona orcos y otras criaturas con atributos de hábitat y tipo.

## 💻 Ejemplo de Código: Polimorfismo
En este proyecto, el polimorfismo permite que cada raza se presente con sus detalles únicos invocando el mismo método:


Ejemplo en la clase Men

@Override
public String introduction() {

String firstPart = super.introduction();

return firstPart + " of the " + getLineage() + " and from " + getKingdom();
}
## 📦 Instalación y Ejecución
Clona el repositorio:

Bash
git clone https://github.com/FacundoGa01/Lord-Of-The-Rings-Java.git

Abre el proyecto en tu IDE favorito (ej. IntelliJ IDEA).

Ejecuta la clase Main.java para ver la salida por consola de los 15 personajes inicializados.