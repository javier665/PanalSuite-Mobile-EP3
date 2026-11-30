package cl.panalbit.panalsuite.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.preferencesDataStore
import cl.panalbit.panalsuite.model.Ticket
import cl.panalbit.panalsuite.model.Status
import org.json.JSONArray
import org.json.JSONObject
import kotlinx.coroutines.flow.firstOrNull
private val Context.prefs by preferencesDataStore("panal_suite")

class PanalRepository(private val context: Context) {
    private val key = stringPreferencesKey("tickets")

    suspend fun saveLocal(tickets: List<Ticket>) {
        val array = JSONArray()
        tickets.forEach { t ->
            array.put(JSONObject().apply {
                put("id", t.id); put("code", t.code); put("title", t.title)
                put("description", t.description); put("category", t.category)
                put("priority", t.priority); put("status", t.status.name)
                put("branch", t.branch); put("assignee", t.assignee ?: "")
                put("created", t.created); put("trace", JSONArray(t.trace))
            })
        }
        context.prefs.edit { it[key] = array.toString() }
    }

    suspend fun loadLocal(): List<Ticket> {
        val raw = context.prefs.data.map { it[key] }.firstOrNull() ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            (0 until array.length()).map { i ->
                val o = array.getJSONObject(i)
                val tr = o.optJSONArray("trace") ?: JSONArray()
                Ticket(
                    o.optLong("id"), o.optString("code"), o.optString("title"),
                    o.optString("description"), o.optString("category"), o.optString("priority"),
                    Status.valueOf(o.optString("status", "NEW")), o.optString("branch"),
                    o.optString("assignee").ifBlank { null }, o.optString("created"),
                    (0 until tr.length()).map { tr.getString(it) }
                )
            }
        }.getOrDefault(emptyList())
    }
}
