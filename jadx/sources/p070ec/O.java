package p070ec;

import Lb.c;
import Lb.l;
import Lb.r;
import Lb.t;
import Lb.y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p026bb.n;
import p126ic.N0;
import p251rb.E;
import p251rb.EnumC2932f;

/* JADX INFO: loaded from: classes2.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f34683a = new O();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f34685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f34686c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f34687d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f34688e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int[] f34689f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int[] f34690g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ int[] f34691h;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f34684a = iArr;
            int[] iArr2 = new int[E.values().length];
            try {
                iArr2[E.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[E.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[E.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[E.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f34685b = iArr2;
            int[] iArr3 = new int[y.values().length];
            try {
                iArr3[y.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[y.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[y.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[y.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[y.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[y.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f34686c = iArr3;
            int[] iArr4 = new int[c.EnumC0143c.values().length];
            try {
                iArr4[c.EnumC0143c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[c.EnumC0143c.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[c.EnumC0143c.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[c.EnumC0143c.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[c.EnumC0143c.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[c.EnumC0143c.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[c.EnumC0143c.COMPANION_OBJECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            f34687d = iArr4;
            int[] iArr5 = new int[EnumC2932f.values().length];
            try {
                iArr5[EnumC2932f.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[EnumC2932f.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[EnumC2932f.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[EnumC2932f.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[EnumC2932f.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[EnumC2932f.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            f34688e = iArr5;
            int[] iArr6 = new int[t.c.values().length];
            try {
                iArr6[t.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[t.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[t.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            f34689f = iArr6;
            int[] iArr7 = new int[r.b.c.values().length];
            try {
                iArr7[r.b.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr7[r.b.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr7[r.b.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr7[r.b.c.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
            f34690g = iArr7;
            int[] iArr8 = new int[N0.values().length];
            try {
                iArr8[N0.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr8[N0.OUT_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr8[N0.INVARIANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            f34691h = iArr8;
        }
    }

    private O() {
    }

    public final EnumC2932f a(c.EnumC0143c enumC0143c) {
        switch (enumC0143c == null ? -1 : a.f34687d[enumC0143c.ordinal()]) {
            case 1:
                return EnumC2932f.CLASS;
            case 2:
                return EnumC2932f.INTERFACE;
            case 3:
                return EnumC2932f.ENUM_CLASS;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return EnumC2932f.ENUM_ENTRY;
            case 5:
                return EnumC2932f.ANNOTATION_CLASS;
            case 6:
            case 7:
                return EnumC2932f.OBJECT;
            default:
                return EnumC2932f.CLASS;
        }
    }

    public final E b(l lVar) {
        int i10 = lVar == null ? -1 : a.f34684a[lVar.ordinal()];
        if (i10 == 1) {
            return E.FINAL;
        }
        if (i10 == 2) {
            return E.OPEN;
        }
        if (i10 != 3) {
            return i10 != 4 ? E.FINAL : E.SEALED;
        }
        return E.ABSTRACT;
    }

    public final N0 c(r.b.c cVar) {
        n.g(cVar, "projection");
        int i10 = a.f34690g[cVar.ordinal()];
        if (i10 == 1) {
            return N0.IN_VARIANCE;
        }
        if (i10 == 2) {
            return N0.OUT_VARIANCE;
        }
        if (i10 == 3) {
            return N0.INVARIANT;
        }
        if (i10 != 4) {
            throw new Ma.n();
        }
        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + cVar);
    }

    public final N0 d(t.c cVar) {
        n.g(cVar, "variance");
        int i10 = a.f34689f[cVar.ordinal()];
        if (i10 == 1) {
            return N0.IN_VARIANCE;
        }
        if (i10 == 2) {
            return N0.OUT_VARIANCE;
        }
        if (i10 == 3) {
            return N0.INVARIANT;
        }
        throw new Ma.n();
    }
}
