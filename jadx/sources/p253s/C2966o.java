package p253s;

/* JADX INFO: renamed from: s.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2966o extends AbstractC2968q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f42710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f42711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f42712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f42713d;

    public C2966o(float f10, float f11, float f12) {
        super(null);
        this.f42710a = f10;
        this.f42711b = f11;
        this.f42712c = f12;
        this.f42713d = 3;
    }

    @Override // p253s.AbstractC2968q
    public float a(int i10) {
        if (i10 == 0) {
            return this.f42710a;
        }
        if (i10 == 1) {
            return this.f42711b;
        }
        if (i10 != 2) {
            return 0.0f;
        }
        return this.f42712c;
    }

    @Override // p253s.AbstractC2968q
    public int b() {
        return this.f42713d;
    }

    @Override // p253s.AbstractC2968q
    public void d() {
        this.f42710a = 0.0f;
        this.f42711b = 0.0f;
        this.f42712c = 0.0f;
    }

    @Override // p253s.AbstractC2968q
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f42710a = f10;
        } else if (i10 == 1) {
            this.f42711b = f10;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f42712c = f10;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2966o)) {
            return false;
        }
        C2966o c2966o = (C2966o) obj;
        return c2966o.f42710a == this.f42710a && c2966o.f42711b == this.f42711b && c2966o.f42712c == this.f42712c;
    }

    @Override // p253s.AbstractC2968q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C2966o c() {
        return new C2966o(0.0f, 0.0f, 0.0f);
    }

    public int hashCode() {
        return (((Float.hashCode(this.f42710a) * 31) + Float.hashCode(this.f42711b)) * 31) + Float.hashCode(this.f42712c);
    }

    public String toString() {
        return "AnimationVector3D: v1 = " + this.f42710a + ", v2 = " + this.f42711b + ", v3 = " + this.f42712c;
    }
}
