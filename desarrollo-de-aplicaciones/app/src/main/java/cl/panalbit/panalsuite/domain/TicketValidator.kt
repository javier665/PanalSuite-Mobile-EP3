package cl.panalbit.panalsuite.domain
object TicketValidator {
    fun isTitleValid(title: String) = title.trim().length >= 5
    fun isDescriptionValid(description: String) = description.trim().length >= 10
    fun isValid(title: String, description: String) = isTitleValid(title) && isDescriptionValid(description)
}
