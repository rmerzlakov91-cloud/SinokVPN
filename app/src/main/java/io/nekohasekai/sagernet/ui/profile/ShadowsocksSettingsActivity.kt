package app.sinokvpn.mobile.ui.profile

import androidx.preference.PreferenceFragmentCompat
import app.sinokvpn.mobile.R
import app.sinokvpn.mobile.database.DataStore
import app.sinokvpn.mobile.outbound.types.Shadowsocks
import app.sinokvpn.mobile.ui.json.ProfileJson

class ShadowsocksSettingsActivity : BindingSettingsActivity<Shadowsocks>() {

    override fun createEntity() = Shadowsocks()
    override val preferencesResource = R.xml.shadowsocks_preferences

    init {
        pbm.text("name")
        pbm.text("server")
        pbm.int("serverPort")
        pbm.text("method")
        pbm.text("password")
        pbm.text("plugin")
        pbm.text("plugin_opts")
        pbm.bool("uot")
        MuxBlock.bind(pbm)
    }

    override fun Shadowsocks.init() {
        pbm.writeToCacheAll(this)
        DataStore.profileCacheStore.putString(KEY_RAW_JSON, ProfileJson.text(this))
        // edit_shadowsocks.cpp: older entries may hold the obfs-local plugin under its simple-obfs or Clash name
        val pluginName = plugin.trim()
        if (pluginName == "simple-obfs" || pluginName == "obfs") DataStore.profileCacheStore.putString("plugin", "obfs-local")
    }

    override fun PreferenceFragmentCompat.onPreferencesCreated() {
        portInput("serverPort")
        passwordSummary("password")
        MuxBlock.setup(this)
    }

}
