package p253s;

/* JADX INFO: renamed from: s.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2967p extends AbstractC2968q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f42714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f42715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f42716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f42717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f42718e;

    public C2967p(float f10, float f11, float f12, float f13) {
        super(null);
        this.f42714a = f10;
        this.f42715b = f11;
        this.f42716c = f12;
        this.f42717d = f13;
        this.f42718e = 4;
    }

    @Override // p253s.AbstractC2968q
    public float a(int i10) {
        if (i10 == 0) {
            return this.f42714a;
        }
        if (i10 == 1) {
            return this.f42715b;
        }
        if (i10 == 2) {
            return this.f42716c;
        }
        if (i10 != 3) {
            return 0.0f;
        }
        return this.f42717d;
    }

    @Override // p253s.AbstractC2968q
    public int b() {
        return this.f42718e;
    }

    @Override // p253s.AbstractC2968q
    public void d() {
        this.f42714a = 0.0f;
        this.f42715b = 0.0f;
        this.f42716c = 0.0f;
        this.f42717d = 0.0f;
    }

    @Override // p253s.AbstractC2968q
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f42714a = f10;
            return;
        }
        if (i10 == 1) {
            this.f42715b = f10;
        } else if (i10 == 2) {
            this.f42716c = f10;
        } else {
            if (i10 != 3) {
                return;
            }
            this.f42717d = f10;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2967p)) {
            return false;
        }
        C2967p c2967p = (C2967p) obj;
        return c2967p.f42714a == this.f42714a && c2967p.f42715b == this.f42715b && c2967p.f42716c == this.f42716c && c2967p.f42717d == this.f42717d;
    }

    public final float f() {
        return this.f42714a;
    }

    public final float g() {
        return this.f42715b;
    }

    public final float h() {
        return this.f42716c;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f42714a) * 31) + Float.hashCode(this.f42715b)) * 31) + Float.hashCode(this.f42716c)) * 31) + Float.hashCode(this.f42717d);
    }

    public final float i() {
        return this.f42717d;
    }

    @Override // p253s.AbstractC2968q
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C2967p c() {
        return new C2967p(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public String toString() {
        return "AnimationVector4D: v1 = " + this.f42714a + ", v2 = " + this.f42715b + ", v3 = " + this.f42716c + ", v4 = " + this.f42717d;
    }
}
