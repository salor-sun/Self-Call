package p253s;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2973w f42768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u0 f42769d;

    public w0(int i10, int i11, InterfaceC2973w interfaceC2973w) {
        this.f42766a = i10;
        this.f42767b = i11;
        this.f42768c = interfaceC2973w;
        this.f42769d = new u0(new B(f(), e(), interfaceC2973w));
    }

    @Override // p253s.q0
    public AbstractC2968q c(long j10, AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        return this.f42769d.c(j10, abstractC2968q, abstractC2968q2, abstractC2968q3);
    }

    @Override // p253s.q0
    public AbstractC2968q d(long j10, AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        return this.f42769d.d(j10, abstractC2968q, abstractC2968q2, abstractC2968q3);
    }

    @Override // p253s.s0
    public int e() {
        return this.f42767b;
    }

    @Override // p253s.s0
    public int f() {
        return this.f42766a;
    }
}
