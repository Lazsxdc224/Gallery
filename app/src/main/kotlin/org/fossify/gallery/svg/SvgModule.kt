
package org.fossify.gallery.svg

import android.content.Context
import android.graphics.drawable.PictureDrawable

import com.bumptech.glide.Glide
import com.bumptech.glide.GlideBuilder
import com.bumptech.glide.Registry
import com.bumptech.glide.annotation.GlideModule
import com.bumptech.glide.load.engine.cache.DiskLruCacheFactory
import com.bumptech.glide.module.AppGlideModule
import com.caverock.androidsvg.SVG

import java.io.File
import java.io.InputStream

@GlideModule
class SvgModule : AppGlideModule() {
    override fun applyOptions(context: Context, builder: GlideBuilder) {
        val customCacheDir = File(context.noBackupFilesDir, "previews_v1").apply { mkdirs() }
        val cacheSize = 6L * 1024L * 1024L * 1024L // 6GB

        builder.setDiskCache(
            DiskLruCacheFactory(
                object : DiskLruCacheFactory.CacheDirectoryGetter {
                    override fun getCacheDirectory(): File = customCacheDir
                },
                cacheSize
            )
        )
    }

    override fun registerComponents(context: Context, glide: Glide, registry: Registry) {
        registry.register(
            SVG::class.java,
            PictureDrawable::class.java,
            SvgDrawableTranscoder()
        ).append(
            InputStream::class.java,
            SVG::class.java,
            SvgDecoder()
        )
    }

    override fun isManifestParsingEnabled() = false
}
