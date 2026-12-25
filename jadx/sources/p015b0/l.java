package p015b0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.AbstractC1629b0;
import p001a0.Z;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f26421g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1885c f26422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1885c f26423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC1885c f26424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC1885c f26425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f26426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float[] f26427f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] b(AbstractC1885c abstractC1885c, AbstractC1885c abstractC1885c2, int i10) {
            if (!r.e(i10, r.f26449a.a())) {
                return null;
            }
            long jE = abstractC1885c.e();
            AbstractC1884b.a aVar = AbstractC1884b.f26383a;
            boolean zE = AbstractC1884b.e(jE, aVar.b());
            boolean zE2 = AbstractC1884b.e(abstractC1885c2.e(), aVar.b());
            if (zE && zE2) {
                return null;
            }
            if (!zE && !zE2) {
                return null;
            }
            if (!zE) {
                abstractC1885c = abstractC1885c2;
            }
            n.e(abstractC1885c, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            F f10 = (F) abstractC1885c;
            float[] fArrC = zE ? f10.B().c() : o.f26432a.c();
            float[] fArrC2 = zE2 ? f10.B().c() : o.f26432a.c();
            return new float[]{fArrC[0] / fArrC2[0], fArrC[1] / fArrC2[1], fArrC[2] / fArrC2[2]};
        }

        public final l c(AbstractC1885c abstractC1885c) {
            return new C0359a(abstractC1885c, r.f26449a.c());
        }

        private a() {
        }

        /* JADX INFO: renamed from: b0.l$a$a, reason: collision with other inner class name */
        public static final class C0359a extends l {
            C0359a(AbstractC1885c abstractC1885c, int i10) {
                super(abstractC1885c, abstractC1885c, i10, null);
            }

            @Override // p015b0.l
            public long a(long j10) {
                return j10;
            }
        }
    }

    public static final class b extends l {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final F f26428h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final F f26429i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f26430j;

        public /* synthetic */ b(F f10, F f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, f11, i10);
        }

        private final float[] b(F f10, F f11, int i10) {
            if (AbstractC1886d.f(f10.B(), f11.B())) {
                return AbstractC1886d.l(f11.x(), f10.A());
            }
            float[] fArrA = f10.A();
            float[] fArrX = f11.x();
            float[] fArrC = f10.B().c();
            float[] fArrC2 = f11.B().c();
            I iB = f10.B();
            o oVar = o.f26432a;
            if (!AbstractC1886d.f(iB, oVar.b())) {
                fArrA = AbstractC1886d.l(AbstractC1886d.e(AbstractC1883a.f26378b.a().b(), fArrC, oVar.f()), f10.A());
            }
            if (!AbstractC1886d.f(f11.B(), oVar.b())) {
                fArrX = AbstractC1886d.k(AbstractC1886d.l(AbstractC1886d.e(AbstractC1883a.f26378b.a().b(), fArrC2, oVar.f()), f11.A()));
            }
            if (r.e(i10, r.f26449a.a())) {
                fArrA = AbstractC1886d.m(new float[]{fArrC[0] / fArrC2[0], fArrC[1] / fArrC2[1], fArrC[2] / fArrC2[2]}, fArrA);
            }
            return AbstractC1886d.l(fArrX, fArrA);
        }

        @Override // p015b0.l
        public long a(long j10) {
            float fR = Z.r(j10);
            float fQ = Z.q(j10);
            float fO = Z.o(j10);
            float fN = Z.n(j10);
            float fA = (float) this.f26428h.v().a(fR);
            float fA2 = (float) this.f26428h.v().a(fQ);
            float fA3 = (float) this.f26428h.v().a(fO);
            float[] fArr = this.f26430j;
            return AbstractC1629b0.a((float) this.f26429i.y().a((fArr[0] * fA) + (fArr[3] * fA2) + (fArr[6] * fA3)), (float) this.f26429i.y().a((fArr[1] * fA) + (fArr[4] * fA2) + (fArr[7] * fA3)), (float) this.f26429i.y().a((fArr[2] * fA) + (fArr[5] * fA2) + (fArr[8] * fA3)), fN, this.f26429i);
        }

        private b(F f10, F f11, int i10) {
            super(f10, f11, f10, f11, i10, null, null);
            this.f26428h = f10;
            this.f26429i = f11;
            this.f26430j = b(f10, f11, i10);
        }
    }

    public /* synthetic */ l(AbstractC1885c abstractC1885c, AbstractC1885c abstractC1885c2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC1885c, abstractC1885c2, i10);
    }

    public long a(long j10) {
        float fR = Z.r(j10);
        float fQ = Z.q(j10);
        float fO = Z.o(j10);
        float fN = Z.n(j10);
        long jH = this.f26424c.h(fR, fQ, fO);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
        float fI = this.f26424c.i(fR, fQ, fO);
        float[] fArr = this.f26427f;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fI *= fArr[2];
        }
        float f10 = fIntBitsToFloat;
        return this.f26425d.j(f10, fIntBitsToFloat2, fI, fN, this.f26423b);
    }

    public /* synthetic */ l(AbstractC1885c abstractC1885c, AbstractC1885c abstractC1885c2, AbstractC1885c abstractC1885c3, AbstractC1885c abstractC1885c4, int i10, float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC1885c, abstractC1885c2, abstractC1885c3, abstractC1885c4, i10, fArr);
    }

    private l(AbstractC1885c abstractC1885c, AbstractC1885c abstractC1885c2, AbstractC1885c abstractC1885c3, AbstractC1885c abstractC1885c4, int i10, float[] fArr) {
        this.f26422a = abstractC1885c;
        this.f26423b = abstractC1885c2;
        this.f26424c = abstractC1885c3;
        this.f26425d = abstractC1885c4;
        this.f26426e = i10;
        this.f26427f = fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private l(AbstractC1885c abstractC1885c, AbstractC1885c abstractC1885c2, int i10) {
        long jE = abstractC1885c.e();
        AbstractC1884b.a aVar = AbstractC1884b.f26383a;
        this(abstractC1885c, abstractC1885c2, AbstractC1884b.e(jE, aVar.b()) ? AbstractC1886d.d(abstractC1885c, o.f26432a.b(), null, 2, null) : abstractC1885c, AbstractC1884b.e(abstractC1885c2.e(), aVar.b()) ? AbstractC1886d.d(abstractC1885c2, o.f26432a.b(), null, 2, null) : abstractC1885c2, i10, f26421g.b(abstractC1885c, abstractC1885c2, i10), null);
    }
}
