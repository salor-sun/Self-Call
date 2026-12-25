package p203o5;

import android.graphics.ColorSpace;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import p006a5.c;
import p006a5.e;
import p119i5.b;
import p132j4.n;
import p174m4.h;
import p174m4.j;
import p188n4.a;
import p357z5.d;
import p357z5.f;
import p357z5.i;

/* JADX INFO: loaded from: classes.dex */
public class k implements Closeable {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static boolean f40398D;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorSpace f40399A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f40400B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f40401C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a f40402q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n f40403r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c f40404s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f40405t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f40406u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f40407v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f40408w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f40409x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f40410y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b f40411z;

    public k(a aVar) {
        this.f40404s = c.f19939d;
        this.f40405t = -1;
        this.f40406u = 0;
        this.f40407v = -1;
        this.f40408w = -1;
        this.f40409x = 1;
        this.f40410y = -1;
        p132j4.k.b(Boolean.valueOf(a.U(aVar)));
        this.f40402q = aVar.clone();
        this.f40403r = null;
    }

    private void T() {
        c cVarD = e.d(B());
        this.f40404s = cVarD;
        Pair pairR0 = p006a5.b.b(cVarD) ? r0() : p0().b();
        if (cVarD == p006a5.b.f19923b && this.f40405t == -1) {
            if (pairR0 != null) {
                int iB = f.b(B());
                this.f40406u = iB;
                this.f40405t = f.a(iB);
                return;
            }
            return;
        }
        if (cVarD == p006a5.b.f19933l && this.f40405t == -1) {
            int iA = d.a(B());
            this.f40406u = iA;
            this.f40405t = f.a(iA);
        } else if (this.f40405t == -1) {
            this.f40405t = 0;
        }
    }

    public static boolean W(k kVar) {
        return kVar.f40405t >= 0 && kVar.f40407v >= 0 && kVar.f40408w >= 0;
    }

    public static boolean a0(k kVar) {
        return kVar != null && kVar.Y();
    }

    public static k b(k kVar) {
        if (kVar != null) {
            return kVar.a();
        }
        return null;
    }

    public static void e(k kVar) {
        if (kVar != null) {
            kVar.close();
        }
    }

    private void o0() {
        if (this.f40407v < 0 || this.f40408w < 0) {
            b0();
        }
    }

    private p357z5.e p0() throws Throwable {
        InputStream inputStreamB;
        try {
            inputStreamB = B();
            try {
                p357z5.e eVarE = p357z5.c.e(inputStreamB);
                this.f40399A = eVarE.a();
                Pair pairB = eVarE.b();
                if (pairB != null) {
                    this.f40407v = ((Integer) pairB.getFirst()).intValue();
                    this.f40408w = ((Integer) pairB.getSecond()).intValue();
                }
                if (inputStreamB != null) {
                    try {
                        inputStreamB.close();
                    } catch (IOException unused) {
                    }
                }
                return eVarE;
            } catch (Throwable th) {
                th = th;
                if (inputStreamB != null) {
                    try {
                        inputStreamB.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamB = null;
        }
    }

    private Pair r0() {
        InputStream inputStreamB = B();
        if (inputStreamB == null) {
            return null;
        }
        Pair pairF = i.f(inputStreamB);
        if (pairF != null) {
            this.f40407v = ((Integer) pairF.getFirst()).intValue();
            this.f40408w = ((Integer) pairF.getSecond()).intValue();
        }
        return pairF;
    }

    public InputStream B() {
        n nVar = this.f40403r;
        if (nVar != null) {
            return (InputStream) nVar.get();
        }
        a aVarU = a.u(this.f40402q);
        if (aVarU == null) {
            return null;
        }
        try {
            return new j((h) aVarU.M());
        } finally {
            a.E(aVarU);
        }
    }

    public void B0(int i10) {
        this.f40408w = i10;
    }

    public InputStream E() {
        return (InputStream) p132j4.k.g(B());
    }

    public void G0(c cVar) {
        this.f40404s = cVar;
    }

    public int J() {
        return this.f40409x;
    }

    public int M() {
        a aVar = this.f40402q;
        return (aVar == null || aVar.M() == null) ? this.f40410y : ((h) this.f40402q.M()).size();
    }

    public void M0(int i10) {
        this.f40405t = i10;
    }

    public void N0(int i10) {
        this.f40409x = i10;
    }

    public String P() {
        return this.f40400B;
    }

    public void Q0(String str) {
        this.f40400B = str;
    }

    public void R0(int i10) {
        this.f40407v = i10;
    }

    protected boolean S() {
        return this.f40401C;
    }

    public boolean U(int i10) {
        c cVar = this.f40404s;
        if ((cVar != p006a5.b.f19923b && cVar != p006a5.b.f19934m) || this.f40403r != null) {
            return true;
        }
        p132j4.k.g(this.f40402q);
        h hVar = (h) this.f40402q.M();
        return i10 >= 2 && hVar.l(i10 + (-2)) == -1 && hVar.l(i10 - 1) == -39;
    }

    public synchronized boolean Y() {
        return a.U(this.f40402q) || this.f40403r != null;
    }

    public k a() {
        k kVar;
        n nVar = this.f40403r;
        if (nVar != null) {
            kVar = new k(nVar, this.f40410y);
        } else {
            a aVarU = a.u(this.f40402q);
            if (aVarU == null) {
                kVar = null;
            } else {
                try {
                    kVar = new k(aVarU);
                } catch (Throwable th) {
                    a.E(aVarU);
                    throw th;
                }
            }
            a.E(aVarU);
        }
        if (kVar != null) {
            kVar.j(this);
        }
        return kVar;
    }

    public void b0() {
        if (!f40398D) {
            T();
        } else {
            if (this.f40401C) {
                return;
            }
            T();
            this.f40401C = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a.E(this.f40402q);
    }

    public int getHeight() {
        o0();
        return this.f40408w;
    }

    public int getWidth() {
        o0();
        return this.f40407v;
    }

    public int i0() {
        o0();
        return this.f40406u;
    }

    public void j(k kVar) {
        this.f40404s = kVar.z();
        this.f40407v = kVar.getWidth();
        this.f40408w = kVar.getHeight();
        this.f40405t = kVar.u0();
        this.f40406u = kVar.i0();
        this.f40409x = kVar.J();
        this.f40410y = kVar.M();
        this.f40411z = kVar.o();
        this.f40399A = kVar.s();
        this.f40401C = kVar.S();
    }

    public a m() {
        return a.u(this.f40402q);
    }

    public b o() {
        return this.f40411z;
    }

    public ColorSpace s() {
        o0();
        return this.f40399A;
    }

    public String u(int i10) {
        a aVarM = m();
        if (aVarM == null) {
            return "";
        }
        int iMin = Math.min(M(), i10);
        byte[] bArr = new byte[iMin];
        try {
            h hVar = (h) aVarM.M();
            if (hVar == null) {
                aVarM.close();
                return "";
            }
            hVar.h(0, bArr, 0, iMin);
            aVarM.close();
            StringBuilder sb2 = new StringBuilder(iMin * 2);
            for (int i11 = 0; i11 < iMin; i11++) {
                sb2.append(String.format("%02X", Byte.valueOf(bArr[i11])));
            }
            return sb2.toString();
        } catch (Throwable th) {
            aVarM.close();
            throw th;
        }
    }

    public int u0() {
        o0();
        return this.f40405t;
    }

    public void v0(b bVar) {
        this.f40411z = bVar;
    }

    public void x0(int i10) {
        this.f40406u = i10;
    }

    public c z() {
        o0();
        return this.f40404s;
    }

    public k(n nVar) {
        this.f40404s = c.f19939d;
        this.f40405t = -1;
        this.f40406u = 0;
        this.f40407v = -1;
        this.f40408w = -1;
        this.f40409x = 1;
        this.f40410y = -1;
        p132j4.k.g(nVar);
        this.f40402q = null;
        this.f40403r = nVar;
    }

    public k(n nVar, int i10) {
        this(nVar);
        this.f40410y = i10;
    }
}
