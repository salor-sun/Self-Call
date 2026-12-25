package Lb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Sb.i implements Sb.q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final b f8653x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Sb.r f8654y = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Sb.d f8655r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f8656s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8657t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f8658u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f8659v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8660w;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b c(Sb.e eVar, Sb.g gVar) {
            return new b(eVar, gVar);
        }
    }

    /* JADX INFO: renamed from: Lb.b$b, reason: collision with other inner class name */
    public static final class C0139b extends Sb.i implements Sb.q {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final C0139b f8661x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static Sb.r f8662y = new a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Sb.d f8663r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f8664s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f8665t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private c f8666u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private byte f8667v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f8668w;

        /* JADX INFO: renamed from: Lb.b$b$a */
        static class a extends Sb.b {
            a() {
            }

            @Override // Sb.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public C0139b c(Sb.e eVar, Sb.g gVar) {
                return new C0139b(eVar, gVar);
            }
        }

        static {
            C0139b c0139b = new C0139b(true);
            f8661x = c0139b;
            c0139b.A();
        }

        private void A() {
            this.f8665t = 0;
            this.f8666u = c.L();
        }

        public static C0140b B() {
            return C0140b.q();
        }

        public static C0140b C(C0139b c0139b) {
            return B().k(c0139b);
        }

        public static C0139b v() {
            return f8661x;
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public C0140b g() {
            return B();
        }

        @Override // Sb.p
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public C0140b c() {
            return C(this);
        }

        @Override // Sb.q
        public final boolean d() {
            byte b10 = this.f8667v;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!y()) {
                this.f8667v = (byte) 0;
                return false;
            }
            if (!z()) {
                this.f8667v = (byte) 0;
                return false;
            }
            if (x().d()) {
                this.f8667v = (byte) 1;
                return true;
            }
            this.f8667v = (byte) 0;
            return false;
        }

        @Override // Sb.p
        public void e(Sb.f fVar) throws IOException {
            f();
            if ((this.f8664s & 1) == 1) {
                fVar.Z(1, this.f8665t);
            }
            if ((this.f8664s & 2) == 2) {
                fVar.c0(2, this.f8666u);
            }
            fVar.h0(this.f8663r);
        }

        @Override // Sb.p
        public int f() {
            int i10 = this.f8668w;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f8664s & 1) == 1 ? Sb.f.o(1, this.f8665t) : 0;
            if ((this.f8664s & 2) == 2) {
                iO += Sb.f.r(2, this.f8666u);
            }
            int size = iO + this.f8663r.size();
            this.f8668w = size;
            return size;
        }

        public int w() {
            return this.f8665t;
        }

        public c x() {
            return this.f8666u;
        }

        public boolean y() {
            return (this.f8664s & 1) == 1;
        }

        public boolean z() {
            return (this.f8664s & 2) == 2;
        }

        /* JADX INFO: renamed from: Lb.b$b$c */
        public static final class c extends Sb.i implements Sb.q {

            /* JADX INFO: renamed from: G, reason: collision with root package name */
            private static final c f8672G;

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            public static Sb.r f8673H = new a();

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            private b f8674A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            private List f8675B;

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            private int f8676C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            private int f8677D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            private byte f8678E;

            /* JADX INFO: renamed from: F, reason: collision with root package name */
            private int f8679F;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private final Sb.d f8680r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f8681s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private EnumC0142c f8682t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private long f8683u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private float f8684v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private double f8685w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private int f8686x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private int f8687y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private int f8688z;

            /* JADX INFO: renamed from: Lb.b$b$c$a */
            static class a extends Sb.b {
                a() {
                }

                @Override // Sb.r
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public c c(Sb.e eVar, Sb.g gVar) {
                    return new c(eVar, gVar);
                }
            }

            /* JADX INFO: renamed from: Lb.b$b$c$c, reason: collision with other inner class name */
            public enum EnumC0142c implements Sb.j.a {
                BYTE(0, 0),
                CHAR(1, 1),
                SHORT(2, 2),
                INT(3, 3),
                LONG(4, 4),
                FLOAT(5, 5),
                DOUBLE(6, 6),
                BOOLEAN(7, 7),
                STRING(8, 8),
                CLASS(9, 9),
                ENUM(10, 10),
                ANNOTATION(11, 11),
                ARRAY(12, 12);


                /* JADX INFO: renamed from: E, reason: collision with root package name */
                private static Sb.j.b f8705E = new a();

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                private final int f8716q;

                /* JADX INFO: renamed from: Lb.b$b$c$c$a */
                static class a implements Sb.j.b {
                    a() {
                    }

                    @Override // Sb.j.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC0142c a(int i10) {
                        return EnumC0142c.a(i10);
                    }
                }

                EnumC0142c(int i10, int i11) {
                    this.f8716q = i11;
                }

                public static EnumC0142c a(int i10) {
                    switch (i10) {
                        case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                            return LONG;
                        case 5:
                            return FLOAT;
                        case 6:
                            return DOUBLE;
                        case 7:
                            return BOOLEAN;
                        case 8:
                            return STRING;
                        case 9:
                            return CLASS;
                        case 10:
                            return ENUM;
                        case 11:
                            return ANNOTATION;
                        case 12:
                            return ARRAY;
                        default:
                            return null;
                    }
                }

                @Override // Sb.j.a
                public final int b() {
                    return this.f8716q;
                }
            }

            static {
                c cVar = new c(true);
                f8672G = cVar;
                cVar.d0();
            }

            public static c L() {
                return f8672G;
            }

            private void d0() {
                this.f8682t = EnumC0142c.BYTE;
                this.f8683u = 0L;
                this.f8684v = 0.0f;
                this.f8685w = 0.0d;
                this.f8686x = 0;
                this.f8687y = 0;
                this.f8688z = 0;
                this.f8674A = b.z();
                this.f8675B = Collections.EMPTY_LIST;
                this.f8676C = 0;
                this.f8677D = 0;
            }

            public static C0141b e0() {
                return C0141b.q();
            }

            public static C0141b f0(c cVar) {
                return e0().k(cVar);
            }

            public b F() {
                return this.f8674A;
            }

            public int G() {
                return this.f8676C;
            }

            public c H(int i10) {
                return (c) this.f8675B.get(i10);
            }

            public int I() {
                return this.f8675B.size();
            }

            public List J() {
                return this.f8675B;
            }

            public int K() {
                return this.f8687y;
            }

            public double M() {
                return this.f8685w;
            }

            public int N() {
                return this.f8688z;
            }

            public int O() {
                return this.f8677D;
            }

            public float P() {
                return this.f8684v;
            }

            public long Q() {
                return this.f8683u;
            }

            public int R() {
                return this.f8686x;
            }

            public EnumC0142c S() {
                return this.f8682t;
            }

            public boolean T() {
                return (this.f8681s & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128;
            }

            public boolean U() {
                return (this.f8681s & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256;
            }

            public boolean V() {
                return (this.f8681s & 32) == 32;
            }

            public boolean W() {
                return (this.f8681s & 8) == 8;
            }

            public boolean X() {
                return (this.f8681s & 64) == 64;
            }

            public boolean Y() {
                return (this.f8681s & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512;
            }

            public boolean Z() {
                return (this.f8681s & 4) == 4;
            }

            public boolean a0() {
                return (this.f8681s & 2) == 2;
            }

            public boolean b0() {
                return (this.f8681s & 16) == 16;
            }

            public boolean c0() {
                return (this.f8681s & 1) == 1;
            }

            @Override // Sb.q
            public final boolean d() {
                byte b10 = this.f8678E;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if (T() && !F().d()) {
                    this.f8678E = (byte) 0;
                    return false;
                }
                for (int i10 = 0; i10 < I(); i10++) {
                    if (!H(i10).d()) {
                        this.f8678E = (byte) 0;
                        return false;
                    }
                }
                this.f8678E = (byte) 1;
                return true;
            }

            @Override // Sb.p
            public void e(Sb.f fVar) throws IOException {
                f();
                if ((this.f8681s & 1) == 1) {
                    fVar.R(1, this.f8682t.b());
                }
                if ((this.f8681s & 2) == 2) {
                    fVar.s0(2, this.f8683u);
                }
                if ((this.f8681s & 4) == 4) {
                    fVar.V(3, this.f8684v);
                }
                if ((this.f8681s & 8) == 8) {
                    fVar.P(4, this.f8685w);
                }
                if ((this.f8681s & 16) == 16) {
                    fVar.Z(5, this.f8686x);
                }
                if ((this.f8681s & 32) == 32) {
                    fVar.Z(6, this.f8687y);
                }
                if ((this.f8681s & 64) == 64) {
                    fVar.Z(7, this.f8688z);
                }
                if ((this.f8681s & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                    fVar.c0(8, this.f8674A);
                }
                for (int i10 = 0; i10 < this.f8675B.size(); i10++) {
                    fVar.c0(9, (Sb.p) this.f8675B.get(i10));
                }
                if ((this.f8681s & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                    fVar.Z(10, this.f8677D);
                }
                if ((this.f8681s & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                    fVar.Z(11, this.f8676C);
                }
                fVar.h0(this.f8680r);
            }

            @Override // Sb.p
            public int f() {
                int i10 = this.f8679F;
                if (i10 != -1) {
                    return i10;
                }
                int iH = (this.f8681s & 1) == 1 ? Sb.f.h(1, this.f8682t.b()) : 0;
                if ((this.f8681s & 2) == 2) {
                    iH += Sb.f.z(2, this.f8683u);
                }
                if ((this.f8681s & 4) == 4) {
                    iH += Sb.f.l(3, this.f8684v);
                }
                if ((this.f8681s & 8) == 8) {
                    iH += Sb.f.f(4, this.f8685w);
                }
                if ((this.f8681s & 16) == 16) {
                    iH += Sb.f.o(5, this.f8686x);
                }
                if ((this.f8681s & 32) == 32) {
                    iH += Sb.f.o(6, this.f8687y);
                }
                if ((this.f8681s & 64) == 64) {
                    iH += Sb.f.o(7, this.f8688z);
                }
                if ((this.f8681s & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                    iH += Sb.f.r(8, this.f8674A);
                }
                for (int i11 = 0; i11 < this.f8675B.size(); i11++) {
                    iH += Sb.f.r(9, (Sb.p) this.f8675B.get(i11));
                }
                if ((this.f8681s & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                    iH += Sb.f.o(10, this.f8677D);
                }
                if ((this.f8681s & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                    iH += Sb.f.o(11, this.f8676C);
                }
                int size = iH + this.f8680r.size();
                this.f8679F = size;
                return size;
            }

            @Override // Sb.p
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public C0141b g() {
                return e0();
            }

            @Override // Sb.p
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public C0141b c() {
                return f0(this);
            }

            private c(Sb.i.b bVar) {
                super(bVar);
                this.f8678E = (byte) -1;
                this.f8679F = -1;
                this.f8680r = bVar.j();
            }

            private c(boolean z10) {
                this.f8678E = (byte) -1;
                this.f8679F = -1;
                this.f8680r = Sb.d.f16273q;
            }

            private c(Sb.e eVar, Sb.g gVar) {
                this.f8678E = (byte) -1;
                this.f8679F = -1;
                d0();
                Sb.d.b bVarY = Sb.d.y();
                Sb.f fVarI = Sb.f.I(bVarY, 1);
                boolean z10 = false;
                char c10 = 0;
                while (!z10) {
                    try {
                        try {
                            try {
                                int iJ = eVar.J();
                                switch (iJ) {
                                    case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                                        break;
                                    case 8:
                                        int iM = eVar.m();
                                        EnumC0142c enumC0142cA = EnumC0142c.a(iM);
                                        if (enumC0142cA == null) {
                                            fVarI.n0(iJ);
                                            fVarI.n0(iM);
                                        } else {
                                            this.f8681s |= 1;
                                            this.f8682t = enumC0142cA;
                                            continue;
                                        }
                                        break;
                                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                                        this.f8681s |= 2;
                                        this.f8683u = eVar.G();
                                        continue;
                                    case 29:
                                        this.f8681s |= 4;
                                        this.f8684v = eVar.p();
                                        continue;
                                    case 33:
                                        this.f8681s |= 8;
                                        this.f8685w = eVar.l();
                                        continue;
                                    case 40:
                                        this.f8681s |= 16;
                                        this.f8686x = eVar.r();
                                        continue;
                                    case 48:
                                        this.f8681s |= 32;
                                        this.f8687y = eVar.r();
                                        continue;
                                    case 56:
                                        this.f8681s |= 64;
                                        this.f8688z = eVar.r();
                                        continue;
                                    case 66:
                                        c cVarC = (this.f8681s & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128 ? this.f8674A.c() : null;
                                        b bVar = (b) eVar.t(b.f8654y, gVar);
                                        this.f8674A = bVar;
                                        if (cVarC != null) {
                                            cVarC.k(bVar);
                                            this.f8674A = cVarC.o();
                                        }
                                        this.f8681s |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                                        continue;
                                    case 74:
                                        if ((c10 & 256) != 256) {
                                            this.f8675B = new ArrayList();
                                            c10 = 256;
                                        }
                                        this.f8675B.add(eVar.t(f8673H, gVar));
                                        continue;
                                    case 80:
                                        this.f8681s |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                                        this.f8677D = eVar.r();
                                        continue;
                                    case 88:
                                        this.f8681s |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                                        this.f8676C = eVar.r();
                                        continue;
                                    default:
                                        if (!o(eVar, fVarI, gVar, iJ)) {
                                            break;
                                        }
                                        break;
                                }
                                z10 = true;
                            } catch (Sb.k e10) {
                                throw e10.i(this);
                            }
                        } catch (IOException e11) {
                            throw new Sb.k(e11.getMessage()).i(this);
                        }
                    } catch (Throwable th) {
                        if ((c10 & 256) == 256) {
                            this.f8675B = Collections.unmodifiableList(this.f8675B);
                        }
                        try {
                            fVarI.H();
                        } catch (IOException unused) {
                        } finally {
                            this.f8680r = bVarY.j();
                        }
                        l();
                        throw th;
                    }
                }
                if ((c10 & 256) == 256) {
                    this.f8675B = Collections.unmodifiableList(this.f8675B);
                }
                try {
                    fVarI.H();
                } catch (IOException unused2) {
                } finally {
                    this.f8680r = bVarY.j();
                }
                l();
            }

            /* JADX INFO: renamed from: Lb.b$b$c$b, reason: collision with other inner class name */
            public static final class C0141b extends Sb.i.b implements Sb.q {

                /* JADX INFO: renamed from: B, reason: collision with root package name */
                private int f8690B;

                /* JADX INFO: renamed from: C, reason: collision with root package name */
                private int f8691C;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                private int f8692r;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                private long f8694t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                private float f8695u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                private double f8696v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                private int f8697w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                private int f8698x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                private int f8699y;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                private EnumC0142c f8693s = EnumC0142c.BYTE;

                /* JADX INFO: renamed from: z, reason: collision with root package name */
                private b f8700z = b.z();

                /* JADX INFO: renamed from: A, reason: collision with root package name */
                private List f8689A = Collections.EMPTY_LIST;

                private C0141b() {
                    t();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static C0141b q() {
                    return new C0141b();
                }

                private void r() {
                    if ((this.f8692r & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 256) {
                        this.f8689A = new ArrayList(this.f8689A);
                        this.f8692r |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                    }
                }

                public C0141b A(double d10) {
                    this.f8692r |= 8;
                    this.f8696v = d10;
                    return this;
                }

                public C0141b B(int i10) {
                    this.f8692r |= 64;
                    this.f8699y = i10;
                    return this;
                }

                public C0141b C(int i10) {
                    this.f8692r |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                    this.f8691C = i10;
                    return this;
                }

                public C0141b D(float f10) {
                    this.f8692r |= 4;
                    this.f8695u = f10;
                    return this;
                }

                public C0141b E(long j10) {
                    this.f8692r |= 2;
                    this.f8694t = j10;
                    return this;
                }

                public C0141b F(int i10) {
                    this.f8692r |= 16;
                    this.f8697w = i10;
                    return this;
                }

                public C0141b G(EnumC0142c enumC0142c) {
                    enumC0142c.getClass();
                    this.f8692r |= 1;
                    this.f8693s = enumC0142c;
                    return this;
                }

                @Override // Sb.p.a
                /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarO = o();
                    if (cVarO.d()) {
                        return cVarO;
                    }
                    throw Sb.a.AbstractC0236a.i(cVarO);
                }

                public c o() {
                    c cVar = new c(this);
                    int i10 = this.f8692r;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f8682t = this.f8693s;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f8683u = this.f8694t;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f8684v = this.f8695u;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f8685w = this.f8696v;
                    if ((i10 & 16) == 16) {
                        i11 |= 16;
                    }
                    cVar.f8686x = this.f8697w;
                    if ((i10 & 32) == 32) {
                        i11 |= 32;
                    }
                    cVar.f8687y = this.f8698x;
                    if ((i10 & 64) == 64) {
                        i11 |= 64;
                    }
                    cVar.f8688z = this.f8699y;
                    if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                        i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                    }
                    cVar.f8674A = this.f8700z;
                    if ((this.f8692r & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) == 256) {
                        this.f8689A = Collections.unmodifiableList(this.f8689A);
                        this.f8692r &= -257;
                    }
                    cVar.f8675B = this.f8689A;
                    if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 512) {
                        i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                    }
                    cVar.f8676C = this.f8690B;
                    if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
                        i11 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                    }
                    cVar.f8677D = this.f8691C;
                    cVar.f8681s = i11;
                    return cVar;
                }

                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public C0141b clone() {
                    return q().k(o());
                }

                public C0141b u(b bVar) {
                    if ((this.f8692r & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 128 || this.f8700z == b.z()) {
                        this.f8700z = bVar;
                    } else {
                        this.f8700z = b.E(this.f8700z).k(bVar).o();
                    }
                    this.f8692r |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                    return this;
                }

                @Override // Sb.i.b
                /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
                public C0141b k(c cVar) {
                    if (cVar == c.L()) {
                        return this;
                    }
                    if (cVar.c0()) {
                        G(cVar.S());
                    }
                    if (cVar.a0()) {
                        E(cVar.Q());
                    }
                    if (cVar.Z()) {
                        D(cVar.P());
                    }
                    if (cVar.W()) {
                        A(cVar.M());
                    }
                    if (cVar.b0()) {
                        F(cVar.R());
                    }
                    if (cVar.V()) {
                        y(cVar.K());
                    }
                    if (cVar.X()) {
                        B(cVar.N());
                    }
                    if (cVar.T()) {
                        u(cVar.F());
                    }
                    if (!cVar.f8675B.isEmpty()) {
                        if (this.f8689A.isEmpty()) {
                            this.f8689A = cVar.f8675B;
                            this.f8692r &= -257;
                        } else {
                            r();
                            this.f8689A.addAll(cVar.f8675B);
                        }
                    }
                    if (cVar.U()) {
                        x(cVar.G());
                    }
                    if (cVar.Y()) {
                        C(cVar.O());
                    }
                    l(j().b(cVar.f8680r));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // Sb.p.a
                /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
                public C0141b s(Sb.e eVar, Sb.g gVar) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVar2 = (c) c.f8673H.c(eVar, gVar);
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

                public C0141b x(int i10) {
                    this.f8692r |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                    this.f8690B = i10;
                    return this;
                }

                public C0141b y(int i10) {
                    this.f8692r |= 32;
                    this.f8698x = i10;
                    return this;
                }

                private void t() {
                }
            }
        }

        private C0139b(Sb.i.b bVar) {
            super(bVar);
            this.f8667v = (byte) -1;
            this.f8668w = -1;
            this.f8663r = bVar.j();
        }

        private C0139b(boolean z10) {
            this.f8667v = (byte) -1;
            this.f8668w = -1;
            this.f8663r = Sb.d.f16273q;
        }

        private C0139b(Sb.e eVar, Sb.g gVar) {
            this.f8667v = (byte) -1;
            this.f8668w = -1;
            A();
            Sb.d.b bVarY = Sb.d.y();
            Sb.f fVarI = Sb.f.I(bVarY, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ == 8) {
                                this.f8664s |= 1;
                                this.f8665t = eVar.r();
                            } else if (iJ != 18) {
                                if (!o(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                c.C0141b c0141bC = (this.f8664s & 2) == 2 ? this.f8666u.c() : null;
                                c cVar = (c) eVar.t(c.f8673H, gVar);
                                this.f8666u = cVar;
                                if (c0141bC != null) {
                                    c0141bC.k(cVar);
                                    this.f8666u = c0141bC.o();
                                }
                                this.f8664s |= 2;
                            }
                        }
                        z10 = true;
                    } catch (Throwable th) {
                        try {
                            fVarI.H();
                        } catch (IOException unused) {
                        } finally {
                            this.f8663r = bVarY.j();
                        }
                        l();
                        throw th;
                    }
                } catch (Sb.k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new Sb.k(e11.getMessage()).i(this);
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f8663r = bVarY.j();
            }
            l();
        }

        /* JADX INFO: renamed from: Lb.b$b$b, reason: collision with other inner class name */
        public static final class C0140b extends Sb.i.b implements Sb.q {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f8669r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f8670s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private c f8671t = c.L();

            private C0140b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C0140b q() {
                return new C0140b();
            }

            @Override // Sb.p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public C0139b build() {
                C0139b c0139bO = o();
                if (c0139bO.d()) {
                    return c0139bO;
                }
                throw Sb.a.AbstractC0236a.i(c0139bO);
            }

            public C0139b o() {
                C0139b c0139b = new C0139b(this);
                int i10 = this.f8669r;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                c0139b.f8665t = this.f8670s;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                c0139b.f8666u = this.f8671t;
                c0139b.f8664s = i11;
                return c0139b;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public C0140b clone() {
                return q().k(o());
            }

            @Override // Sb.i.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C0140b k(C0139b c0139b) {
                if (c0139b == C0139b.v()) {
                    return this;
                }
                if (c0139b.y()) {
                    w(c0139b.w());
                }
                if (c0139b.z()) {
                    v(c0139b.x());
                }
                l(j().b(c0139b.f8663r));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // Sb.p.a
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public C0140b s(Sb.e eVar, Sb.g gVar) throws Throwable {
                C0139b c0139b = null;
                try {
                    try {
                        C0139b c0139b2 = (C0139b) C0139b.f8662y.c(eVar, gVar);
                        if (c0139b2 != null) {
                            k(c0139b2);
                        }
                        return this;
                    } catch (Sb.k e10) {
                        C0139b c0139b3 = (C0139b) e10.a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            c0139b = c0139b3;
                            if (c0139b != null) {
                                k(c0139b);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (c0139b != null) {
                        k(c0139b);
                    }
                    throw th;
                }
            }

            public C0140b v(c cVar) {
                if ((this.f8669r & 2) != 2 || this.f8671t == c.L()) {
                    this.f8671t = cVar;
                } else {
                    this.f8671t = c.f0(this.f8671t).k(cVar).o();
                }
                this.f8669r |= 2;
                return this;
            }

            public C0140b w(int i10) {
                this.f8669r |= 1;
                this.f8670s = i10;
                return this;
            }

            private void r() {
            }
        }
    }

    static {
        b bVar = new b(true);
        f8653x = bVar;
        bVar.C();
    }

    private void C() {
        this.f8657t = 0;
        this.f8658u = Collections.EMPTY_LIST;
    }

    public static c D() {
        return c.q();
    }

    public static c E(b bVar) {
        return D().k(bVar);
    }

    public static b z() {
        return f8653x;
    }

    public int A() {
        return this.f8657t;
    }

    public boolean B() {
        return (this.f8656s & 1) == 1;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public c g() {
        return D();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public c c() {
        return E(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f8659v;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!B()) {
            this.f8659v = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < x(); i10++) {
            if (!w(i10).d()) {
                this.f8659v = (byte) 0;
                return false;
            }
        }
        this.f8659v = (byte) 1;
        return true;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        if ((this.f8656s & 1) == 1) {
            fVar.Z(1, this.f8657t);
        }
        for (int i10 = 0; i10 < this.f8658u.size(); i10++) {
            fVar.c0(2, (Sb.p) this.f8658u.get(i10));
        }
        fVar.h0(this.f8655r);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8660w;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f8656s & 1) == 1 ? Sb.f.o(1, this.f8657t) : 0;
        for (int i11 = 0; i11 < this.f8658u.size(); i11++) {
            iO += Sb.f.r(2, (Sb.p) this.f8658u.get(i11));
        }
        int size = iO + this.f8655r.size();
        this.f8660w = size;
        return size;
    }

    public C0139b w(int i10) {
        return (C0139b) this.f8658u.get(i10);
    }

    public int x() {
        return this.f8658u.size();
    }

    public List y() {
        return this.f8658u;
    }

    private b(Sb.i.b bVar) {
        super(bVar);
        this.f8659v = (byte) -1;
        this.f8660w = -1;
        this.f8655r = bVar.j();
    }

    private b(boolean z10) {
        this.f8659v = (byte) -1;
        this.f8660w = -1;
        this.f8655r = Sb.d.f16273q;
    }

    private b(Sb.e eVar, Sb.g gVar) {
        this.f8659v = (byte) -1;
        this.f8660w = -1;
        C();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            this.f8656s |= 1;
                            this.f8657t = eVar.r();
                        } else if (iJ != 18) {
                            if (!o(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            if ((c10 & 2) != 2) {
                                this.f8658u = new ArrayList();
                                c10 = 2;
                            }
                            this.f8658u.add(eVar.t(C0139b.f8662y, gVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((c10 & 2) == 2) {
                        this.f8658u = Collections.unmodifiableList(this.f8658u);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f8655r = bVarY.j();
                    }
                    l();
                    throw th;
                }
            } catch (Sb.k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new Sb.k(e11.getMessage()).i(this);
            }
        }
        if ((c10 & 2) == 2) {
            this.f8658u = Collections.unmodifiableList(this.f8658u);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f8655r = bVarY.j();
        }
        l();
    }

    public static final class c extends Sb.i.b implements Sb.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f8717r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f8718s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List f8719t = Collections.EMPTY_LIST;

        private c() {
            t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c q() {
            return new c();
        }

        private void r() {
            if ((this.f8717r & 2) != 2) {
                this.f8719t = new ArrayList(this.f8719t);
                this.f8717r |= 2;
            }
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b build() {
            b bVarO = o();
            if (bVarO.d()) {
                return bVarO;
            }
            throw Sb.a.AbstractC0236a.i(bVarO);
        }

        public b o() {
            b bVar = new b(this);
            int i10 = (this.f8717r & 1) != 1 ? 0 : 1;
            bVar.f8657t = this.f8718s;
            if ((this.f8717r & 2) == 2) {
                this.f8719t = Collections.unmodifiableList(this.f8719t);
                this.f8717r &= -3;
            }
            bVar.f8658u = this.f8719t;
            bVar.f8656s = i10;
            return bVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public c clone() {
            return q().k(o());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public c k(b bVar) {
            if (bVar == b.z()) {
                return this;
            }
            if (bVar.B()) {
                w(bVar.A());
            }
            if (!bVar.f8658u.isEmpty()) {
                if (this.f8719t.isEmpty()) {
                    this.f8719t = bVar.f8658u;
                    this.f8717r &= -3;
                } else {
                    r();
                    this.f8719t.addAll(bVar.f8658u);
                }
            }
            l(j().b(bVar.f8655r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public c s(Sb.e eVar, Sb.g gVar) throws Throwable {
            b bVar = null;
            try {
                try {
                    b bVar2 = (b) b.f8654y.c(eVar, gVar);
                    if (bVar2 != null) {
                        k(bVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    b bVar3 = (b) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        bVar = bVar3;
                        if (bVar != null) {
                            k(bVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (bVar != null) {
                    k(bVar);
                }
                throw th;
            }
        }

        public c w(int i10) {
            this.f8717r |= 1;
            this.f8718s = i10;
            return this;
        }

        private void t() {
        }
    }
}
