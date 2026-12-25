package p130j2;

import G1.H;

/* JADX INFO: loaded from: classes.dex */
final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37998d;

    private c(int i10, int i11, int i12, int i13) {
        this.f37995a = i10;
        this.f37996b = i11;
        this.f37997c = i12;
        this.f37998d = i13;
    }

    public static c b(H h10) {
        int iZ = h10.z();
        h10.c0(8);
        int iZ2 = h10.z();
        int iZ3 = h10.z();
        h10.c0(4);
        int iZ4 = h10.z();
        h10.c0(12);
        return new c(iZ, iZ2, iZ3, iZ4);
    }

    public boolean a() {
        return (this.f37996b & 16) == 16;
    }

    @Override // p130j2.a
    public int getType() {
        return 1751742049;
    }
}
