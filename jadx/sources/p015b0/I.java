package p015b0;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f26376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f26377b;

    public I(float f10, float f11) {
        this.f26376a = f10;
        this.f26377b = f11;
    }

    public final float a() {
        return this.f26376a;
    }

    public final float b() {
        return this.f26377b;
    }

    public final float[] c() {
        float f10 = this.f26376a;
        float f11 = this.f26377b;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return Float.compare(this.f26376a, i10.f26376a) == 0 && Float.compare(this.f26377b, i10.f26377b) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.f26376a) * 31) + Float.hashCode(this.f26377b);
    }

    public String toString() {
        return "WhitePoint(x=" + this.f26376a + ", y=" + this.f26377b + ')';
    }
}
