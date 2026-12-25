package F;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f4870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f4872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f4873d;

    public f(float f10, float f11, float f12, float f13) {
        this.f4870a = f10;
        this.f4871b = f11;
        this.f4872c = f12;
        this.f4873d = f13;
    }

    public final float a() {
        return this.f4870a;
    }

    public final float b() {
        return this.f4873d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f4870a == fVar.f4870a && this.f4871b == fVar.f4871b && this.f4872c == fVar.f4872c && this.f4873d == fVar.f4873d;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f4870a) * 31) + Float.hashCode(this.f4871b)) * 31) + Float.hashCode(this.f4872c)) * 31) + Float.hashCode(this.f4873d);
    }

    public String toString() {
        return "RippleAlpha(draggedAlpha=" + this.f4870a + ", focusedAlpha=" + this.f4871b + ", hoveredAlpha=" + this.f4872c + ", pressedAlpha=" + this.f4873d + ')';
    }
}
