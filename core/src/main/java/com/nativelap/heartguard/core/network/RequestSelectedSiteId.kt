package com.nativelap.heartguard.core.network

/** 여러 단계로 이어지는 기록 제출에서 시작 시 선택한 현장을 전송 직전에 확인하는 로컬 요청 태그다. */
data class RequestSelectedSiteId(
    val siteId: String,
)
