package R2;

import D1.BinderC0727i;
import G1.AbstractC0879a;
import G1.AbstractC0886h;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;

/* JADX INFO: renamed from: R2.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1436w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f15291g = G1.Y.G0(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f15292h = G1.Y.G0(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f15293i = G1.Y.G0(2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f15294j = G1.Y.G0(3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f15295k = G1.Y.G0(4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f15296l = G1.Y.G0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T2 f15301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q6 f15302f;

    private C1436w(int i10, long j10, T2 t10, Q6 q10, Object obj, int i11) {
        this.f15297a = i10;
        this.f15298b = j10;
        this.f15301e = t10;
        this.f15302f = q10;
        this.f15299c = obj;
        this.f15300d = i11;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    private static C1436w a(Bundle bundle, Integer num) {
        Q6 q10;
        Q6 q11;
        int i10;
        Bundle bundle2;
        IBinder iBinderA;
        int i11 = bundle.getInt(f15291g, 0);
        long j10 = bundle.getLong(f15292h, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(f15293i);
        Object objB = null;
        T2 t2A = bundle3 == null ? null : T2.a(bundle3);
        Bundle bundle4 = bundle.getBundle(f15296l);
        if (bundle4 == null) {
            if (i11 != 0) {
                q11 = new Q6(i11, "no error message provided");
            } else {
                q10 = null;
            }
            i10 = bundle.getInt(f15295k);
            if (i10 != 1) {
                if (i10 != 2) {
                    AbstractC0879a.g(num != null || num.intValue() == 2);
                    bundle2 = bundle.getBundle(f15294j);
                    if (bundle2 != null) {
                        objB = D1.A.b(bundle2);
                    }
                } else if (i10 != 3) {
                    AbstractC0879a.g(num != null || num.intValue() == 3);
                    iBinderA = U0.i.a(bundle, f15294j);
                    if (iBinderA != null) {
                        objB = AbstractC0886h.d(new C1420u(), BinderC0727i.a(iBinderA));
                    }
                } else if (i10 != 4) {
                    throw new IllegalStateException();
                }
            }
            return new C1436w(i11, j10, t2A, q10, objB, i10);
        }
        q11 = Q6.a(bundle4);
        q10 = q11;
        i10 = bundle.getInt(f15295k);
        if (i10 != 1) {
            if (i10 != 2) {
                AbstractC0879a.g(num != null || num.intValue() == 2);
                bundle2 = bundle.getBundle(f15294j);
                if (bundle2 != null) {
                    objB = D1.A.b(bundle2);
                }
            } else if (i10 != 3) {
                AbstractC0879a.g(num != null || num.intValue() == 3);
                iBinderA = U0.i.a(bundle, f15294j);
                if (iBinderA != null) {
                    objB = AbstractC0886h.d(new C1420u(), BinderC0727i.a(iBinderA));
                }
            } else if (i10 != 4) {
                throw new IllegalStateException();
            }
        }
        return new C1436w(i11, j10, t2A, q10, objB, i10);
    }

    public static C1436w b(Bundle bundle) {
        return a(bundle, null);
    }

    public static C1436w c(int i10) {
        return d(new Q6(i10, "no error message provided", Bundle.EMPTY));
    }

    public static C1436w d(Q6 q10) {
        return new C1436w(q10.f14684a, SystemClock.elapsedRealtime(), null, q10, null, 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r2 != 4) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle e() {
        /*
            r5 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = R2.C1436w.f15291g
            int r2 = r5.f15297a
            r0.putInt(r1, r2)
            java.lang.String r1 = R2.C1436w.f15292h
            long r2 = r5.f15298b
            r0.putLong(r1, r2)
            R2.T2 r1 = r5.f15301e
            if (r1 == 0) goto L20
            java.lang.String r2 = R2.C1436w.f15293i
            android.os.Bundle r1 = r1.b()
            r0.putBundle(r2, r1)
        L20:
            R2.Q6 r1 = r5.f15302f
            if (r1 == 0) goto L2d
            java.lang.String r2 = R2.C1436w.f15296l
            android.os.Bundle r1 = r1.b()
            r0.putBundle(r2, r1)
        L2d:
            java.lang.String r1 = R2.C1436w.f15295k
            int r2 = r5.f15300d
            r0.putInt(r1, r2)
            java.lang.Object r1 = r5.f15299c
            if (r1 != 0) goto L39
            goto L47
        L39:
            int r2 = r5.f15300d
            r3 = 1
            if (r2 == r3) goto L6c
            r3 = 2
            if (r2 == r3) goto L60
            r1 = 3
            if (r2 == r1) goto L48
            r1 = 4
            if (r2 == r1) goto L6c
        L47:
            return r0
        L48:
            java.lang.String r1 = R2.C1436w.f15294j
            D1.i r2 = new D1.i
            java.lang.Object r3 = r5.f15299c
            b8.u r3 = (p023b8.AbstractC1937u) r3
            R2.v r4 = new R2.v
            r4.<init>()
            b8.u r3 = G1.AbstractC0886h.i(r3, r4)
            r2.<init>(r3)
            U0.i.b(r0, r1, r2)
            return r0
        L60:
            java.lang.String r2 = R2.C1436w.f15294j
            D1.A r1 = (D1.A) r1
            android.os.Bundle r1 = r1.e()
            r0.putBundle(r2, r1)
            return r0
        L6c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: R2.C1436w.e():android.os.Bundle");
    }
}
