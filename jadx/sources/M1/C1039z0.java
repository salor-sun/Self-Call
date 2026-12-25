package M1;

import G1.AbstractC0879a;
import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: renamed from: M1.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1039z0 implements H1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p009a8.q f9506i = new p009a8.q() { // from class: M1.y0
        @Override // p009a8.q
        public final Object get() {
            return C1039z0.m();
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Random f9507j = new Random();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D1.V.d f9508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D1.V.b f9509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f9510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p009a8.q f9511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private H1.a f9512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private D1.V f9513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f9514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f9515h;

    /* JADX INFO: renamed from: M1.z0$a */
    private final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f9518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Z1.D.b f9519d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f9520e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f9521f;

        public a(String str, int i10, Z1.D.b bVar) {
            this.f9516a = str;
            this.f9517b = i10;
            this.f9518c = bVar == null ? -1L : bVar.f19097d;
            if (bVar == null || !bVar.b()) {
                return;
            }
            this.f9519d = bVar;
        }

        private int l(D1.V v10, D1.V v11, int i10) {
            if (i10 >= v10.t()) {
                if (i10 < v11.t()) {
                    return i10;
                }
                return -1;
            }
            v10.r(i10, C1039z0.this.f9508a);
            for (int i11 = C1039z0.this.f9508a.f3032n; i11 <= C1039z0.this.f9508a.f3033o; i11++) {
                int iF = v11.f(v10.q(i11));
                if (iF != -1) {
                    return v11.j(iF, C1039z0.this.f9509b).f2994c;
                }
            }
            return -1;
        }

        public boolean i(int i10, Z1.D.b bVar) {
            if (bVar == null) {
                return i10 == this.f9517b;
            }
            Z1.D.b bVar2 = this.f9519d;
            if (bVar2 == null) {
                return !bVar.b() && bVar.f19097d == this.f9518c;
            }
            return bVar.f19097d == bVar2.f19097d && bVar.f19095b == bVar2.f19095b && bVar.f19096c == bVar2.f19096c;
        }

        public boolean j(InterfaceC0981b.a aVar) {
            Z1.D.b bVar = aVar.f9380d;
            if (bVar == null) {
                return this.f9517b != aVar.f9379c;
            }
            long j10 = this.f9518c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f19097d > j10) {
                return true;
            }
            if (this.f9519d == null) {
                return false;
            }
            int iF = aVar.f9378b.f(bVar.f19094a);
            int iF2 = aVar.f9378b.f(this.f9519d.f19094a);
            Z1.D.b bVar2 = aVar.f9380d;
            if (bVar2.f19097d < this.f9519d.f19097d || iF < iF2) {
                return false;
            }
            if (iF > iF2) {
                return true;
            }
            if (!bVar2.b()) {
                int i10 = aVar.f9380d.f19098e;
                return i10 == -1 || i10 > this.f9519d.f19095b;
            }
            Z1.D.b bVar3 = aVar.f9380d;
            int i11 = bVar3.f19095b;
            int i12 = bVar3.f19096c;
            Z1.D.b bVar4 = this.f9519d;
            int i13 = bVar4.f19095b;
            return i11 > i13 || (i11 == i13 && i12 > bVar4.f19096c);
        }

        public void k(int i10, Z1.D.b bVar) {
            if (this.f9518c != -1 || i10 != this.f9517b || bVar == null || bVar.f19097d < C1039z0.this.n()) {
                return;
            }
            this.f9518c = bVar.f19097d;
        }

        public boolean m(D1.V v10, D1.V v11) {
            int iL = l(v10, v11, this.f9517b);
            this.f9517b = iL;
            if (iL == -1) {
                return false;
            }
            Z1.D.b bVar = this.f9519d;
            return bVar == null || v11.f(bVar.f19094a) != -1;
        }
    }

    public C1039z0() {
        this(f9506i);
    }

    private void l(a aVar) {
        if (aVar.f9518c != -1) {
            this.f9515h = aVar.f9518c;
        }
        this.f9514g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m() {
        byte[] bArr = new byte[12];
        f9507j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long n() {
        a aVar = (a) this.f9510c.get(this.f9514g);
        return (aVar == null || aVar.f9518c == -1) ? this.f9515h + 1 : aVar.f9518c;
    }

    private a o(int i10, Z1.D.b bVar) {
        a aVar = null;
        long j10 = Long.MAX_VALUE;
        for (a aVar2 : this.f9510c.values()) {
            aVar2.k(i10, bVar);
            if (aVar2.i(i10, bVar)) {
                long j11 = aVar2.f9518c;
                if (j11 == -1 || j11 < j10) {
                    aVar = aVar2;
                    j10 = j11;
                } else if (j11 == j10 && ((a) G1.Y.l(aVar)).f9519d != null && aVar2.f9519d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = (String) this.f9511d.get();
        a aVar3 = new a(str, i10, bVar);
        this.f9510c.put(str, aVar3);
        return aVar3;
    }

    private void p(InterfaceC0981b.a aVar) {
        if (aVar.f9378b.u()) {
            String str = this.f9514g;
            if (str != null) {
                l((a) AbstractC0879a.e((a) this.f9510c.get(str)));
                return;
            }
            return;
        }
        a aVar2 = (a) this.f9510c.get(this.f9514g);
        a aVarO = o(aVar.f9379c, aVar.f9380d);
        this.f9514g = aVarO.f9516a;
        c(aVar);
        Z1.D.b bVar = aVar.f9380d;
        if (bVar == null || !bVar.b()) {
            return;
        }
        if (aVar2 != null && aVar2.f9518c == aVar.f9380d.f19097d && aVar2.f9519d != null && aVar2.f9519d.f19095b == aVar.f9380d.f19095b && aVar2.f9519d.f19096c == aVar.f9380d.f19096c) {
            return;
        }
        Z1.D.b bVar2 = aVar.f9380d;
        this.f9512e.P(aVar, o(aVar.f9379c, new Z1.D.b(bVar2.f19094a, bVar2.f19097d)).f9516a, aVarO.f9516a);
    }

    @Override // M1.H1
    public synchronized String a() {
        return this.f9514g;
    }

    @Override // M1.H1
    public synchronized String b(D1.V v10, Z1.D.b bVar) {
        return o(v10.l(bVar.f19094a, this.f9509b).f2994c, bVar).f9516a;
    }

    @Override // M1.H1
    public synchronized void c(InterfaceC0981b.a aVar) {
        AbstractC0879a.e(this.f9512e);
        if (aVar.f9378b.u()) {
            return;
        }
        Z1.D.b bVar = aVar.f9380d;
        if (bVar != null) {
            if (bVar.f19097d < n()) {
                return;
            }
            a aVar2 = (a) this.f9510c.get(this.f9514g);
            if (aVar2 != null && aVar2.f9518c == -1 && aVar2.f9517b != aVar.f9379c) {
                return;
            }
        }
        a aVarO = o(aVar.f9379c, aVar.f9380d);
        if (this.f9514g == null) {
            this.f9514g = aVarO.f9516a;
        }
        Z1.D.b bVar2 = aVar.f9380d;
        if (bVar2 != null && bVar2.b()) {
            Z1.D.b bVar3 = aVar.f9380d;
            Z1.D.b bVar4 = new Z1.D.b(bVar3.f19094a, bVar3.f19097d, bVar3.f19095b);
            a aVarO2 = o(aVar.f9379c, bVar4);
            if (!aVarO2.f9520e) {
                aVarO2.f9520e = true;
                aVar.f9378b.l(aVar.f9380d.f19094a, this.f9509b);
                this.f9512e.Q(new InterfaceC0981b.a(aVar.f9377a, aVar.f9378b, aVar.f9379c, bVar4, Math.max(0L, G1.Y.B1(this.f9509b.g(aVar.f9380d.f19095b)) + this.f9509b.n()), aVar.f9382f, aVar.f9383g, aVar.f9384h, aVar.f9385i, aVar.f9386j), aVarO2.f9516a);
            }
        }
        if (!aVarO.f9520e) {
            aVarO.f9520e = true;
            this.f9512e.Q(aVar, aVarO.f9516a);
        }
        if (aVarO.f9516a.equals(this.f9514g) && !aVarO.f9521f) {
            aVarO.f9521f = true;
            this.f9512e.p0(aVar, aVarO.f9516a);
        }
    }

    @Override // M1.H1
    public synchronized void d(InterfaceC0981b.a aVar) {
        try {
            AbstractC0879a.e(this.f9512e);
            D1.V v10 = this.f9513f;
            this.f9513f = aVar.f9378b;
            Iterator it = this.f9510c.values().iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                if (!aVar2.m(v10, this.f9513f) || aVar2.j(aVar)) {
                    it.remove();
                    if (aVar2.f9520e) {
                        if (aVar2.f9516a.equals(this.f9514g)) {
                            l(aVar2);
                        }
                        this.f9512e.s0(aVar, aVar2.f9516a, false);
                    }
                }
            }
            p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // M1.H1
    public void e(H1.a aVar) {
        this.f9512e = aVar;
    }

    @Override // M1.H1
    public synchronized void f(InterfaceC0981b.a aVar, int i10) {
        try {
            AbstractC0879a.e(this.f9512e);
            boolean z10 = i10 == 0;
            Iterator it = this.f9510c.values().iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                if (aVar2.j(aVar)) {
                    it.remove();
                    if (aVar2.f9520e) {
                        boolean zEquals = aVar2.f9516a.equals(this.f9514g);
                        boolean z11 = z10 && zEquals && aVar2.f9521f;
                        if (zEquals) {
                            l(aVar2);
                        }
                        this.f9512e.s0(aVar, aVar2.f9516a, z11);
                    }
                }
            }
            p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // M1.H1
    public synchronized void g(InterfaceC0981b.a aVar) {
        H1.a aVar2;
        try {
            String str = this.f9514g;
            if (str != null) {
                l((a) AbstractC0879a.e((a) this.f9510c.get(str)));
            }
            Iterator it = this.f9510c.values().iterator();
            while (it.hasNext()) {
                a aVar3 = (a) it.next();
                it.remove();
                if (aVar3.f9520e && (aVar2 = this.f9512e) != null) {
                    aVar2.s0(aVar, aVar3.f9516a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public C1039z0(p009a8.q qVar) {
        this.f9511d = qVar;
        this.f9508a = new D1.V.d();
        this.f9509b = new D1.V.b();
        this.f9510c = new HashMap();
        this.f9513f = D1.V.f2983a;
        this.f9515h = -1L;
    }
}
