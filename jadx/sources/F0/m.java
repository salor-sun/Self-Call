package F0;

import G.InterfaceC0877z0;
import G.W1;
import G.c2;

/* JADX INFO: loaded from: classes.dex */
final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c2 f4975a;

    public static final class a extends androidx.emoji2.text.f.AbstractC0326f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC0877z0 f4976q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ m f4977r;

        a(InterfaceC0877z0 interfaceC0877z0, m mVar) {
            this.f4976q = interfaceC0877z0;
            this.f4977r = mVar;
        }

        @Override // androidx.emoji2.text.f.AbstractC0326f
        public void a(Throwable th) {
            this.f4977r.f4975a = q.f4982a;
        }

        @Override // androidx.emoji2.text.f.AbstractC0326f
        public void b() {
            this.f4976q.setValue(Boolean.TRUE);
            this.f4977r.f4975a = new r(true);
        }
    }

    public m() {
        this.f4975a = androidx.emoji2.text.f.i() ? c() : null;
    }

    private final c2 c() {
        androidx.emoji2.text.f fVarC = androidx.emoji2.text.f.c();
        if (fVarC.e() == 1) {
            return new r(true);
        }
        InterfaceC0877z0 interfaceC0877z0D = W1.d(Boolean.FALSE, null, 2, null);
        fVarC.t(new a(interfaceC0877z0D, this));
        return interfaceC0877z0D;
    }

    @Override // F0.p
    public c2 a() {
        c2 c2Var = this.f4975a;
        if (c2Var != null) {
            p026bb.n.d(c2Var);
            return c2Var;
        }
        if (!androidx.emoji2.text.f.i()) {
            return q.f4982a;
        }
        c2 c2VarC = c();
        this.f4975a = c2VarC;
        p026bb.n.d(c2VarC);
        return c2VarC;
    }
}
