package K0;

/* JADX INFO: loaded from: classes.dex */
final class g implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f8072q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f8073r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final L0.a f8074s;

    public g(float f10, float f11, L0.a aVar) {
        this.f8072q = f10;
        this.f8073r = f11;
        this.f8074s = aVar;
    }

    @Override // K0.l
    public long M(float f10) {
        return w.c(this.f8074s.a(f10));
    }

    @Override // K0.l
    public float O(long j10) {
        if (x.g(v.g(j10), x.f8109b.b())) {
            return h.j(this.f8074s.b(v.h(j10)));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // K0.l
    public float P0() {
        return this.f8073r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f8072q, gVar.f8072q) == 0 && Float.compare(this.f8073r, gVar.f8073r) == 0 && p026bb.n.c(this.f8074s, gVar.f8074s);
    }

    @Override // K0.d
    public float getDensity() {
        return this.f8072q;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f8072q) * 31) + Float.hashCode(this.f8073r)) * 31) + this.f8074s.hashCode();
    }

    public String toString() {
        return "DensityWithConverter(density=" + this.f8072q + ", fontScale=" + this.f8073r + ", converter=" + this.f8074s + ')';
    }
}
