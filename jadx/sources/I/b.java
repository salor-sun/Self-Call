package I;

import Na.AbstractC1193n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.J;
import p026bb.n;
import p225q.L;
import p225q.O;
import p225q.U;
import p225q.V;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f7228a;

    private /* synthetic */ b(O o10) {
        this.f7228a = o10;
    }

    public static final void a(O o10, Object obj, Object obj2) {
        int iN = o10.n(obj);
        boolean z10 = iN < 0;
        Object obj3 = z10 ? null : o10.f41702c[iN];
        J.l(obj3);
        if (obj3 != null) {
            if (obj3 instanceof L) {
                n.e(obj3, "null cannot be cast to non-null type androidx.collection.MutableObjectList<kotlin.Any>");
                L l10 = (L) obj3;
                l10.k(obj2);
                obj2 = l10;
            } else {
                obj2 = V.c(obj3, obj2);
            }
        }
        if (!z10) {
            o10.f41702c[iN] = obj2;
            return;
        }
        int i10 = ~iN;
        o10.f41701b[i10] = obj;
        o10.f41702c[i10] = obj2;
    }

    public static final /* synthetic */ b b(O o10) {
        return new b(o10);
    }

    public static final void c(O o10) {
        o10.k();
    }

    public static /* synthetic */ O e(O o10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        int i11 = 1;
        if ((i10 & 1) != 0) {
            o10 = new O(0, i11, null);
        }
        return d(o10);
    }

    public static final boolean f(O o10, Object obj) {
        return o10.b(obj);
    }

    public static boolean g(O o10, Object obj) {
        return (obj instanceof b) && n.c(o10, ((b) obj).o());
    }

    public static int h(O o10) {
        return o10.hashCode();
    }

    public static final boolean i(O o10) {
        return o10.h();
    }

    public static final boolean j(O o10) {
        return o10.i();
    }

    public static final Object k(O o10, Object obj) {
        Object objE = o10.e(obj);
        if (objE == null) {
            return null;
        }
        if (!(objE instanceof L)) {
            o10.u(obj);
            return objE;
        }
        L l10 = (L) objE;
        Object objR = l10.r(0);
        if (l10.f()) {
            o10.u(obj);
        }
        if (l10.d() == 1) {
            o10.x(obj, l10.b());
        }
        return objR;
    }

    public static final Object l(O o10, Object obj) {
        Object objE = o10.e(obj);
        if (objE == null) {
            return null;
        }
        if (!(objE instanceof L)) {
            o10.u(obj);
            return objE;
        }
        L l10 = (L) objE;
        Object objA = a.a(l10);
        n.e(objA, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (l10.f()) {
            o10.u(obj);
        }
        if (l10.d() == 1) {
            o10.x(obj, l10.b());
        }
        return objA;
    }

    public static final void m(O o10, Object obj, Function1 function1) {
        Object objE = o10.e(obj);
        if (objE != null) {
            if (!(objE instanceof L)) {
                if (((Boolean) function1.c(objE)).booleanValue()) {
                    o10.u(obj);
                    return;
                }
                return;
            }
            L l10 = (L) objE;
            int i10 = l10.f41686b;
            Object[] objArr = l10.f41685a;
            int i11 = 0;
            p111hb.f fVarQ = p111hb.g.q(0, i10);
            int iN = fVarQ.n();
            int iO = fVarQ.o();
            if (iN <= iO) {
                while (true) {
                    objArr[iN - i11] = objArr[iN];
                    if (((Boolean) function1.c(objArr[iN])).booleanValue()) {
                        i11++;
                    }
                    if (iN == iO) {
                        break;
                    } else {
                        iN++;
                    }
                }
            }
            AbstractC1193n.v(objArr, null, i10 - i11, i10);
            l10.f41686b -= i11;
            if (l10.f()) {
                o10.u(obj);
            }
            if (l10.d() == 0) {
                o10.x(obj, l10.b());
            }
        }
    }

    public static String n(O o10) {
        return "MultiValueMap(map=" + o10 + ')';
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0066 A[LOOP:0: B:9:0x001d->B:22:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 A[EDGE_INSN: B:25:0x0069->B:23:0x0069 BREAK  A[LOOP:0: B:9:0x001d->B:22:0x0066], SYNTHETIC] */
    public static final U p(O o10) {
        if (o10.h()) {
            return V.b();
        }
        L l10 = new L(0, 1, null);
        Object[] objArr = o10.f41702c;
        long[] jArr = o10.f41700a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            Object obj = objArr[(i10 << 3) + i12];
                            if (obj instanceof L) {
                                n.e(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>");
                                l10.m((L) obj);
                            } else {
                                n.e(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                                l10.k(obj);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return l10;
    }

    public boolean equals(Object obj) {
        return g(this.f7228a, obj);
    }

    public int hashCode() {
        return h(this.f7228a);
    }

    public final /* synthetic */ O o() {
        return this.f7228a;
    }

    public String toString() {
        return n(this.f7228a);
    }

    public static O d(O o10) {
        return o10;
    }
}
