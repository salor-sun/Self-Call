package N1;

import G1.AbstractC0879a;
import java.math.RoundingMode;
import p102h2.AbstractC2474s;

/* JADX INFO: loaded from: classes.dex */
public class W implements P.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f11251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f11252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f11253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f11254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final int f11255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11257h;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11258a = 250000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f11259b = 750000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11260c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f11261d = 250000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f11262e = 50000000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f11263f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f11264g = 4;

        public W h() {
            return new W(this);
        }
    }

    protected W(a aVar) {
        this.f11251b = aVar.f11258a;
        this.f11252c = aVar.f11259b;
        this.f11253d = aVar.f11260c;
        this.f11254e = aVar.f11261d;
        this.f11255f = aVar.f11262e;
        this.f11256g = aVar.f11263f;
        this.f11257h = aVar.f11264g;
    }

    protected static int b(int i10, int i11, int i12) {
        return p066e8.f.e(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    private static int d(int i10) {
        int iB = AbstractC2474s.b(i10);
        AbstractC0879a.g(iB != -2147483647);
        return iB;
    }

    @Override // N1.P.e
    public int a(int i10, int i11, int i12, int i13, int i14, int i15, double d10) {
        return (((Math.max(i10, (int) (((double) c(i10, i11, i12, i13, i14, i15)) * d10)) + i13) - 1) / i13) * i13;
    }

    protected int c(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i12 == 0) {
            return g(i10, i14, i13);
        }
        if (i12 == 1) {
            return e(i11);
        }
        if (i12 == 2) {
            return f(i11, i15);
        }
        throw new IllegalArgumentException();
    }

    protected int e(int i10) {
        return p066e8.f.e((((long) this.f11255f) * ((long) d(i10))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    protected int f(int i10, int i11) {
        int i12;
        int iD;
        int i13 = this.f11254e;
        if (i10 != 5) {
            if (i10 == 8) {
                i12 = this.f11257h;
            }
            if (i11 != -1) {
                iD = p052d8.d.b(i11, 8, RoundingMode.CEILING);
            } else {
                iD = d(i10);
            }
            return p066e8.f.e((((long) i13) * ((long) iD)) / 1000000);
        }
        i12 = this.f11256g;
        i13 *= i12;
        if (i11 != -1) {
            iD = p052d8.d.b(i11, 8, RoundingMode.CEILING);
        } else {
            iD = d(i10);
        }
        return p066e8.f.e((((long) i13) * ((long) iD)) / 1000000);
    }

    protected int g(int i10, int i11, int i12) {
        return G1.Y.r(i10 * this.f11253d, b(this.f11251b, i11, i12), b(this.f11252c, i11, i12));
    }
}
