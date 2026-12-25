package p253s;

/* JADX INFO: loaded from: classes.dex */
public final class B implements InterfaceC2976z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2973w f42588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f42589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f42590e;

    public B(int i10, int i11, InterfaceC2973w interfaceC2973w) {
        this.f42586a = i10;
        this.f42587b = i11;
        this.f42588c = interfaceC2973w;
        this.f42589d = ((long) i10) * 1000000;
        this.f42590e = ((long) i11) * 1000000;
    }

    @Override // p253s.InterfaceC2976z
    public float c(long j10, float f10, float f11, float f12) {
        long j11 = j10 - this.f42590e;
        long j12 = this.f42589d;
        if (j11 < 0) {
            j11 = 0;
        }
        if (j11 > j12) {
            j11 = j12;
        }
        float fA = this.f42588c.a(this.f42586a == 0 ? 1.0f : j11 / j12);
        return (f10 * (1 - fA)) + (f11 * fA);
    }

    @Override // p253s.InterfaceC2976z
    public float d(long j10, float f10, float f11, float f12) {
        long j11 = j10 - this.f42590e;
        long j12 = this.f42589d;
        if (j11 < 0) {
            j11 = 0;
        }
        long j13 = j11 > j12 ? j12 : j11;
        if (j13 == 0) {
            return f12;
        }
        return (c(j13, f10, f11, f12) - c(j13 - 1000000, f10, f11, f12)) * 1000.0f;
    }

    @Override // p253s.InterfaceC2976z
    public long e(float f10, float f11, float f12) {
        return this.f42590e + this.f42589d;
    }
}
