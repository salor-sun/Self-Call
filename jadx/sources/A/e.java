package A;

import Z.k;

/* JADX INFO: loaded from: classes.dex */
final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6a;

    public e(float f10) {
        this.f6a = f10;
        if (f10 < 0.0f || f10 > 100.0f) {
            p323x.a.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // A.b
    public float a(long j10, K0.d dVar) {
        return k.h(j10) * (this.f6a / 100.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f6a, ((e) obj).f6a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f6a);
    }

    public String toString() {
        return "CornerSize(size = " + this.f6a + "%)";
    }
}
