package G;

/* JADX INFO: renamed from: G.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0805b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5795a;

    public C0805b(int i10) {
        this.f5795a = i10;
    }

    public final int a() {
        return this.f5795a;
    }

    public final boolean b() {
        return this.f5795a != Integer.MIN_VALUE;
    }

    public final void c(int i10) {
        this.f5795a = i10;
    }

    public final int d(A1 a10) {
        return a10.b(this);
    }

    public final int e(D1 d10) {
        return d10.C(this);
    }

    public String toString() {
        return super.toString() + "{ location = " + this.f5795a + " }";
    }
}
