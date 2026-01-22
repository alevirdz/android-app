# App1 – Android (Jetpack Compose)

Aplicación Android modular, orientada a consumo de API REST (PHP), usando
Jetpack Compose + MVVM.

## Estructura del proyecto

com.project.app1
├── core/                  # Infraestructura base
│   ├── network/           # Retrofit, interceptores, DTOs
│   ├── session/           # Manejo de sesión, token, SharedPreferences
│   └── config/            # Constantes, URLs, configuración global
│
├── data/                  # Capa de datos
│   ├── auth/              # AuthApi, AuthRepository
│   └── models/            # User, LoginRequest, LoginResponse
│
├── ui/                    # Capa de presentación
│   ├── auth/              # Pantallas y ViewModels de autenticación
│   ├── dashboard/         # Pantallas principales post-login
│   ├── navigation/        # Navegación central (NavHost, rutas)
│   │   └── AppNav.kt
│   ├── components/        # Componentes UI reutilizables
│   └── theme/             # Colores, tipografías y tema Material
│
└── MainActivity.kt        # Entry point de la aplicación

## Arquitectura
- MVVM
- UI desacoplada de red
- Navegación centralizada
- Estructura escalable por módulos

## Próximo paso
Implementar Login:
- LoginScreen
- LoginViewModel
- AuthApi con Retrofit
- Navegación Login → Dashboard
