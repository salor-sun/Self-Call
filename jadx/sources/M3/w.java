package M3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class w implements F3.v, F3.r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Resources f9624q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final F3.v f9625r;

    private w(Resources resources, F3.v vVar) {
        this.f9624q = (Resources) Z3.k.d(resources);
        this.f9625r = (F3.v) Z3.k.d(vVar);
    }

    public static F3.v d(Resources resources, F3.v vVar) {
        if (vVar == null) {
            return null;
        }
        return new w(resources, vVar);
    }

    @Override // F3.v
    public int a() {
        return this.f9625r.a();
    }

    @Override // F3.v
    public Class b() {
        return BitmapDrawable.class;
    }

    @Override // F3.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f9624q, (Bitmap) this.f9625r.get());
    }

    @Override // F3.r
    public void initialize() {
        F3.v vVar = this.f9625r;
        if (vVar instanceof F3.r) {
            ((F3.r) vVar).initialize();
        }
    }

    @Override // F3.v
    public void recycle() {
        this.f9625r.recycle();
    }
}
