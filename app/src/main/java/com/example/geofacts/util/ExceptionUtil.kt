package com.example.geofacts.util

import com.example.geofacts.R
import java.net.ConnectException
import java.net.SocketException
import java.net.UnknownHostException


fun Exception.toErrorDrawable(): Int {
    return when (this) {
        is ConnectException,
        is SocketException,
        is UnknownHostException -> R.drawable.no_internet
        else -> R.drawable.no_location
    }
}