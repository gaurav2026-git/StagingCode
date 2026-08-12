package com.nic.mparivahan.bulkChallan.updatedModel

import androidx.annotation.Keep

@Keep
data class Data(
    val content: ArrayList<Content>,
    val empty: Boolean,
    val first: Boolean,
    val last: Boolean,
    val number: Int,
    val numberOfElements: Int,
    val pageable: Pageable,
    val size: Int,
    val sort: SortX,
    val totalElements: Int,
    val totalPages: Int
)