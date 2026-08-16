package com.example

import com.example.plugins.configureSerialization
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.server.testing.*
import kotlin.test.*

class TaskApiTest {

    @Test
    fun testTaskEndpoints() = testApplication {
        application {
            configureSerialization()
            configureRouting()
        }

        // 1. GET /tasks (Initially empty)
        val initialResponse = client.get("/tasks")
        assertEquals(HttpStatusCode.OK, initialResponse.status)

        // 2. POST /tasks
        val postResponse = client.post("/tasks") {
            contentType(ContentType.Application.Json)
            setBody("""{"content": "Learn Ktor Workshop", "isDone": false}""")
        }
        assertEquals(HttpStatusCode.Created, postResponse.status)
        val responseText = postResponse.bodyAsText()
        assertTrue(responseText.contains("Learn Ktor Workshop"))

        // 3. GET /tasks/{id} (Existing ID: 1)
        val getOneResponse = client.get("/tasks/1")
        assertEquals(HttpStatusCode.OK, getOneResponse.status)
        assertTrue(getOneResponse.bodyAsText().contains("Learn Ktor Workshop"))

        // 4. GET /tasks/{id} (Non-existent ID: 999)
        val getNotFoundResponse = client.get("/tasks/999")
        assertEquals(HttpStatusCode.NotFound, getNotFoundResponse.status)

        // 5. PUT /tasks/1
        val putResponse = client.put("/tasks/1") {
            contentType(ContentType.Application.Json)
            setBody("""{"id": 1, "content": "Learn Ktor Workshop (Completed)", "isDone": true}""")
        }
        assertEquals(HttpStatusCode.OK, putResponse.status)
        assertTrue(putResponse.bodyAsText().contains("Completed"))

        // 6. DELETE /tasks/1
        val deleteResponse = client.delete("/tasks/1")
        assertEquals(HttpStatusCode.NoContent, deleteResponse.status)

        // 7. GET /tasks/1 after deletion
        val getAfterDelete = client.get("/tasks/1")
        assertEquals(HttpStatusCode.NotFound, getAfterDelete.status)
    }
}
