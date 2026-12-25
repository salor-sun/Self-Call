package I6;

/* JADX INFO: loaded from: classes2.dex */
class j extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f7595h = e.a("IHDR");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f7596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f7597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f7598g = new byte[5];

    j() {
    }

    @Override // I6.e
    void b(J6.a aVar) {
        this.f7596e = aVar.c();
        this.f7597f = aVar.c();
        byte[] bArr = this.f7598g;
        aVar.read(bArr, 0, bArr.length);
    }
}
