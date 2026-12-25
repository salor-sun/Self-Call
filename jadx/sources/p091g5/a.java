package p091g5;

import android.graphics.Bitmap;
import p026bb.n;
import p133j5.C2563a;
import p245r5.i;
import p357z5.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f35810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2563a f35811b;

    public a(i iVar, C2563a c2563a) {
        n.g(iVar, "bitmapPool");
        n.g(c2563a, "closeableReferenceFactory");
        this.f35810a = iVar;
        this.f35811b = c2563a;
    }

    @Override // p091g5.d
    public p188n4.a d(int i10, int i11, Bitmap.Config config) {
        n.g(config, "bitmapConfig");
        Bitmap bitmap = (Bitmap) this.f35810a.get(c.i(i10, i11, config));
        if (bitmap.getAllocationByteCount() < i10 * i11 * c.h(config)) {
            throw new IllegalStateException("Check failed.");
        }
        bitmap.reconfigure(i10, i11, config);
        p188n4.a aVarC = this.f35811b.c(bitmap, this.f35810a);
        n.f(aVarC, "create(...)");
        return aVarC;
    }
}
