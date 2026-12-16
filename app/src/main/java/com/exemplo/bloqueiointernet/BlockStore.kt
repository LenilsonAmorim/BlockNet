package com.exemplo.bloqueiointernet
import android.content.Context
object BlockStore {
 fun save(c: Context, wifi: Set<String>, mob: Set<String>) {
  c.getSharedPreferences("block", Context.MODE_PRIVATE).edit().putStringSet("wifi", wifi).putStringSet("mobile", mob).apply()
 }
 fun wifi(c: Context): Set<String> {
  return c.getSharedPreferences("block", Context.MODE_PRIVATE).getStringSet("wifi", setOf()) ?: setOf()
 }
 fun mobile(c: Context): Set<String> {
  return c.getSharedPreferences("block", Context.MODE_PRIVATE).getStringSet("mobile", setOf()) ?: setOf()
 }
 fun blockedUids(c: Context): Set<Int> {
  val pm = c.packageManager
  val out = mutableSetOf<Int>()
  for (pkg in wifi(c) + mobile(c)) {
   try { out.add(pm.getApplicationInfo(pkg, 0).uid) } catch (e: Exception) {}
  }
  return out
 }
}
