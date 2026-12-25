package D5;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class w extends e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f3579u = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f3582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f3583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f3584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private double f3585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f3587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private double f3588m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private double f3589n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private double f3590o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private double f3591p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private double f3592q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double f3595t;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f3596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f3597b;

        public b(double d10, double d11) {
            this.f3596a = d10;
            this.f3597b = d11;
        }

        public final double a() {
            return this.f3596a;
        }

        public final double b() {
            return this.f3597b;
        }

        public final void c(double d10) {
            this.f3596a = d10;
        }

        public final void d(double d10) {
            this.f3597b = d10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Double.compare(this.f3596a, bVar.f3596a) == 0 && Double.compare(this.f3597b, bVar.f3597b) == 0;
        }

        public int hashCode() {
            return (Double.hashCode(this.f3596a) * 31) + Double.hashCode(this.f3597b);
        }

        public String toString() {
            return "PhysicsState(position=" + this.f3596a + ", velocity=" + this.f3597b + ")";
        }

        public /* synthetic */ b(double d10, double d11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0.0d : d10, (i10 & 2) != 0 ? 0.0d : d11);
        }
    }

    public w(ReadableMap readableMap) {
        p026bb.n.g(readableMap, "config");
        b bVar = new b(0.0d, 0.0d, 3, null);
        this.f3587l = bVar;
        bVar.d(readableMap.getDouble("initialVelocity"));
        a(readableMap);
    }

    private final void c(double d10) {
        double dSin;
        double dSin2;
        if (e()) {
            return;
        }
        this.f3592q += d10 <= 0.064d ? d10 : 0.064d;
        double d11 = this.f3583h;
        double d12 = this.f3584i;
        double d13 = this.f3582g;
        double d14 = -this.f3585j;
        double dSqrt = d11 / (((double) 2) * Math.sqrt(d13 * d12));
        double dSqrt2 = Math.sqrt(d13 / d12);
        double dSqrt3 = Math.sqrt(1.0d - (dSqrt * dSqrt)) * dSqrt2;
        double d15 = this.f3589n - this.f3588m;
        double d16 = this.f3592q;
        if (dSqrt < 1.0d) {
            double dExp = Math.exp((-dSqrt) * dSqrt2 * d16);
            double d17 = dSqrt2 * dSqrt;
            double d18 = d14 + (d17 * d15);
            double d19 = d16 * dSqrt3;
            dSin2 = this.f3589n - ((((d18 / dSqrt3) * Math.sin(d19)) + (Math.cos(d19) * d15)) * dExp);
            dSin = ((d17 * dExp) * (((Math.sin(d19) * d18) / dSqrt3) + (Math.cos(d19) * d15))) - (dExp * ((Math.cos(d19) * d18) - ((dSqrt3 * d15) * Math.sin(d19))));
        } else {
            double dExp2 = Math.exp((-dSqrt2) * d16);
            double d20 = this.f3589n - (((((dSqrt2 * d15) + d14) * d16) + d15) * dExp2);
            dSin = dExp2 * ((d14 * ((d16 * dSqrt2) - ((double) 1))) + (d16 * d15 * dSqrt2 * dSqrt2));
            dSin2 = d20;
        }
        this.f3587l.c(dSin2);
        this.f3587l.d(dSin);
        if (e() || (this.f3586k && f())) {
            if (this.f3582g > 0.0d) {
                double d21 = this.f3589n;
                this.f3588m = d21;
                this.f3587l.c(d21);
            } else {
                double dA = this.f3587l.a();
                this.f3589n = dA;
                this.f3588m = dA;
            }
            this.f3587l.d(0.0d);
        }
    }

    private final double d(b bVar) {
        return Math.abs(this.f3589n - bVar.a());
    }

    private final boolean e() {
        if (Math.abs(this.f3587l.b()) <= this.f3590o) {
            return d(this.f3587l) <= this.f3591p || this.f3582g == 0.0d;
        }
        return false;
    }

    private final boolean f() {
        if (this.f3582g <= 0.0d) {
            return false;
        }
        if (this.f3588m >= this.f3589n || this.f3587l.a() <= this.f3589n) {
            return this.f3588m > this.f3589n && this.f3587l.a() < this.f3589n;
        }
        return true;
    }

    @Override // D5.e
    public void a(ReadableMap readableMap) {
        p026bb.n.g(readableMap, "config");
        this.f3582g = readableMap.getDouble("stiffness");
        this.f3583h = readableMap.getDouble("damping");
        this.f3584i = readableMap.getDouble("mass");
        this.f3585j = this.f3587l.b();
        this.f3589n = readableMap.getDouble("toValue");
        this.f3590o = readableMap.getDouble("restSpeedThreshold");
        this.f3591p = readableMap.getDouble("restDisplacementThreshold");
        this.f3586k = readableMap.getBoolean("overshootClamping");
        int i10 = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.f3593r = i10;
        this.f3492a = i10 == 0;
        this.f3594s = 0;
        this.f3592q = 0.0d;
        this.f3581f = false;
    }

    @Override // D5.e
    public void b(long j10) {
        B b10 = this.f3493b;
        if (b10 == null) {
            throw new IllegalArgumentException("Animated value should not be null");
        }
        long j11 = j10 / ((long) 1000000);
        if (!this.f3581f) {
            if (this.f3594s == 0) {
                this.f3595t = b10.f3482f;
                this.f3594s = 1;
            }
            this.f3587l.c(b10.f3482f);
            this.f3588m = this.f3587l.a();
            this.f3580e = j11;
            this.f3592q = 0.0d;
            this.f3581f = true;
        }
        c((j11 - this.f3580e) / 1000.0d);
        this.f3580e = j11;
        b10.f3482f = this.f3587l.a();
        if (e()) {
            int i10 = this.f3593r;
            if (i10 != -1 && this.f3594s >= i10) {
                this.f3492a = true;
                return;
            }
            this.f3581f = false;
            b10.f3482f = this.f3595t;
            this.f3594s++;
        }
    }
}
