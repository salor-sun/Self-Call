package M3;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class f implements F3.v, F3.r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Bitmap f9567q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final G3.d f9568r;

    public f(Bitmap bitmap, G3.d dVar) {
        this.f9567q = (Bitmap) Z3.k.e(bitmap, "Bitmap must not be null");
        this.f9568r = (G3.d) Z3.k.e(dVar, "BitmapPool must not be null");
    }

    public static f d(Bitmap bitmap, G3.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new f(bitmap, dVar);
    }

    @Override // F3.v
    public int a() {
        return Z3.l.i(this.f9567q);
    }

    @Override // F3.v
    public Class b() {
        return Bitmap.class;
    }

    @Override // F3.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f9567q;
    }

    @Override // F3.r
    public void initialize() {
        this.f9567q.prepareToDraw();
    }

    @Override // F3.v
    public void recycle() {
        this.f9568r.c(this.f9567q);
    }
}
