package cl.panalbit.panalsuite.data

import cl.panalbit.panalsuite.model.Ticket
import cl.panalbit.panalsuite.model.User
import cl.panalbit.panalsuite.model.Weather
import retrofit2.http.*

data class TicketDto(
    val id: Long? = null,
    val title: String,
    val description: String,
    val category: String,
    val priority: String,
    val status: String = "NEW",
    val branch: String,
    val assignee: String? = null
)
data class UserDto(val id: Long? = null, val name: String, val role: String, val email: String)
data class WeatherResponse(val current_weather: CurrentWeather?)
data class CurrentWeather(val temperature: Double, val windspeed: Double, val winddirection: Double = 0.0)

interface SolicitudesApi {
    @GET("api/solicitudes") suspend fun getAll(): List<TicketDto>
    @GET("api/solicitudes/{id}") suspend fun get(@Path("id") id: Long): TicketDto
    @POST("api/solicitudes") suspend fun create(@Body body: TicketDto): TicketDto
    @PUT("api/solicitudes/{id}") suspend fun update(@Path("id") id: Long, @Body body: TicketDto): TicketDto
    @DELETE("api/solicitudes/{id}") suspend fun delete(@Path("id") id: Long)
}
interface UsuariosApi {
    @GET("api/usuarios") suspend fun getAll(): List<UserDto>
}
interface WeatherApi {
    @GET("v1/forecast") suspend fun current(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current_weather") currentWeather: Boolean = true
    ): WeatherResponse
}

object ApiFactory {
    private fun retrofit(baseUrl: String): retrofit2.Retrofit {
        val client = okhttp3.OkHttpClient.Builder()
            .addInterceptor(okhttp3.logging.HttpLoggingInterceptor().apply {
                level = okhttp3.logging.HttpLoggingInterceptor.Level.BASIC
            }).build()
        return retrofit2.Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()
    }
    val solicitudes: SolicitudesApi = retrofit(cl.panalbit.panalsuite.BuildConfig.SOLICITUDES_BASE_URL).create(SolicitudesApi::class.java)
    val usuarios: UsuariosApi = retrofit(cl.panalbit.panalsuite.BuildConfig.USUARIOS_BASE_URL).create(UsuariosApi::class.java)
    val weather: WeatherApi = retrofit("https://api.open-meteo.com/").create(WeatherApi::class.java)
}

fun TicketDto.toDomain(): Ticket = Ticket(
    id = id ?: 0L,
    code = if (id == null) "NUEVA" else "PS-${1000 + id}",
    title = title, description = description, category = category, priority = priority,
    status = runCatching { cl.panalbit.panalsuite.model.Status.valueOf(status) }.getOrDefault(cl.panalbit.panalsuite.model.Status.NEW),
    branch = branch, assignee = assignee, created = "Sincronizada",
    trace = listOf("Dato recibido desde microservicio")
)
fun UserDto.toDomain() = User(id ?: 0L, name, role, email)
