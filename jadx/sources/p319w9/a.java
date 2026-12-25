package p319w9;

import android.graphics.Bitmap;
import com.bumptech.glide.h;
import com.bumptech.glide.load.data.d;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f44977q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f44978r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f44979s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f44980t;

    public a(String str, int i10, int i11, float f10) {
        this.f44977q = str;
        this.f44978r = i10;
        this.f44979s = i11;
        this.f44980t = f10;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class a() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public D3.a d() {
        return D3.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(h hVar, d.a aVar) {
        n.g(hVar, "priority");
        n.g(aVar, "callback");
        Bitmap bitmapD = b.d(b.f44981a, this.f44977q, this.f44978r, this.f44979s, this.f44980t, false, 16, null);
        if (bitmapD == null) {
            aVar.c(new c(this.f44977q));
        } else {
            aVar.e(bitmapD);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
