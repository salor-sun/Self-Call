package E;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f3836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f3837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f3838c;

    public H(float f10, float f11, float f12) {
        this.f3836a = f10;
        this.f3837b = f11;
        this.f3838c = f12;
    }

    public final float a(float f10) {
        float f11 = f10 < 0.0f ? this.f3837b : this.f3838c;
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return (this.f3836a / f11) * ((float) Math.sin((p111hb.g.l(f10 / this.f3836a, -1.0f, 1.0f) * 3.1415927f) / 2));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h10 = (H) obj;
        return this.f3836a == h10.f3836a && this.f3837b == h10.f3837b && this.f3838c == h10.f3838c;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f3836a) * 31) + Float.hashCode(this.f3837b)) * 31) + Float.hashCode(this.f3838c);
    }

    public String toString() {
        return "ResistanceConfig(basis=" + this.f3836a + ", factorAtMin=" + this.f3837b + ", factorAtMax=" + this.f3838c + ')';
    }
}
