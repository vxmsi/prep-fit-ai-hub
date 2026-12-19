package com.vxmsi.adincomehub

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val navy = Color.rgb(18, 28, 48)
    private val gold = Color.rgb(244, 190, 62)
    private val muted = Color.rgb(105, 116, 136)
    private val paper = Color.rgb(246, 248, 252)
    private val white = Color.WHITE
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); showHome() }

    private fun base(title: String, subtitle: String) {
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(paper) }
        val header = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(22, 28, 22, 20); setBackgroundColor(navy) }
        header.addView(label("COIN MINT", 13, gold, true))
        header.addView(label(title, 27, white, true, 10))
        header.addView(label(subtitle, 14, Color.rgb(205, 214, 229), false, 5))
        root.addView(header)
        val scroll = ScrollView(this)
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(18, 18, 18, 24) }
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        val nav = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; setPadding(8, 8, 8, 8); setBackgroundColor(white) }
        nav.addView(navButton("Home") { showHome() }, weight())
        nav.addView(navButton("Earn") { showEarn() }, weight())
        nav.addView(navButton("Wallet") { showWallet() }, weight())
        root.addView(nav)
        setContentView(root)
    }

    private fun showHome() {
        base("Earn rewards, the right way", "Complete eligible partner offers and track your rewards.")
        content.addView(card {
            addView(label("YOUR WALLET", 12, muted, true))
            addView(label("₹0.00", 34, navy, true, 8))
            addView(label("Real rewards appear only after a verified partner integration.", 13, muted, false, 5))
            addView(actionButton("Open wallet") { showWallet() }, topMargin(14))
        })
        section("How Coin Mint works")
        infoCard("01  Discover", "Browse genuine tasks and offers supplied by an approved rewards partner.")
        infoCard("02  Complete", "Complete a partner task and wait for the partner to verify it.")
        infoCard("03  Withdraw", "After verified rewards and payment setup, request an eligible payout.")
        note("Setup notice", "The rewards partner, secure account system and payout provider are not connected yet. No cash or coins are being credited in this preview.")
    }

    private fun showEarn() {
        base("Earn coins", "Partner tasks will appear here after approval and integration.")
        infoCard("Surveys", "Answer eligible surveys from a supported rewards partner.", "Not connected")
        infoCard("App and game offers", "Discover partner offers with clear completion terms.", "Not connected")
        infoCard("Shopping offers", "Earn partner rewards on eligible purchases where available.", "Not connected")
        note("No fake tasks", "Coin Mint will not simulate ad views, generate artificial coins, or promise guaranteed income. Tasks will be enabled only after a real partner is connected.")
    }

    private fun showWallet() {
        base("Your wallet", "Verified rewards and payout history.")
        content.addView(card {
            addView(label("AVAILABLE BALANCE", 12, muted, true))
            addView(label("₹0.00", 34, navy, true, 8))
            addView(label("No verified partner rewards yet.", 13, muted, false, 5))
        })
        section("Withdrawals")
        infoCard("UPI payout", "Minimum withdrawal planned: ₹100. Payouts require identity checks, verified earnings and a connected payment provider.", "Unavailable during setup")
        val disabled = Button(this).apply { text = "Withdrawals not available yet"; isEnabled = false; setTextColor(white); setBackgroundColor(Color.rgb(160, 168, 180)) }
        content.addView(disabled, topMargin(12))
        content.addView(label("Do not send money or share your UPI PIN/OTP to activate a withdrawal.", 13, muted, false, 12))
    }

    private fun section(text: String) { content.addView(label(text, 18, navy, true, 20)) }

    private fun infoCard(title: String, body: String, status: String? = null) {
        content.addView(card {
            addView(label(title, 17, navy, true))
            addView(label(body, 14, muted, false, 7))
            if (status != null) addView(label(status, 12, Color.rgb(173, 112, 18), true, 10))
        }, topMargin(10))
    }

    private fun note(title: String, body: String) {
        content.addView(card {
            setBackgroundColor(Color.rgb(255, 248, 229))
            addView(label(title, 15, Color.rgb(120, 78, 10), true))
            addView(label(body, 13, Color.rgb(105, 83, 42), false, 6))
        }, topMargin(14))
    }

    private fun card(build: LinearLayout.() -> Unit): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL; setPadding(18, 18, 18, 18); setBackgroundColor(white); elevation = 2f; build()
    }

    private fun label(text: String, size: Int, color: Int, bold: Boolean, top: Int = 0) = TextView(this).apply {
        this.text = text; textSize = size.toFloat(); setTextColor(color)
        if (bold) setTypeface(typeface, Typeface.BOLD)
        setPadding(0, top, 0, 0)
    }

    private fun actionButton(text: String, action: () -> Unit) = Button(this).apply {
        this.text = text; setTextColor(navy); setBackgroundColor(gold); setOnClickListener { action() }
    }

    private fun navButton(text: String, action: () -> Unit) = Button(this).apply {
        this.text = text; textSize = 12f; setTextColor(navy); setBackgroundColor(white); setOnClickListener { action() }
    }

    private fun weight() = LinearLayout.LayoutParams(0, -2, 1f)
    private fun topMargin(value: Int) = LinearLayout.LayoutParams(-1, -2).apply { topMargin = value }
}
