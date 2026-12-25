package com.swmansion.rnscreens;

/* JADX INFO: renamed from: com.swmansion.rnscreens.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2311h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.fragment.app.i f33641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p028c.v f33642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33644d;

    public C2311h(androidx.fragment.app.i iVar, p028c.v vVar) {
        p026bb.n.g(iVar, "fragment");
        p026bb.n.g(vVar, "onBackPressedCallback");
        this.f33641a = iVar;
        this.f33642b = vVar;
        this.f33644d = true;
    }

    public final boolean a() {
        return this.f33644d;
    }

    public final void b() {
        p028c.w wVarN;
        if (this.f33643c || !this.f33644d) {
            return;
        }
        androidx.fragment.app.j jVarB = this.f33641a.B();
        if (jVarB != null && (wVarN = jVarB.n()) != null) {
            wVarN.h(this.f33641a, this.f33642b);
        }
        this.f33643c = true;
    }

    public final void c() {
        if (this.f33643c) {
            this.f33642b.h();
            this.f33643c = false;
        }
    }

    public final void d(boolean z10) {
        this.f33644d = z10;
    }
}
