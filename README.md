# Počasí

Zápočtový projekt AK7MT. Aplikace ukazuje aktuální počasí a předpověď na 5 dní pro pár měst nebo pro aktuální polohu.

<img src="docs/screenshot-list.png" alt="Seznam" width="250"> <img src="docs/screenshot-detail.png" alt="Detail" width="250">

## Funkce

- seznam měst (Zlín, Praha, Brno, Ostrava, Olomouc)
- počasí podle aktuální polohy
- aktuální teplota, vítr a popis počasí
- předpověď na 5 dní (min/max)
- načítání a chybová hláška s Try again

## Technologie

- Kotlin, Jetpack Compose
- ViewModel + StateFlow
- Navigation Compose
- Retrofit + kotlinx.serialization
- Play Services Location
- API: [Open-Meteo](https://open-meteo.com/) (API klíč není potřeba)

## Spuštění

1. `git clone https://github.com/AdamDevv/MobilniAplikace_AdamProkop_Pocasi.git`
2. Otevřít v Android Studiu, počkat na Gradle Sync
3. Run
