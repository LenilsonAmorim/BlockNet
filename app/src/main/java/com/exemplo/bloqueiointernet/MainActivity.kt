package com.exemplo.bloqueiointernet
import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
 override fun onCreate(s: Bundle?) {
  super.onCreate(s)
  setContentView(R.layout.activity_main)
  findViewById<android.widget.Button>(R.id.btnVpn).setOnClickListener {
   val i = VpnService.prepare(this)
   if (i != null) startActivityForResult(i, 100)
   else startService(Intent(this, BlockVpnService::class.java))
  }
 }
 override fun onActivityResult(rc: Int, res: Int, d: Intent?) {
  super.onActivityResult(rc, res, d)
  if (rc == 100 && res == RESULT_OK) startService(Intent(this, BlockVpnService::class.java))
 }
}
