package p219p7;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class S extends j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractC2796c f41213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f41214c;

    public S(AbstractC2796c abstractC2796c, int i10) {
        this.f41213b = abstractC2796c;
        this.f41214c = i10;
    }

    @Override // p219p7.InterfaceC2803j
    public final void o0(int i10, IBinder iBinder, Bundle bundle) {
        AbstractC2807n.g(this.f41213b, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f41213b.L(i10, iBinder, bundle, this.f41214c);
        this.f41213b = null;
    }

    @Override // p219p7.InterfaceC2803j
    public final void r1(int i10, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // p219p7.InterfaceC2803j
    public final void s0(int i10, IBinder iBinder, W w10) {
        AbstractC2796c abstractC2796c = this.f41213b;
        AbstractC2807n.g(abstractC2796c, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        AbstractC2807n.f(w10);
        abstractC2796c.S(w10);
        o0(i10, iBinder, w10.f41220q);
    }
}
