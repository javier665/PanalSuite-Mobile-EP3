package cl.panalbit.panalsuite.model

enum class Role(val label: String) {
    REQUESTER("Solicitante"),
    OPERATOR("Resolutor"),
    SUPERVISOR("Supervisor")
}

enum class Status(val label: String) {
    NEW("Nueva"),
    IN_PROGRESS("En curso"),
    RESOLVED("Resuelta")
}

data class Ticket(
    val id: Long,
    val code: String,
    val title: String,
    val description: String,
    val category: String,
    val priority: String,
    val status: Status,
    val branch: String,
    val assignee: String?,
    val created: String,
    val trace: List<String> = emptyList()
)

data class User(
    val id: Long,
    val name: String,
    val role: String,
    val email: String
)

data class Weather(
    val temperature: Double,
    val apparentTemperature: Double,
    val windSpeed: Double
)
