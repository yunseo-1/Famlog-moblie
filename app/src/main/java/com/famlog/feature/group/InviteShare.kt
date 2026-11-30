package com.famlog.feature.group

import android.content.Context
import android.content.Intent
import com.famlog.R

/** 초대 링크와 코드를 공유 시트로 보낸다 (GRP-02). 링크를 누르면 앱이 열리고, 안 되면 코드를 직접 입력한다 */
fun Context.shareInvite(groupName: String, code: String, link: String) {
    val displayCode = normalizeInviteCode(code).chunked(4).joinToString("-")
    val send = Intent(Intent.ACTION_SEND)
        .setType("text/plain")
        .putExtra(Intent.EXTRA_TEXT, getString(R.string.invite_share_text, groupName, displayCode, link))
    startActivity(Intent.createChooser(send, getString(R.string.invite_share_chooser)))
}
