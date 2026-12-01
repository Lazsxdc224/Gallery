package org.fossify.gallery.helpers
import android.content.Context
import com.bumptech.glide.GlideBuilder
import com.bumptech.glide.annotation.GlideModule
import com.bumptech.glide.load.engine.cache.DiskLruCacheFactory
import com.bumptech.glide.module.AppGlideModule
import java.io.File
@GlideModule
class CustomGlideModule : AppGlideModule() {
    override fun applyOptions(context: Context, builder: GlideBuilder) {
        val customCacheDir = File(context.filesDir, "thumb_cache")
        builder.setDiskCache(DiskLruCacheFactory(customCacheDir.absolutePath, Long.MAX_VALUE))
    }
}

