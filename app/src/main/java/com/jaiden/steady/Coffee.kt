package com.jaiden.steady

/**
 * "Shout us a coffee" for the GitHub build. There's no Google Play checkout here and no
 * internet permission: the button just opens a tip page in the phone's browser.
 * Put the page link in URL (https://ko-fi.com/... or https://buymeacoffee.com/...) to show it.
 */
object Coffee {
    const val MODE = "link"
    const val URL = ""
    fun load(a: MainActivity) {}
    fun buy(a: MainActivity, id: String) {}
    fun end() {}
}
