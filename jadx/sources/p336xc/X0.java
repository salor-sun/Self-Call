package p336xc;

import Qa.i;

/* JADX INFO: loaded from: classes2.dex */
public final class X0 extends J {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final X0 f45333s = new X0();

    private X0() {
    }

    @Override // p336xc.J
    public void V0(i iVar, Runnable runnable) {
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // p336xc.J
    public boolean W0(i iVar) {
        return false;
    }

    @Override // p336xc.J
    public J X0(int i10, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // p336xc.J
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
