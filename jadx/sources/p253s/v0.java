package p253s;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ u0 f42763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f42764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f42765c;

    private v0(float f10, float f11, InterfaceC2969s interfaceC2969s) {
        this.f42763a = new u0(interfaceC2969s);
        this.f42764b = f10;
        this.f42765c = f11;
    }

    @Override // p253s.t0, p253s.q0
    public boolean a() {
        return this.f42763a.a();
    }

    @Override // p253s.q0
    public long b(AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        return this.f42763a.b(abstractC2968q, abstractC2968q2, abstractC2968q3);
    }

    @Override // p253s.q0
    public AbstractC2968q c(long j10, AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        return this.f42763a.c(j10, abstractC2968q, abstractC2968q2, abstractC2968q3);
    }

    @Override // p253s.q0
    public AbstractC2968q d(long j10, AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        return this.f42763a.d(j10, abstractC2968q, abstractC2968q2, abstractC2968q3);
    }

    @Override // p253s.q0
    public AbstractC2968q g(AbstractC2968q abstractC2968q, AbstractC2968q abstractC2968q2, AbstractC2968q abstractC2968q3) {
        return this.f42763a.g(abstractC2968q, abstractC2968q2, abstractC2968q3);
    }

    public v0(float f10, float f11, AbstractC2968q abstractC2968q) {
        this(f10, f11, r0.b(abstractC2968q, f10, f11));
    }
}
