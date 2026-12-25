package A2;

import p102h2.C2465i;
import p102h2.F;

/* JADX INFO: loaded from: classes.dex */
final class a extends C2465i implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f48h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f49i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f50j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f51k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f52l;

    public a(long j10, long j11, F.a aVar, boolean z10) {
        this(j10, j11, aVar.f36862f, aVar.f36859c, z10);
    }

    @Override // A2.g
    public long c(long j10) {
        return b(j10);
    }

    @Override // A2.g
    public long e() {
        return this.f48h;
    }

    public a g(long j10) {
        return new a(j10, this.f48h, this.f49i, this.f50j, this.f51k);
    }

    @Override // A2.g
    public long i() {
        return this.f52l;
    }

    @Override // A2.g
    public int l() {
        return this.f49i;
    }

    public a(long j10, long j11, int i10, int i11, boolean z10) {
        super(j10, j11, i10, i11, z10);
        long j12 = j10;
        this.f48h = j11;
        this.f49i = i10;
        this.f50j = i11;
        this.f51k = z10;
        this.f52l = j12 == -1 ? -1L : j12;
    }
}
