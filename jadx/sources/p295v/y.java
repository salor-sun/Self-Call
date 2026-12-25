package p295v;

import Z.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p114i0.C;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f44366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f44367b;

    public /* synthetic */ y(s sVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(sVar, j10);
    }

    private final long b(float f10) {
        if (this.f44366a == null) {
            long j10 = this.f44367b;
            return e.p(this.f44367b, e.r(e.h(j10, e.k(j10)), f10));
        }
        float fD = d(this.f44367b) - (Math.signum(d(this.f44367b)) * f10);
        float fC = c(this.f44367b);
        if (this.f44366a == s.Horizontal) {
            return e.e((((long) Float.floatToRawIntBits(fD)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L));
        }
        return e.e((((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L));
    }

    public final long a(C c10, float f10) {
        long jQ = e.q(this.f44367b, e.p(c10.h(), c10.k()));
        this.f44367b = jQ;
        return (this.f44366a == null ? e.k(jQ) : Math.abs(d(jQ))) >= f10 ? b(f10) : e.f19049b.b();
    }

    public final float c(long j10) {
        return Float.intBitsToFloat((int) (this.f44366a == s.Horizontal ? j10 & 4294967295L : j10 >> 32));
    }

    public final float d(long j10) {
        return Float.intBitsToFloat((int) (this.f44366a == s.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    public final void e() {
        this.f44367b = e.f19049b.c();
    }

    private y(s sVar, long j10) {
        this.f44366a = sVar;
        this.f44367b = j10;
    }
}
