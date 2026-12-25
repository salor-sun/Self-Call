package p336xc;

import Qa.a;
import Qa.e;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class I0 extends a implements InterfaceC3173w0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final I0 f45301r = new I0();

    private I0() {
        super(InterfaceC3173w0.f45394o);
    }

    @Override // p336xc.InterfaceC3173w0
    public InterfaceC3136d0 E(boolean z10, boolean z11, Function1 function1) {
        return J0.f45303q;
    }

    @Override // p336xc.InterfaceC3173w0
    public CancellationException J() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p336xc.InterfaceC3173w0
    public Object N0(e eVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // p336xc.InterfaceC3173w0
    public InterfaceC3166t P(InterfaceC3170v interfaceC3170v) {
        return J0.f45303q;
    }

    @Override // p336xc.InterfaceC3173w0
    public InterfaceC3136d0 S(Function1 function1) {
        return J0.f45303q;
    }

    @Override // p336xc.InterfaceC3173w0
    public boolean b() {
        return true;
    }

    @Override // p336xc.InterfaceC3173w0
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // p336xc.InterfaceC3173w0
    public void j(CancellationException cancellationException) {
    }
}
