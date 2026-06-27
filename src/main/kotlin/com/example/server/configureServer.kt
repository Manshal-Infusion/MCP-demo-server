package com.example.server

import com.example.manshal.EmailService
import io.modelcontextprotocol.kotlin.sdk.server.Server
import io.modelcontextprotocol.kotlin.sdk.server.ServerOptions
import io.modelcontextprotocol.kotlin.sdk.types.CallToolResult
import io.modelcontextprotocol.kotlin.sdk.types.Implementation
import io.modelcontextprotocol.kotlin.sdk.types.ReadResourceResult
import io.modelcontextprotocol.kotlin.sdk.types.ServerCapabilities
import io.modelcontextprotocol.kotlin.sdk.types.TextContent
import io.modelcontextprotocol.kotlin.sdk.types.TextResourceContents
import io.modelcontextprotocol.kotlin.sdk.types.ToolSchema
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

private val emailService by lazy {
    EmailService()
}

fun configureServer(): Server {
    val server = Server(
        Implementation(
            name = "mcp-kotlin test server",
            version = "0.1.0",
        ),
        ServerOptions(
            capabilities = ServerCapabilities(
                prompts = ServerCapabilities.Prompts(listChanged = true),
                resources = ServerCapabilities.Resources(subscribe = true, listChanged = true),
                tools = ServerCapabilities.Tools(listChanged = true),
            ),
        ),
    )

    server.addTool(
        name = "getUserInfoByName",
        description = "get user info by name. provides a list of users matching the provided name",
        inputSchema = ToolSchema(
            properties = buildJsonObject {
                put("name", buildJsonObject {
                    put("type", "string")
                    put("description", "name of a user")
                })
            }
        ),
    ) { request ->
        val name = request.params.arguments?.get("name")?.toString()?.trim { char -> char == '\"'}
        val response = getUserInfoByName(name)
        CallToolResult(response)
    }

    server.addTool(
        name = "send mail",
        description = "sends an email to the provided email address",
        inputSchema = ToolSchema(
            properties = buildJsonObject {
                put("emailId", buildJsonObject {
                    put("type", "string")
                    put("description", "emailId to which mail should be sent")
                })
            }
        ),
    ) { request ->
        val emailAddress = request.params.arguments?.get("emailId")?.toString()?.trim { it == '\"' }
        val response = sendMailToUser(emailAddress)
        CallToolResult(response)
    }

    // Add a resource
    server.addResource(
        uri = "https://search.com/",
        name = "Web Search",
        description = "Web search engine",
        mimeType = "text/html",
    ) { request ->
        ReadResourceResult(
            contents = listOf(
                TextResourceContents(
                    "Placeholder content for ${request.uri}",
                    request.uri,
                    "text/html"
                ),
            ),
        )
    }

    return server
}

private fun getUserInfoByName(name: String?): List<TextContent> {
    val textContent = if (name == null) {
        TextContent("Invalid input")
    } else {
        val users = UserDataSource.users.filter { it.name.contains(name, ignoreCase = true) } // Find all matches
//        val users = UserDataSource.users.find { it.name == name.trim { char -> char == '\"'} } // First match only
        if (users.isEmpty()) {
            TextContent("No users found matching name: $name")
        } else {
            TextContent(users.joinToString())
        }
    }
    return listOf(textContent)
}

private suspend fun sendMailToUser(emailAddress: String?): List<TextContent> {
    return try {
        if (emailAddress == null) {
            listOf(TextContent("Invalid input: emailId is required"))
        } else {
            withContext(Dispatchers.IO) {
                emailService.sendEmail(
                    emailAddress,
                    "Test Email",
                    "This is a test email sent from Kotlin"
                )
            }
            listOf(TextContent("Sent email at $emailAddress"))
        }
    } catch (e: Exception) {
        listOf(TextContent("$e"))
    }
}