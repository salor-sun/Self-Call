package p075f3;

import Ma.n;
import p111hb.g;
import p243r3.e;
import p243r3.f;
import p313w3.E;
import p313w3.p;

/* JADX INFO: renamed from: f3.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2405l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2405l f35461a = new C2405l();

    /* JADX INFO: renamed from: f3.l$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35462a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f35462a = iArr;
        }
    }

    private C2405l() {
    }

    public static final int a(int i10, int i11, int i12, int i13, e eVar) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(i10 / i12);
        int iHighestOneBit2 = Integer.highestOneBit(i11 / i13);
        int i14 = a.f35462a[eVar.ordinal()];
        if (i14 == 1) {
            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
        } else {
            if (i14 != 2) {
                throw new n();
            }
            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
        }
        return g.e(iMin, 1);
    }

    public static final long b(int i10, int i11, f fVar, e eVar, f fVar2) {
        if (!p243r3.g.b(fVar)) {
            C2405l c2405l = f35461a;
            int iF = c2405l.f(fVar.b(), eVar);
            i11 = c2405l.f(fVar.a(), eVar);
            i10 = iF;
        }
        if ((fVar2.b() instanceof p243r3.a.C0562a) && !E.m(i10)) {
            i10 = g.i(i10, ((p243r3.a.C0562a) fVar2.b()).f());
        }
        if ((fVar2.a() instanceof p243r3.a.C0562a) && !E.m(i11)) {
            i11 = g.i(i11, ((p243r3.a.C0562a) fVar2.a()).f());
        }
        return p.a(i10, i11);
    }

    public static final double c(double d10, double d11, double d12, double d13, e eVar) {
        double d14 = d12 / d10;
        double d15 = d13 / d11;
        int i10 = a.f35462a[eVar.ordinal()];
        if (i10 == 1) {
            return Math.max(d14, d15);
        }
        if (i10 == 2) {
            return Math.min(d14, d15);
        }
        throw new n();
    }

    public static final double d(int i10, int i11, int i12, int i13, e eVar) {
        double d10 = ((double) i12) / ((double) i10);
        double d11 = ((double) i13) / ((double) i11);
        int i14 = a.f35462a[eVar.ordinal()];
        if (i14 == 1) {
            return Math.max(d10, d11);
        }
        if (i14 == 2) {
            return Math.min(d10, d11);
        }
        throw new n();
    }

    public static final float e(float f10, float f11, float f12, float f13, e eVar) {
        float f14 = f12 / f10;
        float f15 = f13 / f11;
        int i10 = a.f35462a[eVar.ordinal()];
        if (i10 == 1) {
            return Math.max(f14, f15);
        }
        if (i10 == 2) {
            return Math.min(f14, f15);
        }
        throw new n();
    }

    private final int f(p243r3.a aVar, e eVar) {
        if (aVar instanceof p243r3.a.C0562a) {
            return ((p243r3.a.C0562a) aVar).f();
        }
        int i10 = a.f35462a[eVar.ordinal()];
        if (i10 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i10 == 2) {
            return Integer.MAX_VALUE;
        }
        throw new n();
    }
}
