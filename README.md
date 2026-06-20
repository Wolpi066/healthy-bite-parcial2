# HealthyBite - Registro Nutricional Inteligente

App Android para registrar los alimentos que consumis durante el dia, calcular su
impacto calorico (con recargo del 10% si el alimento es procesado) y llevar un
historial con el total acumulado del dia.

Segundo examen de Desarrollo de Aplicaciones Android con Kotlin.

## Video de demostracion

> Link al video mostrando el funcionamiento de la app: **https://drive.google.com/file/d/1uoFASri1IbXPZgwJqfofqhbebqGQovl8/view?usp=sharing**

## Pantallas

1. **Registro (MainActivity):** saluda al usuario por su nombre (guardado en
   SharedPreferences) y permite cargar un alimento: nombre, calorias base,
   categoria (Spinner: Desayuno, Almuerzo, Cena, Snack) y un check de "procesado".
   Arriba se ve el medidor del dia (barra de progreso) con un cartel que avisa si
   vas bien, estas cerca del limite o te pasaste del objetivo (2000 kcal).
2. **Calculo y Confirmacion (CalculationActivity):** muestra el desglose del
   alimento y el total de calorias ya calculado. Si supera las 500 kcal el total
   se pinta de rojo. El boton Confirmar lo guarda en el diario.
3. **Mi Diario (DiaryActivity):** RecyclerView con todos los alimentos cargados
   en la sesion, el medidor del dia y un boton flotante (+) para cargar otro.

Las pantallas tienen toolbar con titulo y flecha para volver, asi siempre se sabe
donde uno esta parado.

## Arquitectura

El proyecto sigue el patron **MVVM**:

```
com.example.healthybite/
├── model/        FoodItem (Parcelable)
├── data/         NutritionRepository (SharedPreferences + lista de la sesion)
├── viewmodel/    RegisterViewModel, CalculationViewModel, DiaryViewModel (LiveData)
├── ui/           FoodAdapter (RecyclerView + View Binding)
└── *Activity     las 3 pantallas
```

La logica de calculo y el manejo de la lista viven en los ViewModels y se exponen
con LiveData. La persistencia (nombre del usuario y total acumulado) la maneja un
Repository por separado.

## Requisitos cumplidos

- [x] **MVVM con ViewModel + LiveData**
- [x] **RecyclerView** con celda personalizada (`item_food.xml`)
- [x] **View Binding** en las 3 Activities y en el ViewHolder del adapter
- [x] **SharedPreferences:** saludo con el nombre guardado + total acumulado persistido
- [x] **Validacion estricta:** si las calorias son 0 o negativas no avanza y marca error

### Extras

- [x] **Repository** para manejar las SharedPreferences
- [x] **Parcelable** para pasar el objeto FoodItem entre pantallas
- [x] **UI dinamica:** el total se pone rojo si pasa las 500 kcal
- [x] **Validacion** de que el nombre no este vacio

### Detalles de UX/UI

- Medidor de calorias del dia con barra de progreso y cartel verde / naranja / rojo
  segun cuanto llevamos respecto al objetivo (2000 kcal).
- Toolbar con titulo y flecha de volver en cada pantalla.
- Formulario con tarjetas (MaterialCardView) y campos con TextInputLayout.
- Boton flotante (+) en el diario para cargar otro alimento.

## Como correr

1. Abrir el proyecto en Android Studio.
2. Esperar a que sincronice Gradle.
3. Correr en un emulador o dispositivo (minSdk 24).

La primera vez la app pide tu nombre y lo guarda; en los siguientes inicios te
saluda directamente.

## Tecnologias

Kotlin, Android SDK, AndroidX Lifecycle (ViewModel +
LiveData), RecyclerView, Material Components, View Binding.
