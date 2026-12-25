package G;

/* JADX INFO: loaded from: classes.dex */
public interface R0 extends J.f, I, E {

    public interface a extends J.f.a {
        @Override // J.f.a
        R0 build();
    }

    @Override // J.f
    a builder();

    @Override // G.E
    default Object f(D d10) {
        return J.b(this, d10);
    }

    R0 j(D d10, h2 h2Var);
}
