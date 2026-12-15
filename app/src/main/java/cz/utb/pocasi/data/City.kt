package cz.utb.pocasi.data

data class City(val name: String, val latitude: Double, val longitude: Double)

val cities = listOf(
    City("Zlín", 49.2265, 17.6707),
    City("Praha", 50.0755, 14.4378),
    City("Brno", 49.1951, 16.6068),
    City("Ostrava", 49.8209, 18.2625),
    City("Olomouc", 49.5938, 17.2509),
)
