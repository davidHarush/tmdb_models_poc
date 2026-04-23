package com.d.h.themoviedb_poc.network.core

class NetworkException(val code: Int, message: String) : Exception(message)

