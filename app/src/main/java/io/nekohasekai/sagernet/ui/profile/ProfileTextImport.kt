package app.sinokvpn.mobile.ui.profile

import app.sinokvpn.mobile.database.SettingsMapper
import app.sinokvpn.mobile.ktx.Logs
import app.sinokvpn.mobile.outbound.Outbound
import app.sinokvpn.mobile.outbound.`import`.ProfileImport

/**
 * The UI's entry to the profile text parser (WP-S `ProfileImport`): clipboard text, QR payloads and file contents
 * (links, sing-box / Clash / SIP008 documents, WireGuard INI, `.ovpn`, openconnect config, AnyConnect XML).
 */
object ProfileTextImport {

    /** Every outbound found in [text] that passed the import checks; the parse report (refused items, warnings) goes to the log. */
    fun parse(text: String): List<Outbound> {
        val result = ProfileImport.parse(text, SettingsMapper.xrayVlessPreference(), SettingsMapper.buildContext(), app.sinokvpn.mobile.database.DataStore.subSplitBalancers)
        for (message in result.messages) Logs.w(message)
        return result.outbounds
    }
}
