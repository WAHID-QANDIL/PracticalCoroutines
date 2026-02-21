package org.wahid.practicalcoroutines.coroutines_core

import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

suspend fun doSomethingSlowly() {
    delay(1000.milliseconds)
    println("I'm done")
}

private var zeroTime = System.currentTimeMillis()
fun log(message: Any?) =
    println(
        "${System.currentTimeMillis() - zeroTime} " +
                "[${Thread.currentThread().name}] $message"
    )
suspend fun slowlyAddNumbers(a: Int, b: Int): Int {
    log("Waiting a bit before calculating $a + $b")
    delay(1000.milliseconds * a)
    return a + b
}
fun main() {
//    runBlocking {
//
////    doSomethingSlowly()
//        log("The first, parent, coroutine starts")
//        launch {
//            log("The second coroutine starts and is ready to be suspended")
//            delay(100.milliseconds) // suspension point
//            log("The second coroutine is resumed")
//        }
//        launch {
//            log("The third coroutine can run in the meantime")
//        }
//        log("The first coroutine has launched two more coroutines")
//  /*
//    * OUTPUT:
//    609 [main] The first, parent, coroutine starts
//    669 [main] The first coroutine has launched two more coroutines
//    782 [main] The second coroutine starts and is ready to be suspended
//    783 [main] The third coroutine can run in the meantime
//    887 [main] The second coroutine is resumed
//    * */
//        log("The first coroutine has launched in the second runBlocking builder")
//    }
    runBlocking {
        log("Starting the async computation")
        val myFirestDeferred = async {
            slowlyAddNumbers(2,2)
        }
        val mySecondDeferred = async {
            slowlyAddNumbers(4,4)
        }

        log("Waiting for the deferred value to be available")
        delay(100.milliseconds)
        log("The first result: ${myFirestDeferred.await()}")
        log("After delay")
        log("The second result: ${mySecondDeferred.await()}")
    }



    Unit
}