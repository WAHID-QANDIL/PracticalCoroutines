package org.wahid.practicalcoroutines.basics

import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
//    println("Im on ${Thread.currentThread().name}")
//    thread {
//        // Starts a new thread, which executes the given block of code
//        println("And im on ${Thread.currentThread().name}")
//
//        /*
//        Creating and managing such
//        system threads can be costly, and even modern systems can only
//        effectively manage a few thousand threads at a time. Each system
//        thread needs to allocate a few megabytes of memory, and switching
//        between threads is an operation executed on the level of the
//        operating system kernel.
//        */
//    }



}


//Traditional application logic ------------------------------------------------------START

/* Description
* create a function called showUserInfo that’s responsible for requesting
some information from the network and displaying it to the user. The
login and loadUserData functions make network requests. */

fun login(credentials: Credentials):Int/*userId*/ {
    return 1
}
fun loadUserData(userId:Int): UserData{
    return UserData("user1",emptyList())
}

fun showData(userData: UserData){
    println(userData)
}

fun showUserInfo(credentials: Credentials){
    val userData = loadUserData(credentials.userId)
    showData(userData)
}
//Traditional application logic ------------------------------------------------------END

/*
suspend fun login(credentials: Credentials): UserID
suspend fun loadUserData(userID: UserID): UserData
fun showData(data: UserData)
suspend fun showUserInfo(credentials: Credentials) {
    val userID = login(credentials)
    val userData = loadUserData(userID)
    showData(userData)
}*/




data class Credentials(val userId:Int, val username: String, val password: String)
data class UserData(val email:String, val products:List<String>)