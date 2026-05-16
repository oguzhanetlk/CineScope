package com.etlikbilisim.cinescope.data.repository

import com.etlikbilisim.cinescope.data.remote.api.TmdbApi
import com.etlikbilisim.cinescope.data.remote.dto.toDomain
import com.etlikbilisim.cinescope.domain.model.PersonDetail
import com.etlikbilisim.cinescope.domain.repository.PersonRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PersonRepositoryImpl @Inject constructor(
    private val api: TmdbApi
) : PersonRepository {

    override suspend fun getPersonDetail(personId: Int): Result<PersonDetail> = runCatching {
        val detail = api.getPersonDetail(personId)
        val credits = api.getPersonMovieCredits(personId)
            .cast?.map { it.toDomain() } ?: emptyList()
        detail.toDomain(credits = credits.sortedByDescending { it.releaseDate })
    }
}
