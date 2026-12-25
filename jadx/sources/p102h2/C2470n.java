package p102h2;

import D1.C0739v;
import D1.InterfaceC0730l;
import G1.H;
import java.io.EOFException;

/* JADX INFO: renamed from: h2.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2470n implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f37023a = new byte[4096];

    @Override // p102h2.O
    public int d(InterfaceC0730l interfaceC0730l, int i10, boolean z10, int i11) throws EOFException {
        int i12 = interfaceC0730l.read(this.f37023a, 0, Math.min(this.f37023a.length, i10));
        if (i12 != -1) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p102h2.O
    public void g(H h10, int i10, int i11) {
        h10.c0(i10);
    }

    @Override // p102h2.O
    public void e(C0739v c0739v) {
    }

    @Override // p102h2.O
    public void a(long j10, int i10, int i11, int i12, O.a aVar) {
    }
}
