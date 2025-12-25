package com.cl.postviewerkmp.data

class PostRepository(
    private val api: PostApi = PostApi()
) {
    suspend fun getPosts(): Result<List<Post>> {
        return try {
            val posts = api.fetchPosts()
            Result.success(posts)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}