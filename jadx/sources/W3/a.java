package W3;

import Z3.l;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f18206q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f18207r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private V3.c f18208s;

    public a() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // W3.d
    public final V3.c b() {
        return this.f18208s;
    }

    @Override // W3.d
    public final void e(c cVar) {
        cVar.c(this.f18206q, this.f18207r);
    }

    @Override // W3.d
    public final void m(V3.c cVar) {
        this.f18208s = cVar;
    }

    public a(int i10, int i11) {
        if (l.u(i10, i11)) {
            this.f18206q = i10;
            this.f18207r = i11;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11);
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
    public final void h(c cVar) {
    }

    @Override // W3.d
    public void j(Drawable drawable) {
    }
}
