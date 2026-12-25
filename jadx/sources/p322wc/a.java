package p322wc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0612a f45090r = new C0612a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f45091s = j(0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f45092t = c.e(4611686018427387903L);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f45093u = c.e(-4611686018427387903L);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f45094q;

    /* JADX INFO: renamed from: wc.a$a, reason: collision with other inner class name */
    public static final class C0612a {
        public /* synthetic */ C0612a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0612a() {
        }
    }

    private /* synthetic */ a(long j10) {
        this.f45094q = j10;
    }

    private static final long A(long j10) {
        return j10 >> 1;
    }

    public static int B(long j10) {
        return Long.hashCode(j10);
    }

    public static final boolean C(long j10) {
        return !F(j10);
    }

    private static final boolean D(long j10) {
        return (((int) j10) & 1) == 1;
    }

    private static final boolean E(long j10) {
        return (((int) j10) & 1) == 0;
    }

    public static final boolean F(long j10) {
        return j10 == f45092t || j10 == f45093u;
    }

    public static final boolean G(long j10) {
        return j10 < 0;
    }

    public static final double H(long j10, d dVar) {
        n.g(dVar, "unit");
        if (j10 == f45092t) {
            return Double.POSITIVE_INFINITY;
        }
        if (j10 == f45093u) {
            return Double.NEGATIVE_INFINITY;
        }
        return e.a(A(j10), z(j10), dVar);
    }

    public static final long I(long j10, d dVar) {
        n.g(dVar, "unit");
        if (j10 == f45092t) {
            return Long.MAX_VALUE;
        }
        if (j10 == f45093u) {
            return Long.MIN_VALUE;
        }
        return e.b(A(j10), z(j10), dVar);
    }

    public static String J(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f45092t) {
            return "Infinity";
        }
        if (j10 == f45093u) {
            return "-Infinity";
        }
        boolean zG = G(j10);
        StringBuilder sb2 = new StringBuilder();
        if (zG) {
            sb2.append('-');
        }
        long jM = m(j10);
        long jO = o(jM);
        int iN = n(jM);
        int iW = w(jM);
        int iY = y(jM);
        int iX = x(jM);
        int i10 = 0;
        boolean z10 = jO != 0;
        boolean z11 = iN != 0;
        boolean z12 = iW != 0;
        boolean z13 = (iY == 0 && iX == 0) ? false : true;
        if (z10) {
            sb2.append(jO);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iN);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iW);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iY != 0 || z10 || z11 || z12) {
                a(j10, sb2, iY, iX, 9, "s", false);
            } else if (iX >= 1000000) {
                a(j10, sb2, iX / 1000000, iX % 1000000, 6, "ms", false);
            } else if (iX >= 1000) {
                a(j10, sb2, iX / 1000, iX % 1000, 3, "us", false);
            } else {
                sb2.append(iX);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (zG && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    public static final long K(long j10) {
        return c.d(-A(j10), ((int) j10) & 1);
    }

    private static final void a(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String strR0 = q.r0(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strR0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strR0.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strR0, 0, ((i13 + 3) / 3) * 3);
                n.f(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strR0, 0, i15);
                n.f(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    public static final /* synthetic */ a f(long j10) {
        return new a(j10);
    }

    public static int h(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return n.i(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return G(j10) ? -i10 : i10;
    }

    public static long j(long j10) {
        if (!b.a()) {
            return j10;
        }
        if (E(j10)) {
            long jA = A(j10);
            if (-4611686018426999999L <= jA && jA < 4611686018427000000L) {
                return j10;
            }
            throw new AssertionError(A(j10) + " ns is out of nanoseconds range");
        }
        long jA2 = A(j10);
        if (-4611686018427387903L > jA2 || jA2 >= 4611686018427387904L) {
            throw new AssertionError(A(j10) + " ms is out of milliseconds range");
        }
        long jA3 = A(j10);
        if (-4611686018426L > jA3 || jA3 >= 4611686018427L) {
            return j10;
        }
        throw new AssertionError(A(j10) + " ms is denormalized");
    }

    public static boolean l(long j10, Object obj) {
        return (obj instanceof a) && j10 == ((a) obj).L();
    }

    public static final long m(long j10) {
        return G(j10) ? K(j10) : j10;
    }

    public static final int n(long j10) {
        if (F(j10)) {
            return 0;
        }
        return (int) (p(j10) % ((long) 24));
    }

    public static final long o(long j10) {
        return I(j10, d.DAYS);
    }

    public static final long p(long j10) {
        return I(j10, d.HOURS);
    }

    public static final long q(long j10) {
        return (D(j10) && C(j10)) ? A(j10) : I(j10, d.MILLISECONDS);
    }

    public static final long r(long j10) {
        return I(j10, d.MINUTES);
    }

    public static final long s(long j10) {
        return I(j10, d.SECONDS);
    }

    public static final int w(long j10) {
        if (F(j10)) {
            return 0;
        }
        return (int) (r(j10) % ((long) 60));
    }

    public static final int x(long j10) {
        if (F(j10)) {
            return 0;
        }
        return (int) (D(j10) ? c.h(A(j10) % ((long) 1000)) : A(j10) % ((long) 1000000000));
    }

    public static final int y(long j10) {
        if (F(j10)) {
            return 0;
        }
        return (int) (s(j10) % ((long) 60));
    }

    private static final d z(long j10) {
        return E(j10) ? d.NANOSECONDS : d.MILLISECONDS;
    }

    public final /* synthetic */ long L() {
        return this.f45094q;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return g(((a) obj).L());
    }

    public boolean equals(Object obj) {
        return l(this.f45094q, obj);
    }

    public int g(long j10) {
        return h(this.f45094q, j10);
    }

    public int hashCode() {
        return B(this.f45094q);
    }

    public String toString() {
        return J(this.f45094q);
    }
}
