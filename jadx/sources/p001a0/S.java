package p001a0;

import Z.g;

/* JADX INFO: loaded from: classes.dex */
public interface S {
    static /* synthetic */ void d(S s10, g gVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = Y.f19736a.b();
        }
        s10.n(gVar, i10);
    }

    static /* synthetic */ void e(S s10, o0 o0Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = Y.f19736a.b();
        }
        s10.a(o0Var, i10);
    }

    void a(o0 o0Var, int i10);

    void b(float f10, float f11, float f12, float f13, int i10);

    void c(float f10, float f11, float f12, float f13, float f14, float f15, m0 m0Var);

    void f(float f10, float f11);

    void g();

    void h(long j10, float f10, m0 m0Var);

    void i();

    void j(float f10, float f11, float f12, float f13, m0 m0Var);

    void k(o0 o0Var, m0 m0Var);

    void l();

    void m();

    default void n(g gVar, int i10) {
        b(gVar.e(), gVar.h(), gVar.f(), gVar.c(), i10);
    }
}
