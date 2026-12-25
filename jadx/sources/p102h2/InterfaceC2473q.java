package p102h2;

import D1.InterfaceC0730l;

/* JADX INFO: renamed from: h2.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2473q extends InterfaceC0730l {
    int a(int i10);

    boolean b(int i10, boolean z10);

    boolean c(byte[] bArr, int i10, int i11, boolean z10);

    void d();

    boolean e(byte[] bArr, int i10, int i11, boolean z10);

    long getLength();

    long getPosition();

    long j();

    void k(int i10);

    int l(byte[] bArr, int i10, int i11);

    void m(int i10);

    boolean n(int i10, boolean z10);

    void o(byte[] bArr, int i10, int i11);

    @Override // D1.InterfaceC0730l
    int read(byte[] bArr, int i10, int i11);

    void readFully(byte[] bArr, int i10, int i11);
}
