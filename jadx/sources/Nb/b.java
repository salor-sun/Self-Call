package Nb;

import Lb.k;
import Lb.l;
import Lb.y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final C0170b f11690A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final C0170b f11691B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final C0170b f11692C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final C0170b f11693D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final C0170b f11694E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final C0170b f11695F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final C0170b f11696G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final C0170b f11697H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C0170b f11698I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final C0170b f11699J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C0170b f11700K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final C0170b f11701L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final C0170b f11702M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final C0170b f11703N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final C0170b f11704O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final C0170b f11705P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0170b f11706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0170b f11707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0170b f11708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f11709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f11710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f11711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0170b f11712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0170b f11713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0170b f11714i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0170b f11715j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0170b f11716k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0170b f11717l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0170b f11718m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0170b f11719n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0170b f11720o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f11721p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0170b f11722q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0170b f11723r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C0170b f11724s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C0170b f11725t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C0170b f11726u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C0170b f11727v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C0170b f11728w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final C0170b f11729x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final C0170b f11730y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final C0170b f11731z;

    /* JADX INFO: renamed from: Nb.b$b, reason: collision with other inner class name */
    public static class C0170b extends d {
        public C0170b(int i10) {
            super(i10, 1);
        }

        @Override // Nb.b.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean d(int i10) {
            return Boolean.valueOf((i10 & (1 << this.f11733a)) != 0);
        }

        @Override // Nb.b.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f11733a;
            }
            return 0;
        }
    }

    private static class c extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Sb.j.a[] f11732c;

        public c(int i10, Sb.j.a[] aVarArr) {
            super(i10, g(aVarArr));
            this.f11732c = aVarArr;
        }

        private static /* synthetic */ void f(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        private static int g(Object[] objArr) {
            if (objArr == null) {
                f(0);
            }
            int length = objArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i10 = 31; i10 >= 0; i10--) {
                if (((1 << i10) & length) != 0) {
                    return i10 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + objArr.getClass());
        }

        @Override // Nb.b.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Sb.j.a d(int i10) {
            int i11 = (1 << this.f11734b) - 1;
            int i12 = this.f11733a;
            int i13 = (i10 & (i11 << i12)) >> i12;
            for (Sb.j.a aVar : this.f11732c) {
                if (aVar.b() == i13) {
                    return aVar;
                }
            }
            return null;
        }

        @Override // Nb.b.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int e(Sb.j.a aVar) {
            return aVar.b() << this.f11733a;
        }
    }

    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11734b;

        public static d a(d dVar, Sb.j.a[] aVarArr) {
            return new c(dVar.f11733a + dVar.f11734b, aVarArr);
        }

        public static C0170b b(d dVar) {
            return new C0170b(dVar.f11733a + dVar.f11734b);
        }

        public static C0170b c() {
            return new C0170b(0);
        }

        public abstract Object d(int i10);

        public abstract int e(Object obj);

        private d(int i10, int i11) {
            this.f11733a = i10;
            this.f11734b = i11;
        }
    }

    static {
        C0170b c0170bC = d.c();
        f11706a = c0170bC;
        f11707b = d.b(c0170bC);
        C0170b c0170bC2 = d.c();
        f11708c = c0170bC2;
        d dVarA = d.a(c0170bC2, y.values());
        f11709d = dVarA;
        d dVarA2 = d.a(dVarA, l.values());
        f11710e = dVarA2;
        d dVarA3 = d.a(dVarA2, Lb.c.EnumC0143c.values());
        f11711f = dVarA3;
        C0170b c0170bB = d.b(dVarA3);
        f11712g = c0170bB;
        C0170b c0170bB2 = d.b(c0170bB);
        f11713h = c0170bB2;
        C0170b c0170bB3 = d.b(c0170bB2);
        f11714i = c0170bB3;
        C0170b c0170bB4 = d.b(c0170bB3);
        f11715j = c0170bB4;
        C0170b c0170bB5 = d.b(c0170bB4);
        f11716k = c0170bB5;
        C0170b c0170bB6 = d.b(c0170bB5);
        f11717l = c0170bB6;
        f11718m = d.b(c0170bB6);
        C0170b c0170bB7 = d.b(dVarA);
        f11719n = c0170bB7;
        f11720o = d.b(c0170bB7);
        d dVarA4 = d.a(dVarA2, k.values());
        f11721p = dVarA4;
        C0170b c0170bB8 = d.b(dVarA4);
        f11722q = c0170bB8;
        C0170b c0170bB9 = d.b(c0170bB8);
        f11723r = c0170bB9;
        C0170b c0170bB10 = d.b(c0170bB9);
        f11724s = c0170bB10;
        C0170b c0170bB11 = d.b(c0170bB10);
        f11725t = c0170bB11;
        C0170b c0170bB12 = d.b(c0170bB11);
        f11726u = c0170bB12;
        C0170b c0170bB13 = d.b(c0170bB12);
        f11727v = c0170bB13;
        C0170b c0170bB14 = d.b(c0170bB13);
        f11728w = c0170bB14;
        f11729x = d.b(c0170bB14);
        C0170b c0170bB15 = d.b(dVarA4);
        f11730y = c0170bB15;
        C0170b c0170bB16 = d.b(c0170bB15);
        f11731z = c0170bB16;
        C0170b c0170bB17 = d.b(c0170bB16);
        f11690A = c0170bB17;
        C0170b c0170bB18 = d.b(c0170bB17);
        f11691B = c0170bB18;
        C0170b c0170bB19 = d.b(c0170bB18);
        f11692C = c0170bB19;
        C0170b c0170bB20 = d.b(c0170bB19);
        f11693D = c0170bB20;
        C0170b c0170bB21 = d.b(c0170bB20);
        f11694E = c0170bB21;
        C0170b c0170bB22 = d.b(c0170bB21);
        f11695F = c0170bB22;
        f11696G = d.b(c0170bB22);
        C0170b c0170bB23 = d.b(c0170bC2);
        f11697H = c0170bB23;
        C0170b c0170bB24 = d.b(c0170bB23);
        f11698I = c0170bB24;
        f11699J = d.b(c0170bB24);
        C0170b c0170bB25 = d.b(dVarA2);
        f11700K = c0170bB25;
        C0170b c0170bB26 = d.b(c0170bB25);
        f11701L = c0170bB26;
        f11702M = d.b(c0170bB26);
        C0170b c0170bC3 = d.c();
        f11703N = c0170bC3;
        f11704O = d.b(c0170bC3);
        f11705P = d.c();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    private static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "modality";
        } else if (i10 == 2) {
            objArr[0] = "kind";
        } else if (i10 == 5) {
            objArr[0] = "modality";
        } else if (i10 == 6) {
            objArr[0] = "memberKind";
        } else if (i10 == 8) {
            objArr[0] = "modality";
        } else if (i10 == 9) {
            objArr[0] = "memberKind";
        } else if (i10 != 11) {
            objArr[0] = "visibility";
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i10) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case 10:
            case 11:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static int b(boolean z10, y yVar, l lVar, boolean z11, boolean z12, boolean z13) {
        if (yVar == null) {
            a(10);
        }
        if (lVar == null) {
            a(11);
        }
        return f11708c.e(Boolean.valueOf(z10)) | f11710e.e(lVar) | f11709d.e(yVar) | f11700K.e(Boolean.valueOf(z11)) | f11701L.e(Boolean.valueOf(z12)) | f11702M.e(Boolean.valueOf(z13));
    }
}
