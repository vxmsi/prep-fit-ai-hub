package com.coinmint.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import android.widget.Toast

class MainActivity : Activity() {
    private val ink = Color.rgb(20, 31, 52)
    private val green = Color.rgb(21, 150, 100)
    private val muted = Color.rgb(105, 116, 135)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 34, 24, 24)
            setBackgroundColor(Color.rgb(246, 248, 252))
        }
        page.addView(label("COIN MINT", 14f, green, true))
        page.addView(label("Earn. Collect. Redeem.", 27f, ink, true))
        page.addView(label("Your rewards dashboard", 14f, muted, false))

        val wallet = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 24)
            setBackgroundColor(Color.WHITE)
        }
        wallet.addView(label("YOUR COIN BALANCE", 12f, muted, true))
        wallet.addView(label("0 coins", 34f, ink, true))
        wallet.addView(label("Estimated value: ₹0.00", 14f, muted, false))
        page.addView(wallet, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 26 })

        page.addView(label("Ways to earn", 20f, ink, true).apply { setPadding(0, 28, 0, 10) })
        page.addView(actionButton("Watch an ad", "Ads are not connected yet."))
        page.addView(actionButton("Daily check-in", "Daily rewards will be enabled after secure account setup."))
        page.addView(actionButton("Complete a task", "Tasks will appear after the rewards backend is connected."))

        page.addView(label("Wallet & withdrawals", 20f, ink, true).apply { setPadding(0, 28, 0, 8) })
        page.addView(label("Withdrawals are not active in this preview. A verified account, secure server-side balance and payment approval are required before real payouts.", 14f, muted, false))
        page.addView(actionButton("Withdrawal status", "No real money or payout is available in this preview."))

        page.addView(label("Preview build • No live ads • No real payouts", 12f, muted, false).apply {
            gravity = Gravity.CENTER
            setPadding(0, 30, 0, 0)
        })
        setContentView(page)
    }

    private fun label(text: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
            setPadding(0, 5, 0, 5)
        }

    private fun actionButton(text: String, message: String): Button =
        Button(this).apply {
            this.text = text
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(green)
            setOnClickListener { Toast.makeText(this@MainActivity, message, Toast.LENGTH_LONG).show() }
            val params = LinearLayout.LayoutParams(-1, -2)
            params.topMargin = 9
            layoutParams = params
        }
}
