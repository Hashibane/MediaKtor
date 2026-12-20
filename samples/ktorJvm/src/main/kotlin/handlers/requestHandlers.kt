package handlers

import mediaktor.core.annotations.RequestHandler

@RequestHandler
fun echoName(name: String) = "Hello $name!"