import dto.RegistrationInfo
import mediaktor.core.interfaces.Mediator
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.netty.*
import io.ktor.server.request.receive
import io.ktor.server.request.requireCookie
import io.ktor.server.response.*
import io.ktor.server.routing.*
import mediaktor.koin.provideMediator
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import org.koin.ktor.ext.inject
import org.koin.ktor.plugin.Koin

fun main(args: Array<String>) {
    EngineMain.main(args)
}


fun Application.module() {
    val appModule = module {

        provideMediator()
    }

    install(Koin) {
        modules(appModule)
    }

    val mediator by inject<Mediator>()

    val errorMessage = "There was an error processing the response"

    routing {
        get("/echo") {
            val name = call.request.cookies["name", CookieEncoding.URI_ENCODING]
            val echo = mediator.send(name) ?: errorMessage
            call.respond(HttpStatusCode.OK, echo)
        }

        post("/register") {
            val user = call.receive<RegistrationInfo>()
            val response = mediator.send(user) ?: errorMessage
            call.respond(HttpStatusCode.OK, response)
        }
    }
}