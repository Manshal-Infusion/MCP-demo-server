package com.example.client

import com.example.server.configure.runMcpServerUsingStdio
import kotlinx.coroutines.runBlocking

fun main(args: Array<String>) = runBlocking {
    runMcpServerUsingStdio()
}