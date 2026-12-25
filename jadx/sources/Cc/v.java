package Cc;

import p336xc.InterfaceC3136d0;
import p336xc.InterfaceC3153m;
import p336xc.U;
import p336xc.X;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends p336xc.J implements X {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final /* synthetic */ X f2655s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p336xc.J f2656t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f2657u;

    /* JADX WARN: Multi-variable type inference failed */
    public v(p336xc.J j10, String str) {
        X x10 = j10 instanceof X ? (X) j10 : null;
        this.f2655s = x10 == null ? U.a() : x10;
        this.f2656t = j10;
        this.f2657u = str;
    }

    @Override // p336xc.X
    public InterfaceC3136d0 B0(long j10, Runnable runnable, Qa.i iVar) {
        return this.f2655s.B0(j10, runnable, iVar);
    }

    @Override // p336xc.J
    public void V0(Qa.i iVar, Runnable runnable) {
        this.f2656t.V0(iVar, runnable);
    }

    @Override // p336xc.J
    public boolean W0(Qa.i iVar) {
        return this.f2656t.W0(iVar);
    }

    @Override // p336xc.X
    public void r0(long j10, InterfaceC3153m interfaceC3153m) {
        this.f2655s.r0(j10, interfaceC3153m);
    }

    @Override // p336xc.J
    public String toString() {
        return this.f2657u;
    }
}
