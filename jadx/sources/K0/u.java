package K0;

/* JADX INFO: loaded from: classes.dex */
final class u implements L0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f8104a;

    public u(float f10) {
        this.f8104a = f10;
    }

    @Override // L0.a
    public float a(float f10) {
        return f10 / this.f8104a;
    }

    @Override // L0.a
    public float b(float f10) {
        return f10 * this.f8104a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && Float.compare(this.f8104a, ((u) obj).f8104a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f8104a);
    }

    public String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.f8104a + ')';
    }
}
