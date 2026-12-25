package G;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends W0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P1 f5771b;

    public Z(P1 p10, p012ab.a aVar) {
        super(aVar);
        this.f5771b = p10;
    }

    @Override // G.W0
    public X0 c(Object obj) {
        return new X0(this, obj, obj == null, this.f5771b, null, null, true);
    }
}
