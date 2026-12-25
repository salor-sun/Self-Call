package Z;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f19060i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final i f19061j = j.c(0.0f, 0.0f, 0.0f, 0.0f, Z.a.f19043a.a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f19062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f19063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f19064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f19065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f19066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f19067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f19068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f19069h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ i(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, j10, j11, j12, j13);
    }

    public final float a() {
        return this.f19065d;
    }

    public final long b() {
        return this.f19069h;
    }

    public final long c() {
        return this.f19068g;
    }

    public final float d() {
        return this.f19065d - this.f19063b;
    }

    public final float e() {
        return this.f19062a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f19062a, iVar.f19062a) == 0 && Float.compare(this.f19063b, iVar.f19063b) == 0 && Float.compare(this.f19064c, iVar.f19064c) == 0 && Float.compare(this.f19065d, iVar.f19065d) == 0 && Z.a.c(this.f19066e, iVar.f19066e) && Z.a.c(this.f19067f, iVar.f19067f) && Z.a.c(this.f19068g, iVar.f19068g) && Z.a.c(this.f19069h, iVar.f19069h);
    }

    public final float f() {
        return this.f19064c;
    }

    public final float g() {
        return this.f19063b;
    }

    public final long h() {
        return this.f19066e;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.f19062a) * 31) + Float.hashCode(this.f19063b)) * 31) + Float.hashCode(this.f19064c)) * 31) + Float.hashCode(this.f19065d)) * 31) + Z.a.d(this.f19066e)) * 31) + Z.a.d(this.f19067f)) * 31) + Z.a.d(this.f19068g)) * 31) + Z.a.d(this.f19069h);
    }

    public final long i() {
        return this.f19067f;
    }

    public final float j() {
        return this.f19064c - this.f19062a;
    }

    public String toString() {
        long j10 = this.f19066e;
        long j11 = this.f19067f;
        long j12 = this.f19068g;
        long j13 = this.f19069h;
        String str = b.a(this.f19062a, 1) + ", " + b.a(this.f19063b, 1) + ", " + b.a(this.f19064c, 1) + ", " + b.a(this.f19065d, 1);
        if (!Z.a.c(j10, j11) || !Z.a.c(j11, j12) || !Z.a.c(j12, j13)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) Z.a.e(j10)) + ", topRight=" + ((Object) Z.a.e(j11)) + ", bottomRight=" + ((Object) Z.a.e(j12)) + ", bottomLeft=" + ((Object) Z.a.e(j13)) + ')';
        }
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            return "RoundRect(rect=" + str + ", radius=" + b.a(Float.intBitsToFloat(i10), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + b.a(Float.intBitsToFloat(i10), 1) + ", y=" + b.a(Float.intBitsToFloat(i11), 1) + ')';
    }

    private i(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        this.f19062a = f10;
        this.f19063b = f11;
        this.f19064c = f12;
        this.f19065d = f13;
        this.f19066e = j10;
        this.f19067f = j11;
        this.f19068g = j12;
        this.f19069h = j13;
    }
}
