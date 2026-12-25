package p326x2;

import G1.H;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f45118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f45119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f45120c;

    private a(long j10, byte[] bArr, long j11) {
        this.f45118a = j11;
        this.f45119b = j10;
        this.f45120c = bArr;
    }

    static a d(H h10, int i10, long j10) {
        long jO = h10.O();
        int i11 = i10 - 4;
        byte[] bArr = new byte[i11];
        h10.q(bArr, 0, i11);
        return new a(jO, bArr, j10);
    }

    @Override // p326x2.b
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f45118a + ", identifier= " + this.f45119b + " }";
    }
}
