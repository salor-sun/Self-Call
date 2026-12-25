package p253s;

/* JADX INFO: renamed from: s.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2965n extends AbstractC2968q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f42707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f42708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42709c;

    public C2965n(float f10, float f11) {
        super(null);
        this.f42707a = f10;
        this.f42708b = f11;
        this.f42709c = 2;
    }

    @Override // p253s.AbstractC2968q
    public float a(int i10) {
        if (i10 == 0) {
            return this.f42707a;
        }
        if (i10 != 1) {
            return 0.0f;
        }
        return this.f42708b;
    }

    @Override // p253s.AbstractC2968q
    public int b() {
        return this.f42709c;
    }

    @Override // p253s.AbstractC2968q
    public void d() {
        this.f42707a = 0.0f;
        this.f42708b = 0.0f;
    }

    @Override // p253s.AbstractC2968q
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f42707a = f10;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f42708b = f10;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2965n)) {
            return false;
        }
        C2965n c2965n = (C2965n) obj;
        return c2965n.f42707a == this.f42707a && c2965n.f42708b == this.f42708b;
    }

    public final float f() {
        return this.f42707a;
    }

    public final float g() {
        return this.f42708b;
    }

    @Override // p253s.AbstractC2968q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C2965n c() {
        return new C2965n(0.0f, 0.0f);
    }

    public int hashCode() {
        return (Float.hashCode(this.f42707a) * 31) + Float.hashCode(this.f42708b);
    }

    public String toString() {
        return "AnimationVector2D: v1 = " + this.f42707a + ", v2 = " + this.f42708b;
    }
}
