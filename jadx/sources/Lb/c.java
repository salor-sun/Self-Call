package Lb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final c f8720b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static Sb.r f8721c0 = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f8722A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List f8723B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f8724C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private List f8725D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private List f8726E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f8727F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private List f8728G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private List f8729H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private List f8730I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private List f8731J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private List f8732K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private List f8733L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f8734M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f8735N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private r f8736O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f8737P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private List f8738Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f8739R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private List f8740S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private List f8741T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f8742U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private u f8743V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private List f8744W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private x f8745X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private List f8746Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private byte f8747Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f8748a0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f8749s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8750t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8751u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8752v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8753w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f8754x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f8755y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f8756z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public c c(Sb.e eVar, Sb.g gVar) {
            return new c(eVar, gVar);
        }
    }

    /* JADX INFO: renamed from: Lb.c$c, reason: collision with other inner class name */
    public enum EnumC0143c implements Sb.j.a {
        CLASS(0, 0),
        INTERFACE(1, 1),
        ENUM_CLASS(2, 2),
        ENUM_ENTRY(3, 3),
        ANNOTATION_CLASS(4, 4),
        OBJECT(5, 5),
        COMPANION_OBJECT(6, 6);


        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static Sb.j.b f8790y = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f8792q;

        /* JADX INFO: renamed from: Lb.c$c$a */
        static class a implements Sb.j.b {
            a() {
            }

            @Override // Sb.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public EnumC0143c a(int i10) {
                return EnumC0143c.a(i10);
            }
        }

        EnumC0143c(int i10, int i11) {
            this.f8792q = i11;
        }

        public static EnumC0143c a(int i10) {
            switch (i10) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    return CLASS;
                case 1:
                    return INTERFACE;
                case 2:
                    return ENUM_CLASS;
                case 3:
                    return ENUM_ENTRY;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    return ANNOTATION_CLASS;
                case 5:
                    return OBJECT;
                case 6:
                    return COMPANION_OBJECT;
                default:
                    return null;
            }
        }

        @Override // Sb.j.a
        public final int b() {
            return this.f8792q;
        }
    }

    static {
        c cVar = new c(true);
        f8720b0 = cVar;
        cVar.w1();
    }

    public static c A1(InputStream inputStream, Sb.g gVar) {
        return (c) f8721c0.a(inputStream, gVar);
    }

    public static c C0() {
        return f8720b0;
    }

    private void w1() {
        this.f8751u = 6;
        this.f8752v = 0;
        this.f8753w = 0;
        List list = Collections.EMPTY_LIST;
        this.f8754x = list;
        this.f8755y = list;
        this.f8756z = list;
        this.f8723B = list;
        this.f8725D = list;
        this.f8726E = list;
        this.f8728G = list;
        this.f8729H = list;
        this.f8730I = list;
        this.f8731J = list;
        this.f8732K = list;
        this.f8733L = list;
        this.f8735N = 0;
        this.f8736O = r.X();
        this.f8737P = 0;
        this.f8738Q = list;
        this.f8740S = list;
        this.f8741T = list;
        this.f8743V = u.w();
        this.f8744W = list;
        this.f8745X = x.u();
        this.f8746Y = list;
    }

    public static b x1() {
        return b.v();
    }

    public static b y1(c cVar) {
        return x1().k(cVar);
    }

    public List A0() {
        return this.f8726E;
    }

    public List B0() {
        return this.f8725D;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public b c() {
        return y1(this);
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public c h() {
        return f8720b0;
    }

    public h E0(int i10) {
        return (h) this.f8732K.get(i10);
    }

    public int F0() {
        return this.f8732K.size();
    }

    public List G0() {
        return this.f8732K;
    }

    public int H0() {
        return this.f8751u;
    }

    public int I0() {
        return this.f8752v;
    }

    public j J0(int i10) {
        return (j) this.f8729H.get(i10);
    }

    public int K0() {
        return this.f8729H.size();
    }

    public List L0() {
        return this.f8729H;
    }

    public int M0() {
        return this.f8735N;
    }

    public r N0() {
        return this.f8736O;
    }

    public int O0() {
        return this.f8737P;
    }

    public int P0() {
        return this.f8738Q.size();
    }

    public List Q0() {
        return this.f8738Q;
    }

    public r R0(int i10) {
        return (r) this.f8740S.get(i10);
    }

    public int S0() {
        return this.f8740S.size();
    }

    public int T0() {
        return this.f8741T.size();
    }

    public List U0() {
        return this.f8741T;
    }

    public List V0() {
        return this.f8740S;
    }

    public List W0() {
        return this.f8723B;
    }

    public o X0(int i10) {
        return (o) this.f8730I.get(i10);
    }

    public int Y0() {
        return this.f8730I.size();
    }

    public List Z0() {
        return this.f8730I;
    }

    public List a1() {
        return this.f8733L;
    }

    public r b1(int i10) {
        return (r) this.f8755y.get(i10);
    }

    public int c1() {
        return this.f8755y.size();
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f8747Z;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!q1()) {
            this.f8747Z = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < j1(); i10++) {
            if (!i1(i10).d()) {
                this.f8747Z = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < c1(); i11++) {
            if (!b1(i11).d()) {
                this.f8747Z = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < z0(); i12++) {
            if (!y0(i12).d()) {
                this.f8747Z = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < w0(); i13++) {
            if (!v0(i13).d()) {
                this.f8747Z = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < K0(); i14++) {
            if (!J0(i14).d()) {
                this.f8747Z = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < Y0(); i15++) {
            if (!X0(i15).d()) {
                this.f8747Z = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < g1(); i16++) {
            if (!f1(i16).d()) {
                this.f8747Z = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < F0(); i17++) {
            if (!E0(i17).d()) {
                this.f8747Z = (byte) 0;
                return false;
            }
        }
        if (s1() && !N0().d()) {
            this.f8747Z = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < S0(); i18++) {
            if (!R0(i18).d()) {
                this.f8747Z = (byte) 0;
                return false;
            }
        }
        if (u1() && !l1().d()) {
            this.f8747Z = (byte) 0;
            return false;
        }
        for (int i19 = 0; i19 < u0(); i19++) {
            if (!t0(i19).d()) {
                this.f8747Z = (byte) 0;
                return false;
            }
        }
        if (r()) {
            this.f8747Z = (byte) 1;
            return true;
        }
        this.f8747Z = (byte) 0;
        return false;
    }

    public List d1() {
        return this.f8756z;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        if ((this.f8750t & 1) == 1) {
            fVar.Z(1, this.f8751u);
        }
        if (d1().size() > 0) {
            fVar.n0(18);
            fVar.n0(this.f8722A);
        }
        for (int i10 = 0; i10 < this.f8756z.size(); i10++) {
            fVar.a0(((Integer) this.f8756z.get(i10)).intValue());
        }
        if ((this.f8750t & 2) == 2) {
            fVar.Z(3, this.f8752v);
        }
        if ((this.f8750t & 4) == 4) {
            fVar.Z(4, this.f8753w);
        }
        for (int i11 = 0; i11 < this.f8754x.size(); i11++) {
            fVar.c0(5, (Sb.p) this.f8754x.get(i11));
        }
        for (int i12 = 0; i12 < this.f8755y.size(); i12++) {
            fVar.c0(6, (Sb.p) this.f8755y.get(i12));
        }
        if (W0().size() > 0) {
            fVar.n0(58);
            fVar.n0(this.f8724C);
        }
        for (int i13 = 0; i13 < this.f8723B.size(); i13++) {
            fVar.a0(((Integer) this.f8723B.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.f8728G.size(); i14++) {
            fVar.c0(8, (Sb.p) this.f8728G.get(i14));
        }
        for (int i15 = 0; i15 < this.f8729H.size(); i15++) {
            fVar.c0(9, (Sb.p) this.f8729H.get(i15));
        }
        for (int i16 = 0; i16 < this.f8730I.size(); i16++) {
            fVar.c0(10, (Sb.p) this.f8730I.get(i16));
        }
        for (int i17 = 0; i17 < this.f8731J.size(); i17++) {
            fVar.c0(11, (Sb.p) this.f8731J.get(i17));
        }
        for (int i18 = 0; i18 < this.f8732K.size(); i18++) {
            fVar.c0(13, (Sb.p) this.f8732K.get(i18));
        }
        if (a1().size() > 0) {
            fVar.n0(130);
            fVar.n0(this.f8734M);
        }
        for (int i19 = 0; i19 < this.f8733L.size(); i19++) {
            fVar.a0(((Integer) this.f8733L.get(i19)).intValue());
        }
        if ((this.f8750t & 8) == 8) {
            fVar.Z(17, this.f8735N);
        }
        if ((this.f8750t & 16) == 16) {
            fVar.c0(18, this.f8736O);
        }
        if ((this.f8750t & 32) == 32) {
            fVar.Z(19, this.f8737P);
        }
        for (int i20 = 0; i20 < this.f8725D.size(); i20++) {
            fVar.c0(20, (Sb.p) this.f8725D.get(i20));
        }
        if (A0().size() > 0) {
            fVar.n0(170);
            fVar.n0(this.f8727F);
        }
        for (int i21 = 0; i21 < this.f8726E.size(); i21++) {
            fVar.a0(((Integer) this.f8726E.get(i21)).intValue());
        }
        if (Q0().size() > 0) {
            fVar.n0(178);
            fVar.n0(this.f8739R);
        }
        for (int i22 = 0; i22 < this.f8738Q.size(); i22++) {
            fVar.a0(((Integer) this.f8738Q.get(i22)).intValue());
        }
        for (int i23 = 0; i23 < this.f8740S.size(); i23++) {
            fVar.c0(23, (Sb.p) this.f8740S.get(i23));
        }
        if (U0().size() > 0) {
            fVar.n0(194);
            fVar.n0(this.f8742U);
        }
        for (int i24 = 0; i24 < this.f8741T.size(); i24++) {
            fVar.a0(((Integer) this.f8741T.get(i24)).intValue());
        }
        if ((this.f8750t & 64) == 64) {
            fVar.c0(30, this.f8743V);
        }
        for (int i25 = 0; i25 < this.f8744W.size(); i25++) {
            fVar.Z(31, ((Integer) this.f8744W.get(i25)).intValue());
        }
        if ((this.f8750t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            fVar.c0(32, this.f8745X);
        }
        for (int i26 = 0; i26 < this.f8746Y.size(); i26++) {
            fVar.c0(33, (Sb.p) this.f8746Y.get(i26));
        }
        aVarY.a(19000, fVar);
        fVar.h0(this.f8749s);
    }

    public List e1() {
        return this.f8755y;
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8748a0;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f8750t & 1) == 1 ? Sb.f.o(1, this.f8751u) : 0;
        int iP = 0;
        for (int i11 = 0; i11 < this.f8756z.size(); i11++) {
            iP += Sb.f.p(((Integer) this.f8756z.get(i11)).intValue());
        }
        int iR = iO + iP;
        if (!d1().isEmpty()) {
            iR = iR + 1 + Sb.f.p(iP);
        }
        this.f8722A = iP;
        if ((this.f8750t & 2) == 2) {
            iR += Sb.f.o(3, this.f8752v);
        }
        if ((this.f8750t & 4) == 4) {
            iR += Sb.f.o(4, this.f8753w);
        }
        for (int i12 = 0; i12 < this.f8754x.size(); i12++) {
            iR += Sb.f.r(5, (Sb.p) this.f8754x.get(i12));
        }
        for (int i13 = 0; i13 < this.f8755y.size(); i13++) {
            iR += Sb.f.r(6, (Sb.p) this.f8755y.get(i13));
        }
        int iP2 = 0;
        for (int i14 = 0; i14 < this.f8723B.size(); i14++) {
            iP2 += Sb.f.p(((Integer) this.f8723B.get(i14)).intValue());
        }
        int iR2 = iR + iP2;
        if (!W0().isEmpty()) {
            iR2 = iR2 + 1 + Sb.f.p(iP2);
        }
        this.f8724C = iP2;
        for (int i15 = 0; i15 < this.f8728G.size(); i15++) {
            iR2 += Sb.f.r(8, (Sb.p) this.f8728G.get(i15));
        }
        for (int i16 = 0; i16 < this.f8729H.size(); i16++) {
            iR2 += Sb.f.r(9, (Sb.p) this.f8729H.get(i16));
        }
        for (int i17 = 0; i17 < this.f8730I.size(); i17++) {
            iR2 += Sb.f.r(10, (Sb.p) this.f8730I.get(i17));
        }
        for (int i18 = 0; i18 < this.f8731J.size(); i18++) {
            iR2 += Sb.f.r(11, (Sb.p) this.f8731J.get(i18));
        }
        for (int i19 = 0; i19 < this.f8732K.size(); i19++) {
            iR2 += Sb.f.r(13, (Sb.p) this.f8732K.get(i19));
        }
        int iP3 = 0;
        for (int i20 = 0; i20 < this.f8733L.size(); i20++) {
            iP3 += Sb.f.p(((Integer) this.f8733L.get(i20)).intValue());
        }
        int iR3 = iR2 + iP3;
        if (!a1().isEmpty()) {
            iR3 = iR3 + 2 + Sb.f.p(iP3);
        }
        this.f8734M = iP3;
        if ((this.f8750t & 8) == 8) {
            iR3 += Sb.f.o(17, this.f8735N);
        }
        if ((this.f8750t & 16) == 16) {
            iR3 += Sb.f.r(18, this.f8736O);
        }
        if ((this.f8750t & 32) == 32) {
            iR3 += Sb.f.o(19, this.f8737P);
        }
        for (int i21 = 0; i21 < this.f8725D.size(); i21++) {
            iR3 += Sb.f.r(20, (Sb.p) this.f8725D.get(i21));
        }
        int iP4 = 0;
        for (int i22 = 0; i22 < this.f8726E.size(); i22++) {
            iP4 += Sb.f.p(((Integer) this.f8726E.get(i22)).intValue());
        }
        int iP5 = iR3 + iP4;
        if (!A0().isEmpty()) {
            iP5 = iP5 + 2 + Sb.f.p(iP4);
        }
        this.f8727F = iP4;
        int iP6 = 0;
        for (int i23 = 0; i23 < this.f8738Q.size(); i23++) {
            iP6 += Sb.f.p(((Integer) this.f8738Q.get(i23)).intValue());
        }
        int iR4 = iP5 + iP6;
        if (!Q0().isEmpty()) {
            iR4 = iR4 + 2 + Sb.f.p(iP6);
        }
        this.f8739R = iP6;
        for (int i24 = 0; i24 < this.f8740S.size(); i24++) {
            iR4 += Sb.f.r(23, (Sb.p) this.f8740S.get(i24));
        }
        int iP7 = 0;
        for (int i25 = 0; i25 < this.f8741T.size(); i25++) {
            iP7 += Sb.f.p(((Integer) this.f8741T.get(i25)).intValue());
        }
        int iR5 = iR4 + iP7;
        if (!U0().isEmpty()) {
            iR5 = iR5 + 2 + Sb.f.p(iP7);
        }
        this.f8742U = iP7;
        if ((this.f8750t & 64) == 64) {
            iR5 += Sb.f.r(30, this.f8743V);
        }
        int iP8 = 0;
        for (int i26 = 0; i26 < this.f8744W.size(); i26++) {
            iP8 += Sb.f.p(((Integer) this.f8744W.get(i26)).intValue());
        }
        int size = iR5 + iP8 + (m1().size() * 2);
        if ((this.f8750t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            size += Sb.f.r(32, this.f8745X);
        }
        for (int i27 = 0; i27 < this.f8746Y.size(); i27++) {
            size += Sb.f.r(33, (Sb.p) this.f8746Y.get(i27));
        }
        int iT = size + t() + this.f8749s.size();
        this.f8748a0 = iT;
        return iT;
    }

    public s f1(int i10) {
        return (s) this.f8731J.get(i10);
    }

    public int g1() {
        return this.f8731J.size();
    }

    public List h1() {
        return this.f8731J;
    }

    public t i1(int i10) {
        return (t) this.f8754x.get(i10);
    }

    public int j1() {
        return this.f8754x.size();
    }

    public List k1() {
        return this.f8754x;
    }

    public u l1() {
        return this.f8743V;
    }

    public List m1() {
        return this.f8744W;
    }

    public x n1() {
        return this.f8745X;
    }

    public boolean o1() {
        return (this.f8750t & 4) == 4;
    }

    public boolean p1() {
        return (this.f8750t & 1) == 1;
    }

    public boolean q1() {
        return (this.f8750t & 2) == 2;
    }

    public boolean r1() {
        return (this.f8750t & 8) == 8;
    }

    public int s0() {
        return this.f8753w;
    }

    public boolean s1() {
        return (this.f8750t & 16) == 16;
    }

    public d t0(int i10) {
        return (d) this.f8746Y.get(i10);
    }

    public boolean t1() {
        return (this.f8750t & 32) == 32;
    }

    public int u0() {
        return this.f8746Y.size();
    }

    public boolean u1() {
        return (this.f8750t & 64) == 64;
    }

    public e v0(int i10) {
        return (e) this.f8728G.get(i10);
    }

    public boolean v1() {
        return (this.f8750t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128;
    }

    public int w0() {
        return this.f8728G.size();
    }

    public List x0() {
        return this.f8728G;
    }

    public r y0(int i10) {
        return (r) this.f8725D.get(i10);
    }

    public int z0() {
        return this.f8725D.size();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: z1, reason: merged with bridge method [inline-methods] */
    public b g() {
        return x1();
    }

    private c(Sb.i.c cVar) {
        super(cVar);
        this.f8722A = -1;
        this.f8724C = -1;
        this.f8727F = -1;
        this.f8734M = -1;
        this.f8739R = -1;
        this.f8742U = -1;
        this.f8747Z = (byte) -1;
        this.f8748a0 = -1;
        this.f8749s = cVar.j();
    }

    private c(boolean z10) {
        this.f8722A = -1;
        this.f8724C = -1;
        this.f8727F = -1;
        this.f8734M = -1;
        this.f8739R = -1;
        this.f8742U = -1;
        this.f8747Z = (byte) -1;
        this.f8748a0 = -1;
        this.f8749s = Sb.d.f16273q;
    }

    public static final class b extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private List f8757A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private List f8758B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private List f8759C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private List f8760D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private List f8761E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private List f8762F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private List f8763G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private List f8764H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private List f8765I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private int f8766J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private r f8767K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private int f8768L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        private List f8769M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        private List f8770N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        private List f8771O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        private u f8772P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        private List f8773Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        private x f8774R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        private List f8775S;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f8776t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f8777u = 6;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f8778v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f8779w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List f8780x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List f8781y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private List f8782z;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f8780x = list;
            this.f8781y = list;
            this.f8782z = list;
            this.f8757A = list;
            this.f8758B = list;
            this.f8759C = list;
            this.f8760D = list;
            this.f8761E = list;
            this.f8762F = list;
            this.f8763G = list;
            this.f8764H = list;
            this.f8765I = list;
            this.f8767K = r.X();
            this.f8769M = list;
            this.f8770N = list;
            this.f8771O = list;
            this.f8772P = u.w();
            this.f8773Q = list;
            this.f8774R = x.u();
            this.f8775S = list;
            Q();
        }

        private void A() {
            if ((this.f8776t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 128) {
                this.f8758B = new ArrayList(this.f8758B);
                this.f8776t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            }
        }

        private void B() {
            if ((this.f8776t & 8192) != 8192) {
                this.f8764H = new ArrayList(this.f8764H);
                this.f8776t |= 8192;
            }
        }

        private void C() {
            if ((this.f8776t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 1024) {
                this.f8761E = new ArrayList(this.f8761E);
                this.f8776t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            }
        }

        private void D() {
            if ((this.f8776t & 262144) != 262144) {
                this.f8769M = new ArrayList(this.f8769M);
                this.f8776t |= 262144;
            }
        }

        private void E() {
            if ((this.f8776t & 1048576) != 1048576) {
                this.f8771O = new ArrayList(this.f8771O);
                this.f8776t |= 1048576;
            }
        }

        private void F() {
            if ((this.f8776t & 524288) != 524288) {
                this.f8770N = new ArrayList(this.f8770N);
                this.f8776t |= 524288;
            }
        }

        private void G() {
            if ((this.f8776t & 64) != 64) {
                this.f8757A = new ArrayList(this.f8757A);
                this.f8776t |= 64;
            }
        }

        private void H() {
            if ((this.f8776t & 2048) != 2048) {
                this.f8762F = new ArrayList(this.f8762F);
                this.f8776t |= 2048;
            }
        }

        private void I() {
            if ((this.f8776t & 16384) != 16384) {
                this.f8765I = new ArrayList(this.f8765I);
                this.f8776t |= 16384;
            }
        }

        private void K() {
            if ((this.f8776t & 32) != 32) {
                this.f8782z = new ArrayList(this.f8782z);
                this.f8776t |= 32;
            }
        }

        private void L() {
            if ((this.f8776t & 16) != 16) {
                this.f8781y = new ArrayList(this.f8781y);
                this.f8776t |= 16;
            }
        }

        private void M() {
            if ((this.f8776t & 4096) != 4096) {
                this.f8763G = new ArrayList(this.f8763G);
                this.f8776t |= 4096;
            }
        }

        private void N() {
            if ((this.f8776t & 8) != 8) {
                this.f8780x = new ArrayList(this.f8780x);
                this.f8776t |= 8;
            }
        }

        private void O() {
            if ((this.f8776t & 4194304) != 4194304) {
                this.f8773Q = new ArrayList(this.f8773Q);
                this.f8776t |= 4194304;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f8776t & 16777216) != 16777216) {
                this.f8775S = new ArrayList(this.f8775S);
                this.f8776t |= 16777216;
            }
        }

        private void x() {
            if ((this.f8776t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 512) {
                this.f8760D = new ArrayList(this.f8760D);
                this.f8776t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            }
        }

        private void y() {
            if ((this.f8776t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 256) {
                this.f8759C = new ArrayList(this.f8759C);
                this.f8776t |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            }
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public b k(c cVar) {
            if (cVar == c.C0()) {
                return this;
            }
            if (cVar.p1()) {
                X(cVar.H0());
            }
            if (cVar.q1()) {
                Y(cVar.I0());
            }
            if (cVar.o1()) {
                W(cVar.s0());
            }
            if (!cVar.f8754x.isEmpty()) {
                if (this.f8780x.isEmpty()) {
                    this.f8780x = cVar.f8754x;
                    this.f8776t &= -9;
                } else {
                    N();
                    this.f8780x.addAll(cVar.f8754x);
                }
            }
            if (!cVar.f8755y.isEmpty()) {
                if (this.f8781y.isEmpty()) {
                    this.f8781y = cVar.f8755y;
                    this.f8776t &= -17;
                } else {
                    L();
                    this.f8781y.addAll(cVar.f8755y);
                }
            }
            if (!cVar.f8756z.isEmpty()) {
                if (this.f8782z.isEmpty()) {
                    this.f8782z = cVar.f8756z;
                    this.f8776t &= -33;
                } else {
                    K();
                    this.f8782z.addAll(cVar.f8756z);
                }
            }
            if (!cVar.f8723B.isEmpty()) {
                if (this.f8757A.isEmpty()) {
                    this.f8757A = cVar.f8723B;
                    this.f8776t &= -65;
                } else {
                    G();
                    this.f8757A.addAll(cVar.f8723B);
                }
            }
            if (!cVar.f8725D.isEmpty()) {
                if (this.f8758B.isEmpty()) {
                    this.f8758B = cVar.f8725D;
                    this.f8776t &= -129;
                } else {
                    A();
                    this.f8758B.addAll(cVar.f8725D);
                }
            }
            if (!cVar.f8726E.isEmpty()) {
                if (this.f8759C.isEmpty()) {
                    this.f8759C = cVar.f8726E;
                    this.f8776t &= -257;
                } else {
                    y();
                    this.f8759C.addAll(cVar.f8726E);
                }
            }
            if (!cVar.f8728G.isEmpty()) {
                if (this.f8760D.isEmpty()) {
                    this.f8760D = cVar.f8728G;
                    this.f8776t &= -513;
                } else {
                    x();
                    this.f8760D.addAll(cVar.f8728G);
                }
            }
            if (!cVar.f8729H.isEmpty()) {
                if (this.f8761E.isEmpty()) {
                    this.f8761E = cVar.f8729H;
                    this.f8776t &= -1025;
                } else {
                    C();
                    this.f8761E.addAll(cVar.f8729H);
                }
            }
            if (!cVar.f8730I.isEmpty()) {
                if (this.f8762F.isEmpty()) {
                    this.f8762F = cVar.f8730I;
                    this.f8776t &= -2049;
                } else {
                    H();
                    this.f8762F.addAll(cVar.f8730I);
                }
            }
            if (!cVar.f8731J.isEmpty()) {
                if (this.f8763G.isEmpty()) {
                    this.f8763G = cVar.f8731J;
                    this.f8776t &= -4097;
                } else {
                    M();
                    this.f8763G.addAll(cVar.f8731J);
                }
            }
            if (!cVar.f8732K.isEmpty()) {
                if (this.f8764H.isEmpty()) {
                    this.f8764H = cVar.f8732K;
                    this.f8776t &= -8193;
                } else {
                    B();
                    this.f8764H.addAll(cVar.f8732K);
                }
            }
            if (!cVar.f8733L.isEmpty()) {
                if (this.f8765I.isEmpty()) {
                    this.f8765I = cVar.f8733L;
                    this.f8776t &= -16385;
                } else {
                    I();
                    this.f8765I.addAll(cVar.f8733L);
                }
            }
            if (cVar.r1()) {
                Z(cVar.M0());
            }
            if (cVar.s1()) {
                T(cVar.N0());
            }
            if (cVar.t1()) {
                a0(cVar.O0());
            }
            if (!cVar.f8738Q.isEmpty()) {
                if (this.f8769M.isEmpty()) {
                    this.f8769M = cVar.f8738Q;
                    this.f8776t &= -262145;
                } else {
                    D();
                    this.f8769M.addAll(cVar.f8738Q);
                }
            }
            if (!cVar.f8740S.isEmpty()) {
                if (this.f8770N.isEmpty()) {
                    this.f8770N = cVar.f8740S;
                    this.f8776t &= -524289;
                } else {
                    F();
                    this.f8770N.addAll(cVar.f8740S);
                }
            }
            if (!cVar.f8741T.isEmpty()) {
                if (this.f8771O.isEmpty()) {
                    this.f8771O = cVar.f8741T;
                    this.f8776t &= -1048577;
                } else {
                    E();
                    this.f8771O.addAll(cVar.f8741T);
                }
            }
            if (cVar.u1()) {
                U(cVar.l1());
            }
            if (!cVar.f8744W.isEmpty()) {
                if (this.f8773Q.isEmpty()) {
                    this.f8773Q = cVar.f8744W;
                    this.f8776t &= -4194305;
                } else {
                    O();
                    this.f8773Q.addAll(cVar.f8744W);
                }
            }
            if (cVar.v1()) {
                V(cVar.n1());
            }
            if (!cVar.f8746Y.isEmpty()) {
                if (this.f8775S.isEmpty()) {
                    this.f8775S = cVar.f8746Y;
                    this.f8776t &= -16777217;
                } else {
                    w();
                    this.f8775S.addAll(cVar.f8746Y);
                }
            }
            p(cVar);
            l(j().b(cVar.f8749s));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            c cVar = null;
            try {
                try {
                    c cVar2 = (c) c.f8721c0.c(eVar, gVar);
                    if (cVar2 != null) {
                        k(cVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    c cVar3 = (c) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        cVar = cVar3;
                        if (cVar != null) {
                            k(cVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (cVar != null) {
                    k(cVar);
                }
                throw th;
            }
        }

        public b T(r rVar) {
            if ((this.f8776t & 65536) != 65536 || this.f8767K == r.X()) {
                this.f8767K = rVar;
            } else {
                this.f8767K = r.y0(this.f8767K).k(rVar).t();
            }
            this.f8776t |= 65536;
            return this;
        }

        public b U(u uVar) {
            if ((this.f8776t & 2097152) != 2097152 || this.f8772P == u.w()) {
                this.f8772P = uVar;
            } else {
                this.f8772P = u.E(this.f8772P).k(uVar).o();
            }
            this.f8776t |= 2097152;
            return this;
        }

        public b V(x xVar) {
            if ((this.f8776t & 8388608) != 8388608 || this.f8774R == x.u()) {
                this.f8774R = xVar;
            } else {
                this.f8774R = x.z(this.f8774R).k(xVar).o();
            }
            this.f8776t |= 8388608;
            return this;
        }

        public b W(int i10) {
            this.f8776t |= 4;
            this.f8779w = i10;
            return this;
        }

        public b X(int i10) {
            this.f8776t |= 1;
            this.f8777u = i10;
            return this;
        }

        public b Y(int i10) {
            this.f8776t |= 2;
            this.f8778v = i10;
            return this;
        }

        public b Z(int i10) {
            this.f8776t |= 32768;
            this.f8766J = i10;
            return this;
        }

        public b a0(int i10) {
            this.f8776t |= 131072;
            this.f8768L = i10;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public c build() {
            c cVarT = t();
            if (cVarT.d()) {
                return cVarT;
            }
            throw Sb.a.AbstractC0236a.i(cVarT);
        }

        public c t() {
            c cVar = new c(this);
            int i10 = this.f8776t;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            cVar.f8751u = this.f8777u;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            cVar.f8752v = this.f8778v;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            cVar.f8753w = this.f8779w;
            if ((this.f8776t & 8) == 8) {
                this.f8780x = Collections.unmodifiableList(this.f8780x);
                this.f8776t &= -9;
            }
            cVar.f8754x = this.f8780x;
            if ((this.f8776t & 16) == 16) {
                this.f8781y = Collections.unmodifiableList(this.f8781y);
                this.f8776t &= -17;
            }
            cVar.f8755y = this.f8781y;
            if ((this.f8776t & 32) == 32) {
                this.f8782z = Collections.unmodifiableList(this.f8782z);
                this.f8776t &= -33;
            }
            cVar.f8756z = this.f8782z;
            if ((this.f8776t & 64) == 64) {
                this.f8757A = Collections.unmodifiableList(this.f8757A);
                this.f8776t &= -65;
            }
            cVar.f8723B = this.f8757A;
            if ((this.f8776t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                this.f8758B = Collections.unmodifiableList(this.f8758B);
                this.f8776t &= -129;
            }
            cVar.f8725D = this.f8758B;
            if ((this.f8776t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                this.f8759C = Collections.unmodifiableList(this.f8759C);
                this.f8776t &= -257;
            }
            cVar.f8726E = this.f8759C;
            if ((this.f8776t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                this.f8760D = Collections.unmodifiableList(this.f8760D);
                this.f8776t &= -513;
            }
            cVar.f8728G = this.f8760D;
            if ((this.f8776t & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
                this.f8761E = Collections.unmodifiableList(this.f8761E);
                this.f8776t &= -1025;
            }
            cVar.f8729H = this.f8761E;
            if ((this.f8776t & 2048) == 2048) {
                this.f8762F = Collections.unmodifiableList(this.f8762F);
                this.f8776t &= -2049;
            }
            cVar.f8730I = this.f8762F;
            if ((this.f8776t & 4096) == 4096) {
                this.f8763G = Collections.unmodifiableList(this.f8763G);
                this.f8776t &= -4097;
            }
            cVar.f8731J = this.f8763G;
            if ((this.f8776t & 8192) == 8192) {
                this.f8764H = Collections.unmodifiableList(this.f8764H);
                this.f8776t &= -8193;
            }
            cVar.f8732K = this.f8764H;
            if ((this.f8776t & 16384) == 16384) {
                this.f8765I = Collections.unmodifiableList(this.f8765I);
                this.f8776t &= -16385;
            }
            cVar.f8733L = this.f8765I;
            if ((i10 & 32768) == 32768) {
                i11 |= 8;
            }
            cVar.f8735N = this.f8766J;
            if ((i10 & 65536) == 65536) {
                i11 |= 16;
            }
            cVar.f8736O = this.f8767K;
            if ((i10 & 131072) == 131072) {
                i11 |= 32;
            }
            cVar.f8737P = this.f8768L;
            if ((this.f8776t & 262144) == 262144) {
                this.f8769M = Collections.unmodifiableList(this.f8769M);
                this.f8776t &= -262145;
            }
            cVar.f8738Q = this.f8769M;
            if ((this.f8776t & 524288) == 524288) {
                this.f8770N = Collections.unmodifiableList(this.f8770N);
                this.f8776t &= -524289;
            }
            cVar.f8740S = this.f8770N;
            if ((this.f8776t & 1048576) == 1048576) {
                this.f8771O = Collections.unmodifiableList(this.f8771O);
                this.f8776t &= -1048577;
            }
            cVar.f8741T = this.f8771O;
            if ((i10 & 2097152) == 2097152) {
                i11 |= 64;
            }
            cVar.f8743V = this.f8772P;
            if ((this.f8776t & 4194304) == 4194304) {
                this.f8773Q = Collections.unmodifiableList(this.f8773Q);
                this.f8776t &= -4194305;
            }
            cVar.f8744W = this.f8773Q;
            if ((i10 & 8388608) == 8388608) {
                i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            }
            cVar.f8745X = this.f8774R;
            if ((this.f8776t & 16777216) == 16777216) {
                this.f8775S = Collections.unmodifiableList(this.f8775S);
                this.f8776t &= -16777217;
            }
            cVar.f8746Y = this.f8775S;
            cVar.f8750t = i11;
            return cVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return v().k(t());
        }

        private void Q() {
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    private c(Sb.e r23, Sb.g r24) {
        /*
            Method dump skipped, instruction units count: 1858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Lb.c.<init>(Sb.e, Sb.g):void");
    }
}
