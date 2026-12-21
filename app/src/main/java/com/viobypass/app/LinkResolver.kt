package com.viobypass.app

import java.net.HttpURLConnection
import java.net.URL

object LinkResolver {

    fun resolve(link: String): String {
        var currentUrl = link

        repeat(10) {
            val connection = URL(currentUrl)
                .openConnection() as HttpURLConnection

            connection.instanceFollowRedirects = false
            connection.requestMethod = "GET"
            connection.connectTimeout = 10000
            connection.readTimeout = 10000
            connection.setRequestProperty(
                "User-Agent",
                "Mozilla/5.0"
            )

            try {
                val status = connection.responseCode

                if (status in 300..399) {
                    val nextUrl = connection.getHeaderField("Location")
                        ?: return currentUrl

                    currentUrl = URL(URL(currentUrl), nextUrl).toString()
                } else {
                    return currentUrl
                }
            } finally {
                connection.disconnect()
            }
        }

        return currentUrl
    }
}
