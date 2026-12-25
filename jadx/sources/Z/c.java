package Z;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f19045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f19046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f19047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f19048d;

    public c(float f10, float f11, float f12, float f13) {
        this.f19045a = f10;
        this.f19046b = f11;
        this.f19047c = f12;
        this.f19048d = f13;
    }

    public final float a() {
        return this.f19048d;
    }

    public final float b() {
        return this.f19045a;
    }

    public final float c() {
        return this.f19047c;
    }

    public final float d() {
        return this.f19046b;
    }

    public final void e(float f10, float f11, float f12, float f13) {
        this.f19045a = Math.max(f10, this.f19045a);
        this.f19046b = Math.max(f11, this.f19046b);
        this.f19047c = Math.min(f12, this.f19047c);
        this.f19048d = Math.min(f13, this.f19048d);
    }

    public final boolean f() {
        return (this.f19045a >= this.f19047c) | (this.f19046b >= this.f19048d);
    }

    public final void g(float f10, float f11, float f12, float f13) {
        this.f19045a = f10;
        this.f19046b = f11;
        this.f19047c = f12;
        this.f19048d = f13;
    }

    public final void h(float f10) {
        this.f19048d = f10;
    }

    public final void i(float f10) {
        this.f19045a = f10;
    }

    public final void j(float f10) {
        this.f19047c = f10;
    }

    public final void k(float f10) {
        this.f19046b = f10;
    }

    public final void l(float f10, float f11) {
        this.f19045a += f10;
        this.f19046b += f11;
        this.f19047c += f10;
        this.f19048d += f11;
    }

    public final void m(long j10) {
        l(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public String toString() {
        return "MutableRect(" + b.a(this.f19045a, 1) + ", " + b.a(this.f19046b, 1) + ", " + b.a(this.f19047c, 1) + ", " + b.a(this.f19048d, 1) + ')';
    }
}
