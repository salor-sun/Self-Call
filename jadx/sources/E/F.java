package E;

/* JADX INFO: loaded from: classes.dex */
public final class F implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f3834a;

    public F(float f10) {
        this.f3834a = f10;
    }

    @Override // E.a0
    public float a(K0.d dVar, float f10, float f11) {
        p026bb.n.g(dVar, "<this>");
        return M0.b.b(f10, f11, this.f3834a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof F) && p026bb.n.c(Float.valueOf(this.f3834a), Float.valueOf(((F) obj).f3834a));
    }

    public int hashCode() {
        return Float.hashCode(this.f3834a);
    }

    public String toString() {
        return "FractionalThreshold(fraction=" + this.f3834a + ')';
    }
}
