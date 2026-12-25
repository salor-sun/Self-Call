package p031c2;

import D1.C0739v;
import D1.V;
import D1.X;
import G1.AbstractC0899v;
import G1.InterfaceC0887i;
import G1.Y;
import Z1.D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p003a2.m;
import p003a2.n;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1940x;
import p023b8.E;
import p023b8.InterfaceC1942z;
import p046d2.d;

/* JADX INFO: renamed from: c2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1958a extends AbstractC1960c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d f27641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f27642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f27643k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f27644l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f27645m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f27646n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f27647o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f27648p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC1937u f27649q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC0887i f27650r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f27651s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f27652t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f27653u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f27654v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private m f27655w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f27656x;

    /* JADX INFO: renamed from: c2.a$a, reason: collision with other inner class name */
    public static final class C0378a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f27657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f27658b;

        public C0378a(long j10, long j11) {
            this.f27657a = j10;
            this.f27658b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0378a)) {
                return false;
            }
            C0378a c0378a = (C0378a) obj;
            return this.f27657a == c0378a.f27657a && this.f27658b == c0378a.f27658b;
        }

        public int hashCode() {
            return (((int) this.f27657a) * 31) + ((int) this.f27658b);
        }
    }

    /* JADX INFO: renamed from: c2.a$b */
    public static class b implements A.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f27659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f27660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f27661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f27662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f27663e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f27664f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f27665g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final InterfaceC0887i f27666h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0015  */
        @Override // c2.A.b
        public final A[] a(A.a[] aVarArr, d dVar, D.b bVar, V v10) {
            d dVar2;
            A aB;
            AbstractC1937u abstractC1937uY = C1958a.y(aVarArr);
            A[] aArr = new A[aVarArr.length];
            int i10 = 0;
            while (i10 < aVarArr.length) {
                A.a aVar = aVarArr[i10];
                if (aVar != null) {
                    int[] iArr = aVar.f27621b;
                    if (iArr.length == 0) {
                        dVar2 = dVar;
                    } else {
                        if (iArr.length == 1) {
                            aB = new B(aVar.f27620a, iArr[0], aVar.f27622c);
                            dVar2 = dVar;
                        } else {
                            dVar2 = dVar;
                            aB = b(aVar.f27620a, iArr, aVar.f27622c, dVar2, (AbstractC1937u) abstractC1937uY.get(i10));
                        }
                        aArr[i10] = aB;
                    }
                } else {
                    dVar2 = dVar;
                }
                i10++;
                dVar = dVar2;
            }
            return aArr;
        }

        protected C1958a b(X x10, int[] iArr, int i10, d dVar, AbstractC1937u abstractC1937u) {
            return new C1958a(x10, iArr, i10, dVar, this.f27659a, this.f27660b, this.f27661c, this.f27662d, this.f27663e, this.f27664f, this.f27665g, abstractC1937u, this.f27666h);
        }

        public b(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, 1279, 719, f10, 0.75f, InterfaceC0887i.f6170a);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10, float f11, InterfaceC0887i interfaceC0887i) {
            this.f27659a = i10;
            this.f27660b = i11;
            this.f27661c = i12;
            this.f27662d = i13;
            this.f27663e = i14;
            this.f27664f = f10;
            this.f27665g = f11;
            this.f27666h = interfaceC0887i;
        }
    }

    protected C1958a(X x10, int[] iArr, int i10, d dVar, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List list, InterfaceC0887i interfaceC0887i) {
        long j13;
        super(x10, iArr, i10);
        if (j12 < j10) {
            AbstractC0899v.i("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j13 = j10;
        } else {
            j13 = j12;
        }
        this.f27641i = dVar;
        this.f27642j = j10 * 1000;
        this.f27643k = j11 * 1000;
        this.f27644l = j13 * 1000;
        this.f27645m = i11;
        this.f27646n = i12;
        this.f27647o = f10;
        this.f27648p = f11;
        this.f27649q = AbstractC1937u.z(list);
        this.f27650r = interfaceC0887i;
        this.f27651s = 1.0f;
        this.f27653u = 0;
        this.f27654v = -9223372036854775807L;
        this.f27656x = -2147483647L;
    }

    private long A(List list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        m mVar = (m) AbstractC1940x.d(list);
        long j10 = mVar.f19836g;
        if (j10 != -9223372036854775807L) {
            long j11 = mVar.f19837h;
            if (j11 != -9223372036854775807L) {
                return j11 - j10;
            }
        }
        return -9223372036854775807L;
    }

    private long C(n[] nVarArr, List list) {
        int i10 = this.f27652t;
        if (i10 < nVarArr.length && nVarArr[i10].next()) {
            n nVar = nVarArr[this.f27652t];
            return nVar.b() - nVar.a();
        }
        for (n nVar2 : nVarArr) {
            if (nVar2.next()) {
                return nVar2.b() - nVar2.a();
            }
        }
        return A(list);
    }

    private static long[][] D(A.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            A.a aVar = aVarArr[i10];
            if (aVar == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[aVar.f27621b.length];
                int i11 = 0;
                while (true) {
                    int[] iArr = aVar.f27621b;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    long j10 = aVar.f27620a.c(iArr[i11]).f3352j;
                    long[] jArr2 = jArr[i10];
                    if (j10 == -1) {
                        j10 = 0;
                    }
                    jArr2[i11] = j10;
                    i11++;
                }
                Arrays.sort(jArr[i10]);
            }
        }
        return jArr;
    }

    private static AbstractC1937u E(long[][] jArr) {
        InterfaceC1942z interfaceC1942zE = E.c().a().e();
        for (int i10 = 0; i10 < jArr.length; i10++) {
            long[] jArr2 = jArr[i10];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i11 = 0;
                while (true) {
                    long[] jArr3 = jArr[i10];
                    double dLog = 0.0d;
                    if (i11 >= jArr3.length) {
                        break;
                    }
                    long j10 = jArr3[i11];
                    if (j10 != -1) {
                        dLog = Math.log(j10);
                    }
                    dArr[i11] = dLog;
                    i11++;
                }
                int i12 = length - 1;
                double d10 = dArr[i12] - dArr[0];
                int i13 = 0;
                while (i13 < i12) {
                    double d11 = dArr[i13];
                    i13++;
                    interfaceC1942zE.put(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i13]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i10));
                }
            }
        }
        return AbstractC1937u.z(interfaceC1942zE.values());
    }

    private long F(long j10) {
        long jG = this.f27641i.g();
        this.f27656x = jG;
        long j11 = (long) (jG * this.f27647o);
        long jA = this.f27641i.a();
        if (jA == -9223372036854775807L || j10 == -9223372036854775807L) {
            return (long) (j11 / this.f27651s);
        }
        float f10 = j10;
        return (long) ((j11 * Math.max((f10 / this.f27651s) - jA, 0.0f)) / f10);
    }

    private long G(long j10, long j11) {
        if (j10 == -9223372036854775807L) {
            return this.f27642j;
        }
        if (j11 != -9223372036854775807L) {
            j10 -= j11;
        }
        return Math.min((long) (j10 * this.f27648p), this.f27642j);
    }

    private static void v(List list, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            AbstractC1937u.a aVar = (AbstractC1937u.a) list.get(i10);
            if (aVar != null) {
                aVar.a(new C0378a(j10, jArr[i10]));
            }
        }
    }

    private int x(long j10, long j11) {
        long jZ = z(j11);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f27668b; i11++) {
            if (j10 == Long.MIN_VALUE || !a(i11, j10)) {
                C0739v c0739vE = e(i11);
                if (w(c0739vE, c0739vE.f3352j, jZ)) {
                    return i11;
                }
                i10 = i11;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC1937u y(A.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (A.a aVar : aVarArr) {
            if (aVar == null || aVar.f27621b.length <= 1) {
                arrayList.add(null);
            } else {
                AbstractC1937u.a aVarS = AbstractC1937u.s();
                aVarS.a(new C0378a(0L, 0L));
                arrayList.add(aVarS);
            }
        }
        long[][] jArrD = D(aVarArr);
        int[] iArr = new int[jArrD.length];
        long[] jArr = new long[jArrD.length];
        for (int i10 = 0; i10 < jArrD.length; i10++) {
            long[] jArr2 = jArrD[i10];
            jArr[i10] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        v(arrayList, jArr);
        AbstractC1937u abstractC1937uE = E(jArrD);
        for (int i11 = 0; i11 < abstractC1937uE.size(); i11++) {
            int iIntValue = ((Integer) abstractC1937uE.get(i11)).intValue();
            int i12 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i12;
            jArr[iIntValue] = jArrD[iIntValue][i12];
            v(arrayList, jArr);
        }
        for (int i13 = 0; i13 < aVarArr.length; i13++) {
            if (arrayList.get(i13) != null) {
                jArr[i13] = jArr[i13] * 2;
            }
        }
        v(arrayList, jArr);
        AbstractC1937u.a aVarS2 = AbstractC1937u.s();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            AbstractC1937u.a aVar2 = (AbstractC1937u.a) arrayList.get(i14);
            aVarS2.a(aVar2 == null ? AbstractC1937u.F() : aVar2.k());
        }
        return aVarS2.k();
    }

    private long z(long j10) {
        long jF = F(j10);
        if (this.f27649q.isEmpty()) {
            return jF;
        }
        int i10 = 1;
        while (i10 < this.f27649q.size() - 1 && ((C0378a) this.f27649q.get(i10)).f27657a < jF) {
            i10++;
        }
        C0378a c0378a = (C0378a) this.f27649q.get(i10 - 1);
        C0378a c0378a2 = (C0378a) this.f27649q.get(i10);
        long j11 = c0378a.f27657a;
        float f10 = (jF - j11) / (c0378a2.f27657a - j11);
        long j12 = c0378a.f27658b;
        return j12 + ((long) (f10 * (c0378a2.f27658b - j12)));
    }

    protected long B() {
        return this.f27644l;
    }

    protected boolean H(long j10, List list) {
        long j11 = this.f27654v;
        if (j11 == -9223372036854775807L || j10 - j11 >= 1000) {
            return true;
        }
        return (list.isEmpty() || ((m) AbstractC1940x.d(list)).equals(this.f27655w)) ? false : true;
    }

    @Override // p031c2.A
    public int c() {
        return this.f27652t;
    }

    @Override // p031c2.AbstractC1960c, p031c2.A
    public void disable() {
        this.f27655w = null;
    }

    @Override // p031c2.AbstractC1960c, p031c2.A
    public void enable() {
        this.f27654v = -9223372036854775807L;
        this.f27655w = null;
    }

    @Override // p031c2.AbstractC1960c, p031c2.A
    public void h(float f10) {
        this.f27651s = f10;
    }

    @Override // p031c2.A
    public Object i() {
        return null;
    }

    @Override // p031c2.AbstractC1960c, p031c2.A
    public int n(long j10, List list) {
        int i10;
        int i11;
        long jE = this.f27650r.e();
        if (!H(jE, list)) {
            return list.size();
        }
        this.f27654v = jE;
        this.f27655w = list.isEmpty() ? null : (m) AbstractC1940x.d(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jQ0 = Y.q0(((m) list.get(size - 1)).f19836g - j10, this.f27651s);
        long jB = B();
        if (jQ0 >= jB) {
            C0739v c0739vE = e(x(jE, A(list)));
            for (int i12 = 0; i12 < size; i12++) {
                m mVar = (m) list.get(i12);
                C0739v c0739v = mVar.f19833d;
                if (Y.q0(mVar.f19836g - j10, this.f27651s) >= jB && c0739v.f3352j < c0739vE.f3352j && (i10 = c0739v.f3365w) != -1 && i10 <= this.f27646n && (i11 = c0739v.f3364v) != -1 && i11 <= this.f27645m && i10 < c0739vE.f3365w) {
                    return i12;
                }
            }
        }
        return size;
    }

    @Override // p031c2.A
    public int q() {
        return this.f27653u;
    }

    @Override // p031c2.A
    public void r(long j10, long j11, long j12, List list, n[] nVarArr) {
        long jE = this.f27650r.e();
        long jC = C(nVarArr, list);
        int i10 = this.f27653u;
        if (i10 == 0) {
            this.f27653u = 1;
            this.f27652t = x(jE, jC);
            return;
        }
        int i11 = this.f27652t;
        int iD = list.isEmpty() ? -1 : d(((m) AbstractC1940x.d(list)).f19833d);
        if (iD != -1) {
            i10 = ((m) AbstractC1940x.d(list)).f19834e;
            i11 = iD;
        }
        int iX = x(jE, jC);
        if (iX != i11 && !a(i11, jE)) {
            C0739v c0739vE = e(i11);
            C0739v c0739vE2 = e(iX);
            long jG = G(j12, jC);
            int i12 = c0739vE2.f3352j;
            int i13 = c0739vE.f3352j;
            if ((i12 > i13 && j11 < jG) || (i12 < i13 && j11 >= this.f27643k)) {
                iX = i11;
            }
        }
        if (iX != i11) {
            i10 = 3;
        }
        this.f27653u = i10;
        this.f27652t = iX;
    }

    protected boolean w(C0739v c0739v, int i10, long j10) {
        return ((long) i10) <= j10;
    }
}
