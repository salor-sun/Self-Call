package Z;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f19054e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g f19055f = new g(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f19056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f19057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f19058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f19059d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return g.f19055f;
        }

        private a() {
        }
    }

    public g(float f10, float f11, float f12, float f13) {
        this.f19056a = f10;
        this.f19057b = f11;
        this.f19058c = f12;
        this.f19059d = f13;
    }

    public final boolean b(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return (fIntBitsToFloat >= this.f19056a) & (fIntBitsToFloat < this.f19058c) & (fIntBitsToFloat2 >= this.f19057b) & (fIntBitsToFloat2 < this.f19059d);
    }

    public final float c() {
        return this.f19059d;
    }

    public final long d() {
        float f10 = this.f19056a + ((f() - e()) / 2.0f);
        return e.e((((long) Float.floatToRawIntBits(this.f19057b + ((c() - h()) / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    public final float e() {
        return this.f19056a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f19056a, gVar.f19056a) == 0 && Float.compare(this.f19057b, gVar.f19057b) == 0 && Float.compare(this.f19058c, gVar.f19058c) == 0 && Float.compare(this.f19059d, gVar.f19059d) == 0;
    }

    public final float f() {
        return this.f19058c;
    }

    public final long g() {
        float f10 = f() - e();
        return k.d((((long) Float.floatToRawIntBits(c() - h())) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    public final float h() {
        return this.f19057b;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f19056a) * 31) + Float.hashCode(this.f19057b)) * 31) + Float.hashCode(this.f19058c)) * 31) + Float.hashCode(this.f19059d);
    }

    public final g i(float f10, float f11, float f12, float f13) {
        return new g(Math.max(this.f19056a, f10), Math.max(this.f19057b, f11), Math.min(this.f19058c, f12), Math.min(this.f19059d, f13));
    }

    public final g j(g gVar) {
        return new g(Math.max(this.f19056a, gVar.f19056a), Math.max(this.f19057b, gVar.f19057b), Math.min(this.f19058c, gVar.f19058c), Math.min(this.f19059d, gVar.f19059d));
    }

    public final boolean k() {
        return (this.f19056a >= this.f19058c) | (this.f19057b >= this.f19059d);
    }

    public final boolean l(g gVar) {
        return (this.f19056a < gVar.f19058c) & (gVar.f19056a < this.f19058c) & (this.f19057b < gVar.f19059d) & (gVar.f19057b < this.f19059d);
    }

    public final g m(float f10, float f11) {
        return new g(this.f19056a + f10, this.f19057b + f11, this.f19058c + f10, this.f19059d + f11);
    }

    public final g n(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new g(this.f19056a + Float.intBitsToFloat(i10), this.f19057b + Float.intBitsToFloat(i11), this.f19058c + Float.intBitsToFloat(i10), this.f19059d + Float.intBitsToFloat(i11));
    }

    public String toString() {
        return "Rect.fromLTRB(" + b.a(this.f19056a, 1) + ", " + b.a(this.f19057b, 1) + ", " + b.a(this.f19058c, 1) + ", " + b.a(this.f19059d, 1) + ')';
    }
}
