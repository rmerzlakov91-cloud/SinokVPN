package app.sinokvpn.mobile.ui.profile

import androidx.preference.PreferenceFragmentCompat
import app.sinokvpn.mobile.R
import app.sinokvpn.mobile.outbound.types.Http

class HttpSettingsActivity : BindingSettingsActivity<Http>() {

    override fun createEntity() = Http()
    override val preferencesResource = R.xml.http_preferences

    init {
        pbm.text("name")
        pbm.text("server")
        pbm.int("serverPort")
        pbm.text("username")
        pbm.text("password")
        pbm.text("path")
        pbm.text("headers")
        pbm.int("version")
        pbm.bool("disable_version_fallback")
        TlsBlock.bind(pbm)
    }

    override fun PreferenceFragmentCompat.onPreferencesCreated() {
        portInput("serverPort")
        passwordSummary("password")
        multilineInput("headers")
        TlsBlock.setup(this, mustTls = false)
    }

}
