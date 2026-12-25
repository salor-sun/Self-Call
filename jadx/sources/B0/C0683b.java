package B0;

/* JADX INFO: renamed from: B0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0683b implements x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f950b;

    public C0683b(int i10) {
        this.f950b = i10;
    }

    @Override // B0.x
    public r c(r rVar) {
        int i10 = this.f950b;
        return (i10 == 0 || i10 == Integer.MAX_VALUE) ? rVar : new r(p111hb.g.m(rVar.l() + this.f950b, 1, 1000));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0683b) && this.f950b == ((C0683b) obj).f950b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f950b);
    }

    public String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.f950b + ')';
    }
}
