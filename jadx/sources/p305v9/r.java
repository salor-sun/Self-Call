package p305v9;

import Ma.D;
import V3.c;
import W3.d;
import X3.b;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.l;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.enums.ContentFit;
import java.lang.ref.WeakReference;
import p018b3.a;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private y f44745A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference f44746q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f44747r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f44748s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f44749t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f44750u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f44751v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f44752w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f44753x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ContentFit f44754y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private c f44755z;

    public r(WeakReference weakReference) {
        n.g(weakReference, "imageViewHolder");
        this.f44746q = weakReference;
        this.f44749t = -1;
        this.f44750u = -1;
        this.f44751v = -1;
        this.f44752w = -1;
        this.f44753x = -1;
        this.f44745A = new y(weakReference);
    }

    private final void l() {
        synchronized (this) {
            if (this.f44753x >= 0) {
                B b10 = B.f44626a;
                String strC = b10.c();
                String strA = b10.a();
                a.d("[" + strC + "] " + strA, this.f44753x);
                this.f44753x = -1;
            }
            D d10 = D.f10906a;
        }
    }

    public final void A(int i10) {
        this.f44749t = i10;
    }

    public final void B(int i10) {
        this.f44750u = i10;
    }

    public final void C(boolean z10) {
        this.f44748s = z10;
    }

    @Override // W3.d
    public c b() {
        return this.f44755z;
    }

    @Override // W3.d
    public void e(W3.c cVar) {
        n.g(cVar, "cb");
        if (this.f44746q.get() == null) {
            cVar.c(Integer.MIN_VALUE, Integer.MIN_VALUE);
        } else {
            this.f44745A.e(cVar);
        }
    }

    @Override // W3.d
    public void h(W3.c cVar) {
        n.g(cVar, "cb");
        this.f44745A.l(cVar);
    }

    public final void i(l lVar) {
        n.g(lVar, "requestManager");
        this.f44745A.d();
        lVar.p(this);
    }

    @Override // W3.d
    public void j(Drawable drawable) {
        l();
    }

    @Override // W3.d
    public void m(c cVar) {
        this.f44755z = cVar;
    }

    public final boolean n() {
        return this.f44747r;
    }

    public final ContentFit o() {
        return this.f44754y;
    }

    public final int p() {
        return this.f44751v;
    }

    public final int q() {
        return this.f44752w;
    }

    public final int r() {
        return this.f44749t;
    }

    public final int s() {
        return this.f44750u;
    }

    public final boolean t() {
        return this.f44748s;
    }

    @Override // W3.d
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void k(Drawable drawable, b bVar) {
        c cVarB;
        n.g(drawable, "resource");
        Object obj = this.f44746q.get();
        if (obj == null) {
            l();
            Log.w("ExpoImage", "The `ExpoImageViewWrapper` was deallocated, but the target wasn't canceled in time.");
            return;
        }
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) obj;
        c cVar = this.f44755z;
        boolean z10 = false;
        if (cVar instanceof ThumbnailRequestCoordinator) {
            ThumbnailRequestCoordinator thumbnailRequestCoordinator = cVar instanceof ThumbnailRequestCoordinator ? (ThumbnailRequestCoordinator) cVar : null;
            if (thumbnailRequestCoordinator != null && (cVarB = A.b(thumbnailRequestCoordinator)) != null && !cVarB.isComplete()) {
                z10 = true;
            }
        }
        if (!z10) {
            l();
        }
        expoImageViewWrapper.onResourceReady(this, drawable, z10);
    }

    public final void v(int i10) {
        l();
        synchronized (this) {
            this.f44753x = i10;
            D d10 = D.f10906a;
        }
    }

    public final void w(boolean z10) {
        this.f44747r = z10;
    }

    public final void x(ContentFit contentFit) {
        this.f44754y = contentFit;
    }

    public final void y(int i10) {
        this.f44751v = i10;
    }

    public final void z(int i10) {
        this.f44752w = i10;
    }

    @Override // S3.l
    public void a() {
    }

    @Override // S3.l
    public void c() {
    }

    @Override // S3.l
    public void d() {
    }

    @Override // W3.d
    public void f(Drawable drawable) {
    }

    @Override // W3.d
    public void g(Drawable drawable) {
    }
}
