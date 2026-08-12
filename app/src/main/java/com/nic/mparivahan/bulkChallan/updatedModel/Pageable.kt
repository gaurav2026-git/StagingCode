package com.nic.mparivahan.bulkChallan.updatedModel

import androidx.annotation.Keep

@Keep
data class Pageable(
    val offset: Int,
    val pageNumber: Int,
    val pageSize: Int,
    val paged: Boolean,
    val sort: SortX,
    val unpaged: Boolean
)