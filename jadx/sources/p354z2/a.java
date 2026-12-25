package p354z2;

import D1.J;
import G1.AbstractC0879a;
import java.util.ArrayDeque;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f45869a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f45870b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f45871c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p354z2.b f45872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f45874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f45875g;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f45876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f45877b;

        private b(int i10, long j10) {
            this.f45876a = i10;
            this.f45877b = j10;
        }
    }

    private long c(InterfaceC2473q interfaceC2473q) {
        interfaceC2473q.d();
        while (true) {
            interfaceC2473q.o(this.f45869a, 0, 4);
            int iC = g.c(this.f45869a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.f45869a, iC, false);
                if (this.f45872d.f(iA)) {
                    interfaceC2473q.m(iC);
                    return iA;
                }
            }
            interfaceC2473q.m(1);
        }
    }

    private double d(InterfaceC2473q interfaceC2473q, int i10) {
        long jE = e(interfaceC2473q, i10);
        return i10 == 4 ? Float.intBitsToFloat((int) jE) : Double.longBitsToDouble(jE);
    }

    private long e(InterfaceC2473q interfaceC2473q, int i10) {
        interfaceC2473q.readFully(this.f45869a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.f45869a[i11] & 255));
        }
        return j10;
    }

    private static String f(InterfaceC2473q interfaceC2473q, int i10) {
        if (i10 == 0) {
            return "";
        }
        byte[] bArr = new byte[i10];
        interfaceC2473q.readFully(bArr, 0, i10);
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        return new String(bArr, 0, i10);
    }

    @Override // p354z2.c
    public void a(p354z2.b bVar) {
        this.f45872d = bVar;
    }

    @Override // p354z2.c
    public boolean b(InterfaceC2473q interfaceC2473q) throws J {
        AbstractC0879a.i(this.f45872d);
        while (true) {
            b bVar = (b) this.f45870b.peek();
            if (bVar != null && interfaceC2473q.getPosition() >= bVar.f45877b) {
                this.f45872d.a(((b) this.f45870b.pop()).f45876a);
                return true;
            }
            if (this.f45873e == 0) {
                long jD = this.f45871c.d(interfaceC2473q, true, false, 4);
                if (jD == -2) {
                    jD = c(interfaceC2473q);
                }
                if (jD == -1) {
                    return false;
                }
                this.f45874f = (int) jD;
                this.f45873e = 1;
            }
            if (this.f45873e == 1) {
                this.f45875g = this.f45871c.d(interfaceC2473q, false, true, 8);
                this.f45873e = 2;
            }
            int iE = this.f45872d.e(this.f45874f);
            if (iE != 0) {
                if (iE == 1) {
                    long position = interfaceC2473q.getPosition();
                    this.f45870b.push(new b(this.f45874f, this.f45875g + position));
                    this.f45872d.h(this.f45874f, position, this.f45875g);
                    this.f45873e = 0;
                    return true;
                }
                if (iE == 2) {
                    long j10 = this.f45875g;
                    if (j10 <= 8) {
                        this.f45872d.d(this.f45874f, e(interfaceC2473q, (int) j10));
                        this.f45873e = 0;
                        return true;
                    }
                    throw J.a("Invalid integer size: " + this.f45875g, null);
                }
                if (iE == 3) {
                    long j11 = this.f45875g;
                    if (j11 <= 2147483647L) {
                        this.f45872d.g(this.f45874f, f(interfaceC2473q, (int) j11));
                        this.f45873e = 0;
                        return true;
                    }
                    throw J.a("String element size: " + this.f45875g, null);
                }
                if (iE == 4) {
                    this.f45872d.c(this.f45874f, (int) this.f45875g, interfaceC2473q);
                    this.f45873e = 0;
                    return true;
                }
                if (iE != 5) {
                    throw J.a("Invalid element type " + iE, null);
                }
                long j12 = this.f45875g;
                if (j12 == 4 || j12 == 8) {
                    this.f45872d.b(this.f45874f, d(interfaceC2473q, (int) j12));
                    this.f45873e = 0;
                    return true;
                }
                throw J.a("Invalid float size: " + this.f45875g, null);
            }
            interfaceC2473q.m((int) this.f45875g);
            this.f45873e = 0;
        }
    }

    @Override // p354z2.c
    public void reset() {
        this.f45873e = 0;
        this.f45870b.clear();
        this.f45871c.e();
    }
}
