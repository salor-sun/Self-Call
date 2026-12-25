package p102h2;

/* JADX INFO: loaded from: classes.dex */
public abstract class z implements InterfaceC2473q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2473q f37059a;

    public z(InterfaceC2473q interfaceC2473q) {
        this.f37059a = interfaceC2473q;
    }

    @Override // p102h2.InterfaceC2473q
    public int a(int i10) {
        return this.f37059a.a(i10);
    }

    @Override // p102h2.InterfaceC2473q
    public boolean b(int i10, boolean z10) {
        return this.f37059a.b(i10, z10);
    }

    @Override // p102h2.InterfaceC2473q
    public boolean c(byte[] bArr, int i10, int i11, boolean z10) {
        return this.f37059a.c(bArr, i10, i11, z10);
    }

    @Override // p102h2.InterfaceC2473q
    public void d() {
        this.f37059a.d();
    }

    @Override // p102h2.InterfaceC2473q
    public boolean e(byte[] bArr, int i10, int i11, boolean z10) {
        return this.f37059a.e(bArr, i10, i11, z10);
    }

    @Override // p102h2.InterfaceC2473q
    public long getLength() {
        return this.f37059a.getLength();
    }

    @Override // p102h2.InterfaceC2473q
    public long getPosition() {
        return this.f37059a.getPosition();
    }

    @Override // p102h2.InterfaceC2473q
    public long j() {
        return this.f37059a.j();
    }

    @Override // p102h2.InterfaceC2473q
    public void k(int i10) {
        this.f37059a.k(i10);
    }

    @Override // p102h2.InterfaceC2473q
    public int l(byte[] bArr, int i10, int i11) {
        return this.f37059a.l(bArr, i10, i11);
    }

    @Override // p102h2.InterfaceC2473q
    public void m(int i10) {
        this.f37059a.m(i10);
    }

    @Override // p102h2.InterfaceC2473q
    public boolean n(int i10, boolean z10) {
        return this.f37059a.n(i10, z10);
    }

    @Override // p102h2.InterfaceC2473q
    public void o(byte[] bArr, int i10, int i11) {
        this.f37059a.o(bArr, i10, i11);
    }

    @Override // p102h2.InterfaceC2473q, D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) {
        return this.f37059a.read(bArr, i10, i11);
    }

    @Override // p102h2.InterfaceC2473q
    public void readFully(byte[] bArr, int i10, int i11) {
        this.f37059a.readFully(bArr, i10, i11);
    }
}
