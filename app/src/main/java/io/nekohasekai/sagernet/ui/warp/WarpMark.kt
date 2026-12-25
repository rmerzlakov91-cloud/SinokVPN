package app.sinokvpn.mobile.ui.warp

import app.sinokvpn.mobile.database.DataStore
import app.sinokvpn.mobile.database.GroupRepo
import app.sinokvpn.mobile.database.ProxyEntity
import app.sinokvpn.mobile.database.ProxyGroup

/** The orange cloud beside a server: its traffic leaves through Cloudflare WARP. */
object WarpMark {
    /** WARP switched on for every server, or by a routing rule, marks the chosen server only. */
    fun shown(profile: ProxyEntity, group: ProxyGroup? = GroupRepo.get(profile.groupId)): Boolean = runCatching {
        WarpProfiles.usesWarp(profile, group) || (profile.id == DataStore.selectedProxy && WarpProfiles.connectionUsesWarp(group))
    }.getOrDefault(false)
}
