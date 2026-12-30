package io.github.devcrocod.simdjson.serialization

import kotlinx.serialization.SerializationException

class SimdJsonDecodingException : SerializationException {
    constructor(message: String) : super(message)

    constructor(message: String, cause: Throwable?) : super(message, cause)
}
