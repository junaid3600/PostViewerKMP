package com.cl.postviewerkmp.data

import com.cl.postviewerkmp.network.KtorClient
import io.ktor.client.call.*
import io.ktor.client.request.*

class PostApi {
    suspend fun fetchPosts(): List<Post> {
        return KtorClient.client.get(
            "https://jsonplaceholder.typicode.com/posts"
        ).body()
    }
}
