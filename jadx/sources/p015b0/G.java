package p015b0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f26369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f26370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f26371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f26372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f26373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f26374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f26375g;

    public G(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f26369a = d10;
        this.f26370b = d11;
        this.f26371c = d12;
        this.f26372d = d13;
        this.f26373e = d14;
        this.f26374f = d15;
        this.f26375g = d16;
        if (Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (H.b(d10)) {
            return;
        }
        if (d14 < 0.0d || d14 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d14);
        }
        if (d14 == 0.0d && (d11 == 0.0d || d10 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d14 >= 1.0d && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d11 == 0.0d || d10 == 0.0d) && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d13 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d11 < 0.0d || d10 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public final double a() {
        return this.f26370b;
    }

    public final double b() {
        return this.f26371c;
    }

    public final double c() {
        return this.f26372d;
    }

    public final double d() {
        return this.f26373e;
    }

    public final double e() {
        return this.f26374f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return Double.compare(this.f26369a, g10.f26369a) == 0 && Double.compare(this.f26370b, g10.f26370b) == 0 && Double.compare(this.f26371c, g10.f26371c) == 0 && Double.compare(this.f26372d, g10.f26372d) == 0 && Double.compare(this.f26373e, g10.f26373e) == 0 && Double.compare(this.f26374f, g10.f26374f) == 0 && Double.compare(this.f26375g, g10.f26375g) == 0;
    }

    public final double f() {
        return this.f26375g;
    }

    public final double g() {
        return this.f26369a;
    }

    public final boolean h() {
        return this.f26369a == -3.0d;
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.f26369a) * 31) + Double.hashCode(this.f26370b)) * 31) + Double.hashCode(this.f26371c)) * 31) + Double.hashCode(this.f26372d)) * 31) + Double.hashCode(this.f26373e)) * 31) + Double.hashCode(this.f26374f)) * 31) + Double.hashCode(this.f26375g);
    }

    public final boolean i() {
        return this.f26369a == -2.0d;
    }

    public String toString() {
        return "TransferParameters(gamma=" + this.f26369a + ", a=" + this.f26370b + ", b=" + this.f26371c + ", c=" + this.f26372d + ", d=" + this.f26373e + ", e=" + this.f26374f + ", f=" + this.f26375g + ')';
    }

    public /* synthetic */ G(double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d10, d11, d12, d13, d14, (i10 & 32) != 0 ? 0.0d : d15, (i10 & 64) != 0 ? 0.0d : d16);
    }
}
