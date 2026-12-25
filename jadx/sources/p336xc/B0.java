package p336xc;

import Cc.C0717o;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B0 extends C0717o implements InterfaceC3136d0, InterfaceC3163r0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0 f45273t;

    @Override // p336xc.InterfaceC3136d0
    public void a() {
        v().H0(this);
    }

    @Override // p336xc.InterfaceC3163r0
    public boolean b() {
        return true;
    }

    @Override // p336xc.InterfaceC3163r0
    public H0 c() {
        return null;
    }

    @Override // Cc.C0717o
    public String toString() {
        return S.a(this) + '@' + S.b(this) + "[job@" + S.b(v()) + ']';
    }

    public final C0 v() {
        C0 c10 = this.f45273t;
        if (c10 != null) {
            return c10;
        }
        n.t("job");
        return null;
    }

    public abstract boolean w();

    public abstract void x(Throwable th);

    public final void y(C0 c10) {
        this.f45273t = c10;
    }
}
