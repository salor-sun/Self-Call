package com.facebook.imagepipeline.producers;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 extends p104h4.h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC2029n f28965r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final g0 f28966s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e0 f28967t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f28968u;

    public m0(InterfaceC2029n interfaceC2029n, g0 g0Var, e0 e0Var, String str) {
        p026bb.n.g(interfaceC2029n, "consumer");
        p026bb.n.g(g0Var, "producerListener");
        p026bb.n.g(e0Var, "producerContext");
        p026bb.n.g(str, "producerName");
        this.f28965r = interfaceC2029n;
        this.f28966s = g0Var;
        this.f28967t = e0Var;
        this.f28968u = str;
        g0Var.d(e0Var, str);
    }

    @Override // p104h4.h
    protected void d() {
        g0 g0Var = this.f28966s;
        e0 e0Var = this.f28967t;
        String str = this.f28968u;
        g0Var.c(e0Var, str, g0Var.f(e0Var, str) ? g() : null);
        this.f28965r.b();
    }

    @Override // p104h4.h
    protected void e(Exception exc) {
        p026bb.n.g(exc, "e");
        g0 g0Var = this.f28966s;
        e0 e0Var = this.f28967t;
        String str = this.f28968u;
        g0Var.k(e0Var, str, exc, g0Var.f(e0Var, str) ? h(exc) : null);
        this.f28965r.a(exc);
    }

    @Override // p104h4.h
    protected void f(Object obj) {
        g0 g0Var = this.f28966s;
        e0 e0Var = this.f28967t;
        String str = this.f28968u;
        g0Var.j(e0Var, str, g0Var.f(e0Var, str) ? i(obj) : null);
        this.f28965r.c(obj, 1);
    }

    protected Map g() {
        return null;
    }

    protected Map h(Exception exc) {
        return null;
    }

    protected Map i(Object obj) {
        return null;
    }
}
