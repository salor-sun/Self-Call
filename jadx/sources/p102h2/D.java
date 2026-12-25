package p102h2;

import G1.H;
import java.io.EOFException;
import p298v2.h;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f36846a = new H(10);

    public D1.H a(InterfaceC2473q interfaceC2473q, h.a aVar) throws Throwable {
        D1.H hE = null;
        int i10 = 0;
        while (true) {
            try {
                interfaceC2473q.o(this.f36846a.f(), 0, 10);
                this.f36846a.b0(0);
                if (this.f36846a.P() != 4801587) {
                    break;
                }
                this.f36846a.c0(3);
                int iL = this.f36846a.L();
                int i11 = iL + 10;
                if (hE == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.f36846a.f(), 0, bArr, 0, 10);
                    interfaceC2473q.o(bArr, 10, iL);
                    hE = new h(aVar).e(bArr, i11);
                } else {
                    interfaceC2473q.k(iL);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        interfaceC2473q.d();
        interfaceC2473q.k(i10);
        return hE;
    }
}
