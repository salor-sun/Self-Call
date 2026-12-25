package F;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f4904a = K0.h.j(10);

    public static final float a(K0.d dVar, boolean z10, long j10) {
        p026bb.n.g(dVar, "$this$getRippleEndRadius");
        float fK = Z.e.k(Z.f.a(Z.k.i(j10), Z.k.g(j10))) / 2.0f;
        return z10 ? fK + dVar.S0(f4904a) : fK;
    }

    public static final float b(long j10) {
        return Math.max(Z.k.i(j10), Z.k.g(j10)) * 0.3f;
    }
}
