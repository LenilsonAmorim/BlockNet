package com.exemplo.bloqueiointernet
import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor
class BlockVpnService : VpnService() {
 private var vpn: ParcelFileDescriptor? = null
 override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
  val b = Builder().setSession("Bloqueio Internet").addAddress("10.0.0.2", 32).addRoute("0.0.0.0", 0).addDnsServer("8.8.8.8")
  vpn = b.establish()
  return START_STICKY
 }
 override fun onDestroy() {
  try { vpn?.close() } catch (e: Exception) {}
  super.onDestroy()
 }
}
