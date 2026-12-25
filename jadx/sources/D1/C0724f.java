package D1;

/* JADX INFO: renamed from: D1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0724f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3222b;

    public C0724f(int i10, float f10) {
        this.f3221a = i10;
        this.f3222b = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0724f.class == obj.getClass()) {
            C0724f c0724f = (C0724f) obj;
            if (this.f3221a == c0724f.f3221a && Float.compare(c0724f.f3222b, this.f3222b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f3221a) * 31) + Float.floatToIntBits(this.f3222b);
    }
}
