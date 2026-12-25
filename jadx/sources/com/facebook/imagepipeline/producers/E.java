package com.facebook.imagepipeline.producers;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class E implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f28766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0 f28767b;

    public E(h0 h0Var, g0 g0Var) {
        this.f28766a = h0Var;
        this.f28767b = g0Var;
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void b(e0 e0Var, String str, boolean z10) {
        p026bb.n.g(e0Var, "context");
        h0 h0Var = this.f28766a;
        if (h0Var != null) {
            h0Var.i(e0Var.getId(), str, z10);
        }
        g0 g0Var = this.f28767b;
        if (g0Var != null) {
            g0Var.b(e0Var, str, z10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void c(e0 e0Var, String str, Map map) {
        p026bb.n.g(e0Var, "context");
        h0 h0Var = this.f28766a;
        if (h0Var != null) {
            h0Var.h(e0Var.getId(), str, map);
        }
        g0 g0Var = this.f28767b;
        if (g0Var != null) {
            g0Var.c(e0Var, str, map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void d(e0 e0Var, String str) {
        p026bb.n.g(e0Var, "context");
        h0 h0Var = this.f28766a;
        if (h0Var != null) {
            h0Var.b(e0Var.getId(), str);
        }
        g0 g0Var = this.f28767b;
        if (g0Var != null) {
            g0Var.d(e0Var, str);
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public boolean f(e0 e0Var, String str) {
        p026bb.n.g(e0Var, "context");
        h0 h0Var = this.f28766a;
        Boolean boolValueOf = h0Var != null ? Boolean.valueOf(h0Var.c(e0Var.getId())) : null;
        if (!p026bb.n.c(boolValueOf, Boolean.TRUE)) {
            g0 g0Var = this.f28767b;
            boolValueOf = g0Var != null ? Boolean.valueOf(g0Var.f(e0Var, str)) : null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void h(e0 e0Var, String str, String str2) {
        p026bb.n.g(e0Var, "context");
        h0 h0Var = this.f28766a;
        if (h0Var != null) {
            h0Var.j(e0Var.getId(), str, str2);
        }
        g0 g0Var = this.f28767b;
        if (g0Var != null) {
            g0Var.h(e0Var, str, str2);
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void j(e0 e0Var, String str, Map map) {
        p026bb.n.g(e0Var, "context");
        h0 h0Var = this.f28766a;
        if (h0Var != null) {
            h0Var.d(e0Var.getId(), str, map);
        }
        g0 g0Var = this.f28767b;
        if (g0Var != null) {
            g0Var.j(e0Var, str, map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void k(e0 e0Var, String str, Throwable th, Map map) {
        p026bb.n.g(e0Var, "context");
        h0 h0Var = this.f28766a;
        if (h0Var != null) {
            h0Var.f(e0Var.getId(), str, th, map);
        }
        g0 g0Var = this.f28767b;
        if (g0Var != null) {
            g0Var.k(e0Var, str, th, map);
        }
    }
}
