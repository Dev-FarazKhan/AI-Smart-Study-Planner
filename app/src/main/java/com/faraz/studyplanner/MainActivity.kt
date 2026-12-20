package com.faraz.studyplanner

import android.os.Bundle
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.json.JSONArray
import org.json.JSONObject

data class Session(val subject: String, val minutes: Int, val done: Boolean = false)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val prefs = getSharedPreferences("planner", MODE_PRIVATE)
  setContent {
   MaterialTheme {
    var sessions by remember { mutableStateOf(runCatching {
     val a = JSONArray(prefs.getString("sessions", "[]"))
     List(a.length()) { i -> a.getJSONObject(i).let { Session(it.getString("subject"), it.getInt("minutes"), it.getBoolean("done")) } }
    }.getOrDefault(emptyList())) }
    var draft by remember { mutableStateOf(emptyList<Session>()) }
    var screen by remember { mutableStateOf("Home") }
    var subjects by remember { mutableStateOf("") }
    var exam by remember { mutableStateOf("") }
    var hours by remember { mutableStateOf("3") }
    var message by remember { mutableStateOf("") }
    fun save(value: List<Session>) {
     sessions = value
     val a = JSONArray()
     value.forEach { a.put(JSONObject().put("subject", it.subject).put("minutes", it.minutes).put("done", it.done)) }
     prefs.edit().putString("sessions", a.toString()).apply()
    }
    val voice = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
     result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()?.let { subjects = it }
    }
    Scaffold(bottomBar = {
     NavigationBar { listOf("Home", "Plan", "AI", "Profile").forEach { item ->
      NavigationBarItem(selected = screen == item, onClick = { screen = item; message = "" }, icon = { Text(item.take(1)) }, label = { Text(item) })
     } }
    }) { padding ->
     Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Study Planner", style = MaterialTheme.typography.headlineMedium)
      when(screen) {
       "Home" -> {
        Text("Good morning, student!", style = MaterialTheme.typography.titleLarge)
        Text("Daily progress: ${sessions.count { it.done }} of ${sessions.size} tasks")
        LinearProgressIndicator(progress = { if (sessions.isEmpty()) 0f else sessions.count { it.done }.toFloat()/sessions.size }, modifier = Modifier.fillMaxWidth())
        sessions.forEachIndexed { i, s ->
         Card(Modifier.fillMaxWidth()) { Row(Modifier.padding(12.dp)) {
          Checkbox(checked = s.done, onCheckedChange = { checked -> save(sessions.mapIndexed { j, old -> if (i == j) old.copy(done = checked) else old }) })
          Column { Text(s.subject); Text("${s.minutes} minutes") }
         } }
        }
        Button(onClick = { screen = "AI" }, modifier = Modifier.fillMaxWidth()) { Text("Create AI Study Plan") }
       }
       "AI" -> {
        Text("Create your study plan", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(subjects, { subjects = it }, label = { Text("Subjects (comma separated)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(exam, { exam = it }, label = { Text("Exam date (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(hours, { hours = it }, label = { Text("Available hours per day") }, modifier = Modifier.fillMaxWidth())
        OutlinedButton(onClick = {
         runCatching { voice.launch(Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)) }.onFailure { message = "Voice input unavailable on this device." }
        }) { Text("Tap to speak subjects") }
        Button(onClick = {
         val names = subjects.split(",").map { it.trim() }.filter { it.isNotEmpty() }.distinct()
         val h = hours.toDoubleOrNull()
         val validDate = runCatching { java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).apply { isLenient = false }.parse(exam) }.getOrNull()
         if (names.isEmpty() || h == null || !h.isFinite() || h <= 0 || h > 24 || validDate == null || h*60 < names.size) message = "Enter subjects, a valid exam date and sufficient study hours."
         else {
          val total = (h*60).toInt()
          draft = names.mapIndexed { i, name -> Session(name, total/names.size + if(i < total%names.size) 1 else 0) }
          message = "Time is divided across your subjects. Review and edit before saving."
          screen = "Plan"
         }
        }, modifier = Modifier.fillMaxWidth()) { Text("Generate Plan") }
        Text("Uses a local scheduling rule, not a remote AI model.")
       }
       "Plan" -> {
        Text("Review your schedule", style = MaterialTheme.typography.titleLarge)
        val items = if (draft.isNotEmpty()) draft else sessions
        items.forEachIndexed { i, s ->
         Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(12.dp)) {
          Text(s.subject)
          Text("${s.minutes} minutes")
          Row {
           TextButton(onClick = {
            val changed = items.mapIndexed { j, old -> if(i == j) old.copy(minutes = (old.minutes-5).coerceAtLeast(1)) else old }
            if(draft.isNotEmpty()) draft = changed else save(changed)
           }) { Text("-5 min") }
           TextButton(onClick = {
            val changed = items.mapIndexed { j, old -> if(i == j) old.copy(minutes = old.minutes+5) else old }
            if(draft.isNotEmpty()) draft = changed else save(changed)
           }) { Text("+5 min") }
          }
         } }
        }
        if(draft.isNotEmpty()) {
         Button(onClick = { save(draft); draft = emptyList(); screen = "Home"; message = "Schedule saved offline." }) { Text("Save schedule") }
         TextButton(onClick = { draft = emptyList(); screen = "AI" }) { Text("Discard draft") }
        }
       }
       "Profile" -> {
        Text("Privacy and study data")
        Text("Schedules are stored locally. Voice recognition uses your device's speech service.")
        var confirm by remember { mutableStateOf(false) }
        OutlinedButton(onClick = { confirm = true }) { Text("Delete saved schedule") }
        if(confirm) AlertDialog(onDismissRequest = { confirm = false }, title = { Text("Delete schedule?") }, text = { Text("This removes your saved study sessions.") }, confirmButton = { TextButton(onClick = { save(emptyList()); draft = emptyList(); confirm = false }) { Text("Delete") } }, dismissButton = { TextButton(onClick = { confirm = false }) { Text("Cancel") } })
       }
      }
      if(message.isNotEmpty()) Text(message)
     }
    }
   }
  }
 }
}
