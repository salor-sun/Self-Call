package O3;

import F3.v;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f12251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G3.b f12252b;

    private static final class a implements v {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final AnimatedImageDrawable f12253q;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f12253q = animatedImageDrawable;
        }

        @Override // F3.v
        public int a() {
            return this.f12253q.getIntrinsicWidth() * this.f12253q.getIntrinsicHeight() * Z3.l.j(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // F3.v
        public Class b() {
            return Drawable.class;
        }

        @Override // F3.v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f12253q;
        }

        @Override // F3.v
        public void recycle() {
            this.f12253q.stop();
            this.f12253q.clearAnimationCallbacks();
        }
    }

    private static final class b implements D3.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f12254a;

        b(h hVar) {
            this.f12254a = hVar;
        }

        @Override // D3.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public v b(ByteBuffer byteBuffer, int i10, int i11, D3.h hVar) {
            return this.f12254a.b(ImageDecoder.createSource(byteBuffer), i10, i11, hVar);
        }

        @Override // D3.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ByteBuffer byteBuffer, D3.h hVar) {
            return this.f12254a.d(byteBuffer);
        }
    }

    private static final class c implements D3.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f12255a;

        c(h hVar) {
            this.f12255a = hVar;
        }

        @Override // D3.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public v b(InputStream inputStream, int i10, int i11, D3.h hVar) {
            return this.f12255a.b(ImageDecoder.createSource(Z3.a.b(inputStream)), i10, i11, hVar);
        }

        @Override // D3.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(InputStream inputStream, D3.h hVar) {
            return this.f12255a.c(inputStream);
        }
    }

    private h(List list, G3.b bVar) {
        this.f12251a = list;
        this.f12252b = bVar;
    }

    public static D3.j a(List list, G3.b bVar) {
        return new b(new h(list, bVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }

    public static D3.j f(List list, G3.b bVar) {
        return new c(new h(list, bVar));
    }

    v b(ImageDecoder.Source source, int i10, int i11, D3.h hVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new L3.f(i10, i11, hVar));
        if (O3.b.a(drawableDecodeDrawable)) {
            return new a(O3.c.a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    boolean c(InputStream inputStream) {
        return e(com.bumptech.glide.load.a.f(this.f12251a, inputStream, this.f12252b));
    }

    boolean d(ByteBuffer byteBuffer) {
        return e(com.bumptech.glide.load.a.g(this.f12251a, byteBuffer));
    }
}
