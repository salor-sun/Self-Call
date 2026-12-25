package p029c0;

import K0.d;
import K0.t;
import Z.e;
import Z.k;
import Z.l;
import androidx.compose.ui.graphics.c;
import p001a0.AbstractC1627a0;
import p001a0.AbstractC1633d0;
import p001a0.P;
import p001a0.o0;

/* JADX INFO: loaded from: classes.dex */
public interface f extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f27561h = a.f27562a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f27562a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f27563b = c.f21844a.B();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f27564c = AbstractC1633d0.f19754a.a();

        private a() {
        }

        public final int a() {
            return f27563b;
        }

        public final int b() {
            return f27564c;
        }
    }

    public static final class b {
    }

    static /* synthetic */ void G0(f fVar, P p10, long j10, long j11, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        long jC = (i11 & 2) != 0 ? e.f19049b.c() : j10;
        fVar.w0(p10, jC, (i11 & 4) != 0 ? fVar.O0(fVar.B(), jC) : j11, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? j.f27566a : gVar, (i11 & 32) != 0 ? null : abstractC1627a0, (i11 & 64) != 0 ? f27561h.a() : i10);
    }

    static /* synthetic */ void H0(f fVar, long j10, float f10, long j11, float f11, g gVar, AbstractC1627a0 abstractC1627a0, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
        }
        if ((i11 & 2) != 0) {
            f10 = k.h(fVar.B()) / 2.0f;
        }
        fVar.f1(j10, f10, (i11 & 4) != 0 ? fVar.X0() : j11, (i11 & 8) != 0 ? 1.0f : f11, (i11 & 16) != 0 ? j.f27566a : gVar, (i11 & 32) != 0 ? null : abstractC1627a0, (i11 & 64) != 0 ? f27561h.a() : i10);
    }

    private default long O0(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L));
        return k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    static /* synthetic */ void h1(f fVar, long j10, long j11, long j12, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        long jC = (i11 & 2) != 0 ? e.f19049b.c() : j11;
        fVar.R0(j10, jC, (i11 & 4) != 0 ? fVar.O0(fVar.B(), jC) : j12, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? j.f27566a : gVar, (i11 & 32) != 0 ? null : abstractC1627a0, (i11 & 64) != 0 ? f27561h.a() : i10);
    }

    default long B() {
        return T0().B();
    }

    void R0(long j10, long j11, long j12, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10);

    d T0();

    void U0(long j10, long j11, long j12, long j13, g gVar, float f10, AbstractC1627a0 abstractC1627a0, int i10);

    void W(P p10, long j10, long j11, long j12, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10);

    void W0(o0 o0Var, P p10, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10);

    default long X0() {
        return l.a(T0().B());
    }

    void f1(long j10, float f10, long j11, float f11, g gVar, AbstractC1627a0 abstractC1627a0, int i10);

    t getLayoutDirection();

    void i1(o0 o0Var, long j10, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10);

    void w0(P p10, long j10, long j11, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10);
}
