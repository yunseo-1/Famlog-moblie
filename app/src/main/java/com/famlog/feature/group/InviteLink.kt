package com.famlog.feature.group

import java.net.URI

/** 초대 링크 도메인. 매니페스트 App Links 인텐트 필터(autoVerify)와 같아야 한다 */
const val INVITE_LINK_HOST = "famlog.kr"

/**
 * 초대 링크 `https://famlog.kr/invite/{code}`에서 8자리 코드를 꺼낸다 (GRP-02).
 * 코드는 하이픈·소문자를 허용하고, 쿼리·조각 등 코드 외 값은 무시한다 (사양서 9.4). 형식이 다르면 null
 */
fun inviteCodeFromLink(link: String): String? {
    val uri = runCatching { URI(link) }.getOrNull() ?: return null
    if (uri.scheme != "https" || !uri.host.equals(INVITE_LINK_HOST, ignoreCase = true)) return null
    if (uri.port != -1 || uri.rawUserInfo != null) return null
    val segments = uri.path.orEmpty().trim('/').split('/')
    if (segments.size != 2 || segments[0] != "invite") return null
    val raw = segments[1]
    if (raw.any { !it.isAsciiLetterOrDigit() && it != '-' }) return null
    return raw.filter { it.isAsciiLetterOrDigit() }.uppercase().takeIf { it.length == INVITE_CODE_LENGTH }
}

private fun Char.isAsciiLetterOrDigit() = this in 'a'..'z' || this in 'A'..'Z' || this in '0'..'9'
