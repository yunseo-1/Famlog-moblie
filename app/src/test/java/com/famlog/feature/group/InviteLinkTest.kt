package com.famlog.feature.group

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class InviteLinkTest {

    @Test
    fun 초대_링크에서_8자리_코드를_꺼낸다() {
        assertEquals("K7MPQ2XA", inviteCodeFromLink("https://famlog.kr/invite/K7MPQ2XA"))
        assertEquals("K7MPQ2XA", inviteCodeFromLink("https://famlog.kr/invite/k7mp-q2xa/"))
        assertEquals("K7MPQ2XA", inviteCodeFromLink("https://FAMLOG.KR/invite/K7MPQ2XA"))
    }

    @Test
    fun 쿼리와_조각은_무시한다() {
        assertEquals("K7MPQ2XA", inviteCodeFromLink("https://famlog.kr/invite/K7MPQ2XA?groupId=3&role=OWNER#x"))
    }

    @Test
    fun 다른_주소나_형식은_받지_않는다() {
        listOf(
            "http://famlog.kr/invite/K7MPQ2XA",
            "https://famlog.app/invite/K7MPQ2XA",
            "https://evil.famlog.kr/invite/K7MPQ2XA",
            "https://famlog.kr:8443/invite/K7MPQ2XA",
            "https://user@famlog.kr/invite/K7MPQ2XA",
            "https://famlog.kr/invite/",
            "https://famlog.kr/invite/K7MPQ2X",
            "https://famlog.kr/invite/K7MPQ2XA9",
            "https://famlog.kr/invite/K7MPQ2XA/extra",
            "https://famlog.kr/join/K7MPQ2XA",
            "https://famlog.kr/invite/K7MP%20Q2XA",
            "https://famlog.kr/invite/가족코드가족코드",
            "not a url",
        ).forEach { assertNull(it, inviteCodeFromLink(it)) }
    }
}
