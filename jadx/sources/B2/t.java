package B2;

import D1.C0739v;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0739v f1205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long[] f1207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long[] f1208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1209k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final u[] f1210l;

    public t(int i10, int i11, long j10, long j11, long j12, long j13, C0739v c0739v, int i12, u[] uVarArr, int i13, long[] jArr, long[] jArr2) {
        this.f1199a = i10;
        this.f1200b = i11;
        this.f1201c = j10;
        this.f1202d = j11;
        this.f1203e = j12;
        this.f1204f = j13;
        this.f1205g = c0739v;
        this.f1206h = i12;
        this.f1210l = uVarArr;
        this.f1209k = i13;
        this.f1207i = jArr;
        this.f1208j = jArr2;
    }

    public t a(C0739v c0739v) {
        return new t(this.f1199a, this.f1200b, this.f1201c, this.f1202d, this.f1203e, this.f1204f, c0739v, this.f1206h, this.f1210l, this.f1209k, this.f1207i, this.f1208j);
    }

    public u b(int i10) {
        u[] uVarArr = this.f1210l;
        if (uVarArr == null) {
            return null;
        }
        return uVarArr[i10];
    }
}
