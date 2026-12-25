package Cc;

import p336xc.AbstractC3129a;

/* JADX INFO: loaded from: classes2.dex */
public class z extends AbstractC3129a implements Sa.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Qa.e f2659t;

    public z(Qa.i iVar, Qa.e eVar) {
        super(iVar, true, true);
        this.f2659t = eVar;
    }

    @Override // p336xc.AbstractC3129a
    protected void X0(Object obj) {
        Qa.e eVar = this.f2659t;
        eVar.H(p336xc.D.a(obj, eVar));
    }

    @Override // Sa.e
    public final Sa.e f() {
        Qa.e eVar = this.f2659t;
        if (eVar instanceof Sa.e) {
            return (Sa.e) eVar;
        }
        return null;
    }

    @Override // p336xc.C0
    protected final boolean o0() {
        return true;
    }

    @Override // p336xc.C0
    protected void p(Object obj) {
        AbstractC0711i.b(Ra.b.c(this.f2659t), p336xc.D.a(obj, this.f2659t));
    }
}
