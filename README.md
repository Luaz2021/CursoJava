# ☕ Curso Java: Laboratorio Integral de Fundamentos y Algoritmos

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Programas](https://img.shields.io/badge/Programas-60%2B-blue?style=for-the-badge)](src/)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)

> Repositorio de prácticas, ejercicios algorítmicos y simuladores de lógica de negocio desarrollados durante mi formación intensiva en Java. Cubre desde manipulación de tipos primitivos hasta matrices bidimensionales, recursividad y sistemas de gestión de consola.

---

## 📚 Mapa de Módulos y Programas

### 1. 🔡 Manejo Avanzado de Cadenas (\String\)
Tratamiento de inmutabilidad, indexación y procesamiento de texto:
- \Cadenas.java\: Creación y pool de strings en la JVM.
- \IndicesCadena.java\: Acceso a caracteres por índice (\charAt\).
- \InmutabilidadCadenas.java\: Demostración de asignación de nuevos bloques de memoria.
- \MetodosDeCadenas.java\: Operaciones comunes (\length\, \	oUpperCase\, \	rim\, etc.).
- \BuscarSubcadenas.java\ & \ManejoSubCadenas.java\: Búsqueda y slicing (\indexOf\, \substring\).
- \RemplazarSubcadenas.java\: Sustitución de caracteres y secuencias (\eplace\).
- \ComparacionCadenas.java\: Comparación por referencia (\==\) vs por contenido (\equals()\).
- \FormatodeCadenas.java\: Formateo de plantillas con \String.format()\.
- \RetoGeneradorEmail.java\: Normalización de nombres para creación automática de correos corporativos.

---

### 2. 🔢 Operadores, Entrada de Datos y Expresiones
Lectura desde consola y lógica booleana:
- \LeerTiposDatos.java\ & \ManejoConsola.java\: Lectura de tipos con \Scanner\.
- \OperadoresAritmeticos.java\, \OperadoresUnarios.java\: Operaciones matemáticas estándar y prefijos/postfijos.
- \OperadoresComparacion.java\, \OperadoresLogicos.java\: Tablas de verdad, operadores de cortocircuito (\&&\, \||\).
- \OperadorTernario.java\: Expresiones condicionales compactas (\condition ? true : false\).
- \RangoVariable.java\, \ValorDentroRango.java\, \ValorPositivo.java\: Validadores numéricos.

---

### 3. 🔄 Estructuras de Control y Bucles
Control de flujo, bifurcaciones e iteraciones:
- \SentenciasDecision.java\: Bifurcaciones básicas \if / else if / else\.
- \DiaSemana.java\, \EstaciondelAno.java\: Estructuras de selección múltiple (\switch\).
- \Mayor2numeros.java\: Algoritmo de comparación directa.
- \CicloWhile.java\, \CicloDoWhile.java\, \CicloFor.java\: Estructuras iterativas fundamentales.
- \PalabraBreakContinue.java\: Control de saltos de ejecución en bucles.
- \AcumuladorSuma.java\: Patrón de acumulación en bucle.
- \NumerosParesCicloFor.java\, \NumerosImparesDoWhile.java\, \NumerosInversos.java\, \ImprimirnumeroPares1al20.java\.

---

### 4. 🧩 Funciones y Recursividad
Modularización y algoritmos recursivos:
- \FuncionesJava.java\: Definición, parámetros y retorno de funciones estáticas.
- \FuncionSumar.java\: Funciones aritméticas reutilizables.
- \FuncionEsParoNo.java\: Predicados booleanos.
- \FuncionesRecursivas.java\: Casos base y llamadas autorreferenciales en la pila de ejecución.

---

### 5. 📊 Arreglos y Matrices
Manipulación de estructuras de memoria unidimensionales y bidimensionales:
- \Arreglos.java\: Inicialización, recorrido e indexación de arrays.
- \MatricesJava.java\: Matrices N x M y recorridos anidados.
- \SumaDiagonalMatriz.java\: Algoritmo para sumar la diagonal principal de una matriz cuadrada.
- \DibujarRectangulo.java\: Renderizado de figuras geométricas mediante bucles anidados en consola.

---

### 6. 💼 Simuladores de Negocio y Sistemas de Consola
Mini-aplicaciones interactivas con menús y lógica de dominio:
- \CajeroAutomatico.java\: Retiro, depósito y consulta de saldo con validaciones.
- \CalculadoraSimple.java\: Operaciones aritméticas interactivas.
- \SistemaBancario.java\: Modelado de cuentas y operaciones básicas.
- \SistemaAdministracionCuentas.java\: Gestión y control de cuentas de usuario.
- \SistemaPrestamoLibros.java\: Lógica de biblioteca y préstamo de ejemplares.
- \SistemadeAutenticacion.java\ & \ValidaciondePasword.java\: Verificación de credenciales y seguridad de contraseñas.
- \SistemadeEnvios.java\: Cálculo de tarifas de paquetería según destino y peso.
- \SitemaEmpleados.java\: Registro de nómina y datos laborales.
- \SistemaDescuentoVip.java\ & \TiendaenLinea.java\: Carrito de compras y cálculo de descuentos por fidelidad.
- \TicketVenta.java\: Cálculo de subtotal, impuestos (IVA) y total con desglose.
- \ReservaHotel.java\: Simulación de reservas hoteleras por noches y tarifas.
- \AplicacionSaludyFitness.java\: Registro de pasos, calorías y metas diarias.
- \JuegodeAdivinanzas.java\: Juego interactivo con generación de números aleatorios (\NumerosAleatorios.java\).
- \GeneradorID.java\: Algoritmo para generación de identificadores únicos aleatorios.

---

## 🚀 Compilación y Ejecución (CLI)

Todos los programas se pueden compilar y ejecutar de forma independiente:

\\\ash
# Ejemplo: Compilar y ejecutar Cajero Automático
javac -d bin src/CajeroAutomatico.java
java -cp bin CajeroAutomatico

# Ejemplo: Compilar y ejecutar Suma Diagonal de Matriz
javac -d bin src/SumaDiagonalMatriz.java
java -cp bin SumaDiagonalMatriz
\\\

---

## 👨‍💻 Autor
Desarrollado por **[Saúl Alexander Martínez (Luaz)](https://github.com/Luaz2021)** — Estudiante de DAM en la Universidad Europea.