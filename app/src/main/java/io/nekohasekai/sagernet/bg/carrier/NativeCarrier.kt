package app.sinokvpn.mobile.bg.carrier
import app.sinokvpn.mobile.outbound.json.JsonObject
interface NativeCarrier {
    val carrierKind:CarrierKind
    val isTcpOnlyBridge: Boolean get() = carrierKind.tcpOnly
    fun privateConfig(port:Int,udpPort:Int,credentials:CarrierBridgeCredentials):JsonObject
}
