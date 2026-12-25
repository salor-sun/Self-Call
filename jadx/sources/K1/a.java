package K1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f8116q;

    public final void j(int i10) {
        this.f8116q = i10 | this.f8116q;
    }

    public void l() {
        this.f8116q = 0;
    }

    protected final boolean m(int i10) {
        return (this.f8116q & i10) == i10;
    }

    public final boolean n() {
        return m(268435456);
    }

    public final boolean o() {
        return m(4);
    }

    public final boolean p() {
        return m(134217728);
    }

    public final boolean q() {
        return m(1);
    }

    public final boolean r() {
        return m(536870912);
    }

    public final boolean s() {
        return m(67108864);
    }

    public final void w(int i10) {
        this.f8116q = i10;
    }
}
