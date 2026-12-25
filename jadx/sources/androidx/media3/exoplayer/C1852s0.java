package androidx.media3.exoplayer;

import G1.AbstractC0879a;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.media3.exoplayer.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1852s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z1.D.b f25218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f25219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f25220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f25221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f25222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f25223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f25224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f25225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f25227j;

    C1852s0(Z1.D.b bVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15 = true;
        AbstractC0879a.a(!z14 || z12);
        AbstractC0879a.a(!z13 || z12);
        if (z11 && (z12 || z13 || z14)) {
            z15 = false;
        }
        AbstractC0879a.a(z15);
        this.f25218a = bVar;
        this.f25219b = j10;
        this.f25220c = j11;
        this.f25221d = j12;
        this.f25222e = j13;
        this.f25223f = z10;
        this.f25224g = z11;
        this.f25225h = z12;
        this.f25226i = z13;
        this.f25227j = z14;
    }

    public C1852s0 a(long j10) {
        return j10 == this.f25220c ? this : new C1852s0(this.f25218a, this.f25219b, j10, this.f25221d, this.f25222e, this.f25223f, this.f25224g, this.f25225h, this.f25226i, this.f25227j);
    }

    public C1852s0 b(long j10) {
        return j10 == this.f25219b ? this : new C1852s0(this.f25218a, j10, this.f25220c, this.f25221d, this.f25222e, this.f25223f, this.f25224g, this.f25225h, this.f25226i, this.f25227j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1852s0.class == obj.getClass()) {
            C1852s0 c1852s0 = (C1852s0) obj;
            if (this.f25219b == c1852s0.f25219b && this.f25220c == c1852s0.f25220c && this.f25221d == c1852s0.f25221d && this.f25222e == c1852s0.f25222e && this.f25223f == c1852s0.f25223f && this.f25224g == c1852s0.f25224g && this.f25225h == c1852s0.f25225h && this.f25226i == c1852s0.f25226i && this.f25227j == c1852s0.f25227j && Objects.equals(this.f25218a, c1852s0.f25218a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f25218a.hashCode()) * 31) + ((int) this.f25219b)) * 31) + ((int) this.f25220c)) * 31) + ((int) this.f25221d)) * 31) + ((int) this.f25222e)) * 31) + (this.f25223f ? 1 : 0)) * 31) + (this.f25224g ? 1 : 0)) * 31) + (this.f25225h ? 1 : 0)) * 31) + (this.f25226i ? 1 : 0)) * 31) + (this.f25227j ? 1 : 0);
    }
}
