package com.blade.launcher

import android.content.Context
import android.graphics.Typeface

object BladeFont {
    private var tf: Typeface? = null
    fun get(ctx: Context): Typeface? {
        if (tf == null) tf = try { Typeface.createFromAsset(ctx.assets, "blade_font.ttf") } catch (_: Exception) { null }
        return tf
    }
}
