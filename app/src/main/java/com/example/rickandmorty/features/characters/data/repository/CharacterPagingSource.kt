package com.example.rickandmorty.features.characters.data.repository

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.rickandmorty.features.characters.data.model.toEntity
import com.example.rickandmorty.features.characters.data.remote.CharacterApi
import com.example.rickandmorty.features.characters.domain.entity.CharacterEntity
import javax.inject.Inject

class CharacterPagingSource @Inject constructor(private val api: CharacterApi) :
    PagingSource<Int, CharacterEntity>() {
    override fun getRefreshKey(state: PagingState<Int, CharacterEntity>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(
                anchorPosition
            )?.prevKey?.plus(1) ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CharacterEntity> {
        return try {
            val currentPage = params.key ?: 1
            val response = api.getCharacters(currentPage)
            val characters = response.results.map { it.toEntity() }
            LoadResult.Page(
                data = characters,
                prevKey = if (currentPage == 1) null else currentPage - 1,
                nextKey = if (characters.isEmpty()) null else currentPage + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}