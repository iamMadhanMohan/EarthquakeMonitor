package com.example.earthquakemonitor.data.repository

import com.example.earthquakemonitor.core.util.AppError
import com.example.earthquakemonitor.core.util.AppResult
import com.example.earthquakemonitor.core.util.DispatcherProvider
import com.example.earthquakemonitor.data.mapper.EarthquakeMapper
import com.example.earthquakemonitor.data.remote.api.UsgsApi
import com.example.earthquakemonitor.domain.model.EarthquakeDetail
import com.example.earthquakemonitor.domain.model.EarthquakeFeed
import com.example.earthquakemonitor.domain.repository.EarthquakeRepository
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EarthquakeRepositoryImpl @Inject constructor(
    private val api: UsgsApi,
    private val dispatchers: DispatcherProvider,
) : EarthquakeRepository {

    override suspend fun getHourlyFeed(): AppResult<EarthquakeFeed> =
        withContext(dispatchers.io) {
            try {
                AppResult.Success(EarthquakeMapper.toFeed(api.getHourlyFeed()))
            } catch (_: SocketTimeoutException) {
                AppResult.Failure(AppError.Timeout)
            } catch (_: IOException) {
                AppResult.Failure(AppError.Network)
            } catch (e: HttpException) {
                AppResult.Failure(AppError.Server(e.code()))
            } catch (e: Exception) {
                AppResult.Failure(AppError.Unknown(e))
            }
        }

    override suspend fun getDetail(id: String): AppResult<EarthquakeDetail> =
        withContext(dispatchers.io) {
            try {
                val detail = EarthquakeMapper.toDetail(api.getDetailById(id))
                    ?: return@withContext AppResult.Failure(
                        AppError.Unknown(IllegalStateException("Malformed detail payload"))
                    )
                AppResult.Success(detail)
            } catch (_: SocketTimeoutException) {
                AppResult.Failure(AppError.Timeout)
            } catch (_: IOException) {
                AppResult.Failure(AppError.Network)
            } catch (e: HttpException) {
                AppResult.Failure(AppError.Server(e.code()))
            } catch (e: Exception) {
                AppResult.Failure(AppError.Unknown(e))
            }
        }
}
