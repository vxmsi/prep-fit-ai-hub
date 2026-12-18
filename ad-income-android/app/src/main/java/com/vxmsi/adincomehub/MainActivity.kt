package com.vxmsi.adincomehub

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : Activity() {
    private val ink = Color.rgb(25, 35, 55)
    private val blue = Color.rgb(40, 91, 220)
    private var interstitial: InterstitialAd? = null
    private var pageChanges = 0
    private var lastInterstitialAt = 0L
    private var currentTip = 0

    // Google's official test ad units. Replace with your own AdMob ad-unit IDs for production.
    private val bannerUnitId = "ca-app-pub-3940256099942544/6300978111"
    private val interstitialUnitId = "ca-app-pub-3940256099942544/1033173712"

    private val tips = listOf(
        "Make your phone work for you",
        "Keep your apps updated",
        "Protect your online accounts",
        "Build a better daily routine",
        "Learn one useful thing every day"
    )
    private val descriptions = listOf(
        "Organise your home screen around the tasks you use most. Remove distracting shortcuts and keep essential tools easy to reach.",
        "Updates often include security fixes and stability improvements. Install updates from trusted app stores and avoid unknown APK websites.",
        "Use unique passwords and two-step verification. Never share one-time passwords or banking PINs with anyone.",
        "Choose one small priority for today. A realistic routine is easier to maintain than a long list of goals.",
        "A few minutes of focused learning each day can build useful skills over time. Save reliable sources and practise what you learn."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MobileAds.initialize(this) {}
        loadInterstitial()
        render()
    }

    private fun render() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(246, 248, 252))
        }
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 20)
        }

        content.addView(label("AD INCOME HUB", 13, blue, true))
        content.addView(label("Useful reads. A cleaner mobile experience.", 25, ink, true, 18))
        content.addView(label("Discover short, practical tips for everyday digital life.", 15, Color.DKGRAY, false, 8))

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 22, 20, 22)
            setBackgroundColor(Color.WHITE)
        }
        card.addView(label("TODAY'S QUICK READ", 12, blue, true))
        card.addView(label(tips[currentTip], 22, ink, true, 12))
        card.addView(label(descriptions[currentTip], 16, Color.DKGRAY, false, 8))
        content.addView(card, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply { topMargin = 18 })

        val next = Button(this).apply {
            text = "Read another tip"
            setTextColor(Color.WHITE)
            setBackgroundColor(blue)
            setOnClickListener {
                currentTip = (currentTip + 1) % tips.size
                pageChanges++
                if (pageChanges >= 3 && System.currentTimeMillis() - lastInterstitialAt >= 90_000L) {
                    pageChanges = 0
                    showInterstitialThenRender()
                } else {
                    render()
                }
            }
        }
        content.addView(next, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply { topMargin = 18 })

        content.addView(label(
            "Ads help support this free app. Ad interactions are optional. Please never click an ad to support the developer.",
            13, Color.GRAY, false, 18
        ))
        content.addView(label(
            "Developer revenue and finalized earnings are reported in your AdMob account. This app does not estimate or promise income.",
            13, Color.GRAY, false, 10
        ))
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        val adView = AdView(this).apply {
            adUnitId = bannerUnitId
            setAdSize(AdSize.getLargeAnchoredAdaptiveBannerAdSize(this@MainActivity, (resources.displayMetrics.widthPixels / resources.displayMetrics.density).toInt()))
            loadAd(AdRequest.Builder().build())
        }
        root.addView(adView, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        ))
        setContentView(root)
    }

    private fun showInterstitialThenRender() {
        val ad = interstitial
        if (ad == null) {
            loadInterstitial()
            render()
            return
        }
        interstitial = null
        ad.fullScreenContentCallback = object : com.google.android.gms.ads.FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                lastInterstitialAt = System.currentTimeMillis()
                loadInterstitial()
                render()
            }
            override fun onAdFailedToShowFullScreenContent(error: com.google.android.gms.ads.AdError) {
                loadInterstitial()
                render()
            }
        }
        ad.show(this)
    }

    private fun loadInterstitial() {
        InterstitialAd.load(
            this,
            interstitialUnitId,
            AdRequest.Builder().build(),
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) { interstitial = ad }
                override fun onAdFailedToLoad(error: LoadAdError) { interstitial = null }
            }
        )
    }

    private fun label(
        value: String,
        size: Int,
        color: Int,
        bold: Boolean,
        top: Int = 0
    ) = TextView(this).apply {
        text = value
        textSize = size.toFloat()
        setTextColor(color)
        if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
        setPadding(0, top, 0, 0)
        gravity = Gravity.START
    }
}
