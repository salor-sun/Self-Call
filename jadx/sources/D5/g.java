package D5;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f3505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f3506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f3507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f3508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f3509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3511k;

    public g(ReadableMap readableMap) {
        p026bb.n.g(readableMap, "config");
        this.f3507g = -1L;
        this.f3510j = 1;
        this.f3511k = 1;
        a(readableMap);
    }

    @Override // D5.e
    public void a(ReadableMap readableMap) {
        p026bb.n.g(readableMap, "config");
        this.f3505e = readableMap.getDouble("velocity");
        this.f3506f = readableMap.getDouble("deceleration");
        this.f3507g = -1L;
        this.f3508h = 0.0d;
        this.f3509i = 0.0d;
        int i10 = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.f3510j = i10;
        this.f3511k = 1;
        this.f3492a = i10 == 0;
    }

    @Override // D5.e
    public void b(long j10) {
        B b10 = this.f3493b;
        if (b10 == null) {
            throw new IllegalArgumentException("Animated value should not be null");
        }
        long j11 = j10 / ((long) 1000000);
        if (this.f3507g == -1) {
            this.f3507g = j11 - ((long) 16);
            double d10 = this.f3508h;
            if (d10 == this.f3509i) {
                this.f3508h = b10.f3482f;
            } else {
                b10.f3482f = d10;
            }
            this.f3509i = b10.f3482f;
        }
        double d11 = this.f3508h;
        double d12 = this.f3505e;
        double d13 = 1;
        double d14 = this.f3506f;
        double dExp = d11 + ((d12 / (d13 - d14)) * (d13 - Math.exp((-(d13 - d14)) * (j11 - this.f3507g))));
        if (Math.abs(this.f3509i - dExp) < 0.1d) {
            int i10 = this.f3510j;
            if (i10 != -1 && this.f3511k >= i10) {
                this.f3492a = true;
                return;
            } else {
                this.f3507g = -1L;
                this.f3511k++;
            }
        }
        this.f3509i = dExp;
        b10.f3482f = dExp;
    }
}
