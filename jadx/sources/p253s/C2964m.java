package p253s;

/* JADX INFO: renamed from: s.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2964m extends AbstractC2968q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f42705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42706b;

    public C2964m(float f10) {
        super(null);
        this.f42705a = f10;
        this.f42706b = 1;
    }

    @Override // p253s.AbstractC2968q
    public float a(int i10) {
        if (i10 == 0) {
            return this.f42705a;
        }
        return 0.0f;
    }

    @Override // p253s.AbstractC2968q
    public int b() {
        return this.f42706b;
    }

    @Override // p253s.AbstractC2968q
    public void d() {
        this.f42705a = 0.0f;
    }

    @Override // p253s.AbstractC2968q
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f42705a = f10;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2964m) && ((C2964m) obj).f42705a == this.f42705a;
    }

    public final float f() {
        return this.f42705a;
    }

    @Override // p253s.AbstractC2968q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C2964m c() {
        return new C2964m(0.0f);
    }

    public int hashCode() {
        return Float.hashCode(this.f42705a);
    }

    public String toString() {
        return "AnimationVector1D: value = " + this.f42705a;
    }
}
