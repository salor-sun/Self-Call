package p338y0;

import I0.k;
import K0.t;
import Ma.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class S0 {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45572a;

        static {
            int[] iArr = new int[t.values().length];
            try {
                iArr[t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45572a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F b(E e10, D d10) {
        if (d10 == null) {
            return null;
        }
        return AbstractC3204c.a(e10, d10);
    }

    public static final R0 c(R0 r10, t tVar) {
        return new R0(J0.d(r10.y()), B.c(r10.v(), tVar), r10.w());
    }

    public static final int d(t tVar, int i10) {
        k.a aVar = k.f7323b;
        if (k.j(i10, aVar.a())) {
            int i11 = a.f45572a[tVar.ordinal()];
            if (i11 == 1) {
                return aVar.b();
            }
            if (i11 == 2) {
                return aVar.c();
            }
            throw new n();
        }
        if (!k.j(i10, aVar.f())) {
            return i10;
        }
        int i12 = a.f45572a[tVar.ordinal()];
        if (i12 == 1) {
            return aVar.d();
        }
        if (i12 == 2) {
            return aVar.e();
        }
        throw new n();
    }
}
