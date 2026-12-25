package p128j0;

import K0.y;
import K0.z;
import Z.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p156l0.a;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c.a f37966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f37967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f37968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f37969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f37970e;

    public d() {
        c.a aVar = e.i() ? c.a.Impulse : c.a.Lsq2;
        this.f37966a = aVar;
        boolean z10 = false;
        int i10 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.f37967b = new c(z10, aVar, i10, defaultConstructorMarker);
        this.f37968c = new c(z10, aVar, i10, defaultConstructorMarker);
        this.f37969d = e.f19049b.c();
    }

    public final void a(long j10, long j11) {
        this.f37967b.a(j10, Float.intBitsToFloat((int) (j11 >> 32)));
        this.f37968c.a(j10, Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }

    public final long b(long j10) {
        if (!(y.c(j10) > 0.0f && y.d(j10) > 0.0f)) {
            a.b("maximumVelocity should be a positive value. You specified=" + ((Object) y.f(j10)));
        }
        return z.a(this.f37967b.d(y.c(j10)), this.f37968c.d(y.d(j10)));
    }

    public final long c() {
        return this.f37969d;
    }

    public final long d() {
        return this.f37970e;
    }

    public final void e() {
        this.f37967b.e();
        this.f37968c.e();
        this.f37970e = 0L;
    }

    public final void f(long j10) {
        this.f37969d = j10;
    }

    public final void g(long j10) {
        this.f37970e = j10;
    }
}
