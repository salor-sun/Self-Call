package p253s;

/* JADX INFO: loaded from: classes.dex */
public final class T implements InterfaceC2955d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f42635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V f42636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f42637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f42638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AbstractC2968q f42639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AbstractC2968q f42640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AbstractC2968q f42641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f42642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AbstractC2968q f42643i;

    public T(q0 q0Var, V v10, Object obj, Object obj2, AbstractC2968q abstractC2968q) {
        AbstractC2968q abstractC2968qE;
        this.f42635a = q0Var;
        this.f42636b = v10;
        this.f42637c = obj2;
        this.f42638d = obj;
        this.f42639e = (AbstractC2968q) e().a().c(obj);
        this.f42640f = (AbstractC2968q) e().a().c(obj2);
        this.f42641g = (abstractC2968q == null || (abstractC2968qE = r.e(abstractC2968q)) == null) ? r.g((AbstractC2968q) e().a().c(obj)) : abstractC2968qE;
        this.f42642h = -1L;
    }

    private final AbstractC2968q h() {
        AbstractC2968q abstractC2968q = this.f42643i;
        if (abstractC2968q != null) {
            return abstractC2968q;
        }
        AbstractC2968q abstractC2968qG = this.f42635a.g(this.f42639e, this.f42640f, this.f42641g);
        this.f42643i = abstractC2968qG;
        return abstractC2968qG;
    }

    @Override // p253s.InterfaceC2955d
    public boolean a() {
        return this.f42635a.a();
    }

    @Override // p253s.InterfaceC2955d
    public AbstractC2968q b(long j10) {
        return !c(j10) ? this.f42635a.c(j10, this.f42639e, this.f42640f, this.f42641g) : h();
    }

    @Override // p253s.InterfaceC2955d
    public long d() {
        if (this.f42642h < 0) {
            this.f42642h = this.f42635a.b(this.f42639e, this.f42640f, this.f42641g);
        }
        return this.f42642h;
    }

    @Override // p253s.InterfaceC2955d
    public V e() {
        return this.f42636b;
    }

    @Override // p253s.InterfaceC2955d
    public Object f(long j10) {
        if (c(j10)) {
            return g();
        }
        AbstractC2968q abstractC2968qD = this.f42635a.d(j10, this.f42639e, this.f42640f, this.f42641g);
        int iB = abstractC2968qD.b();
        for (int i10 = 0; i10 < iB; i10++) {
            if (Float.isNaN(abstractC2968qD.a(i10))) {
                I.b("AnimationVector cannot contain a NaN. " + abstractC2968qD + ". Animation: " + this + ", playTimeNanos: " + j10);
            }
        }
        return e().b().c(abstractC2968qD);
    }

    @Override // p253s.InterfaceC2955d
    public Object g() {
        return this.f42637c;
    }

    public final Object i() {
        return this.f42638d;
    }

    public String toString() {
        return "TargetBasedAnimation: " + i() + " -> " + g() + ",initial velocity: " + this.f42641g + ", duration: " + AbstractC2957f.b(this) + " ms,animationSpec: " + this.f42635a;
    }

    public T(InterfaceC2960i interfaceC2960i, V v10, Object obj, Object obj2, AbstractC2968q abstractC2968q) {
        this(interfaceC2960i.a(v10), v10, obj, obj2, abstractC2968q);
    }
}
