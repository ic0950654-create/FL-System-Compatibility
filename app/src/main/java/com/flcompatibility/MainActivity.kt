package com.flcompatibility

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 40, 32, 32)
        }

        fun addLine(value: String, size: Float = 16f) {
            content.addView(TextView(this).apply {
                text = value
                textSize = size
                setPadding(0, 8, 0, 8)
            })
        }

        addLine("FL System Compatibility", 24f)
        addLine("초기 개발 버전 · 0.1.0")
        addLine("기기 기본 정보", 20f)
        addLine("제조사: ${Build.MANUFACTURER}")
        addLine("모델: ${Build.MODEL}")
        addLine("기기: ${Build.DEVICE}")
        addLine("Android: ${Build.VERSION.RELEASE}")
        addLine("SDK: ${Build.VERSION.SDK_INT}")

        addLine("안내", 20f)
        addLine(
            "이 앱은 공개된 Android 정보로 호환성을 진단하는 도구입니다. " +
                "Family Link의 보호자 제한이나 다운타임을 우회하지 않으며, " +
                "Secure Folder 내부 상태를 임의로 읽거나 시스템 앱으로 위장하지 않습니다."
        )
        addLine(
            "다음 단계: 권한·앱 호환성 진단과 사용자가 직접 실행하는 진단 보고서 기능을 추가합니다."
        )

        setContentView(ScrollView(this).apply { addView(content) })
    }
}
