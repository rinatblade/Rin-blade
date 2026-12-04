package com.blade.launcher

import android.content.Context
import android.content.Intent
import android.content.pm.ResolveInfo
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AppsAdapter(private val ctx: Context, private val items: List<ResolveInfo>) :
    RecyclerView.Adapter<AppsAdapter.Holder>() {

    class Holder(v: View) : RecyclerView.ViewHolder(v) {
        val icon: ImageView = v.findViewById(R.id.appIcon)
        val name: TextView = v.findViewById(R.id.appName)
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        Holder(LayoutInflater.from(ctx).inflate(R.layout.item_app, p, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(h: Holder, pos: Int) {
        val pm = ctx.packageManager
        val app = items[pos]
        val pkg = app.activityInfo.packageName
        val bladeIcon = bladeIconFor(pkg)
        if (bladeIcon != 0) h.icon.setImageResource(bladeIcon) else h.icon.setImageDrawable(app.loadIcon(pm))
        BladeFont.get(ctx)?.let { h.name.typeface = it }
        h.name.text = app.loadLabel(pm)
        h.itemView.setOnClickListener {
            pm.getLaunchIntentForPackage(app.activityInfo.packageName)?.let { ctx.startActivity(it) }
        }
    }

    private fun bladeIconFor(p: String): Int {
        val k = p.lowercase()
        return when {
            k.contains("whatsapp") -> R.drawable.ic_whatsapp
            k.contains("instagram") -> R.drawable.ic_instagram
            k.contains("youtube") && !k.contains("music") -> R.drawable.ic_youtube
            k.contains("telegram") -> R.drawable.ic_telegram
            k.contains("tiktok") || k.contains("musically") || k.contains("trill") -> R.drawable.ic_tiktok
            k == "com.google.android.gm" -> R.drawable.ic_gmail
            k.contains("chrome") -> R.drawable.ic_chrome
            k == "com.android.vending" -> R.drawable.ic_playstore
            k.contains("documentsui") || k.contains("filemanager") || k.contains("files") -> R.drawable.ic_files
            k.contains("dialer") || k.contains("incallui") || k.endsWith(".phone") -> R.drawable.ic_phone
            k.contains("messaging") || k.contains("mms") || k.contains("sms") || k.contains("messages") -> R.drawable.ic_messages
            k.contains("camera") -> R.drawable.ic_camera
            k.contains("browser") -> R.drawable.ic_browser
            k.contains("gallery") || k.contains("photos") -> R.drawable.ic_gallery
            k.contains("music") || k.contains("player") -> R.drawable.ic_music
            k.contains("settings") -> R.drawable.ic_settings
            k.contains("clock") -> R.drawable.ic_clock
            k.contains("maps") -> R.drawable.ic_maps
            else -> 0
        }
    }

    companion object {
        fun load(ctx: Context): List<ResolveInfo> {
            val pm = ctx.packageManager
            val i = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
            return pm.queryIntentActivities(i, 0)
                .filter { it.activityInfo.packageName != ctx.packageName }
                .sortedBy { it.loadLabel(pm).toString().lowercase() }
        }
    }
}
