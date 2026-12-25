package p198o0;

import G.AbstractC0802a;

/* JADX INFO: loaded from: classes.dex */
public final class H0 extends AbstractC0802a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f39964e = AbstractC0802a.f5775d;

    public H0(I i10) {
        super(i10);
    }

    @Override // G.InterfaceC0811d
    public void b(int i10, int i11) {
        ((I) a()).n1(i10, i11);
    }

    @Override // G.InterfaceC0811d
    public void c(int i10, int i11, int i12) {
        ((I) a()).d1(i10, i11, i12);
    }

    @Override // G.InterfaceC0811d
    public void f() {
        super.f();
        n0 n0VarV0 = ((I) l()).v0();
        if (n0VarV0 != null) {
            n0VarV0.C();
        }
    }

    @Override // G.InterfaceC0811d
    public void i() {
        ((I) a()).g1();
    }

    @Override // G.AbstractC0802a
    protected void m() {
        ((I) l()).m1();
    }

    @Override // G.InterfaceC0811d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void g(int i10, I i11) {
        ((I) a()).K0(i10, i11);
    }

    @Override // G.InterfaceC0811d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void e(int i10, I i11) {
    }
}
