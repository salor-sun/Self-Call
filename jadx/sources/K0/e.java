package K0;

/* JADX INFO: loaded from: classes.dex */
final class e implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f8070q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f8071r;

    public e(float f10, float f11) {
        this.f8070q = f10;
        this.f8071r = f11;
    }

    @Override // K0.l
    public float P0() {
        return this.f8071r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f8070q, eVar.f8070q) == 0 && Float.compare(this.f8071r, eVar.f8071r) == 0;
    }

    @Override // K0.d
    public float getDensity() {
        return this.f8070q;
    }

    public int hashCode() {
        return (Float.hashCode(this.f8070q) * 31) + Float.hashCode(this.f8071r);
    }

    public String toString() {
        return "DensityImpl(density=" + this.f8070q + ", fontScale=" + this.f8071r + ')';
    }
}
