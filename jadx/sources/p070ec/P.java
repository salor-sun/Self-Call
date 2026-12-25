package p070ec;

import Lb.k;
import Lb.y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p026bb.n;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.InterfaceC2928b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class P {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f34693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f34694c;

        static {
            int[] iArr = new int[k.values().length];
            try {
                iArr[k.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[k.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f34692a = iArr;
            int[] iArr2 = new int[InterfaceC2928b.a.values().length];
            try {
                iArr2[InterfaceC2928b.a.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InterfaceC2928b.a.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InterfaceC2928b.a.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[InterfaceC2928b.a.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f34693b = iArr2;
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
            f34694c = iArr3;
        }
    }

    public static final AbstractC2946u a(O o10, y yVar) {
        n.g(o10, "<this>");
        switch (yVar == null ? -1 : a.f34694c[yVar.ordinal()]) {
            case 1:
                AbstractC2946u abstractC2946u = AbstractC2945t.f42551d;
                n.f(abstractC2946u, "INTERNAL");
                return abstractC2946u;
            case 2:
                AbstractC2946u abstractC2946u2 = AbstractC2945t.f42548a;
                n.f(abstractC2946u2, "PRIVATE");
                return abstractC2946u2;
            case 3:
                AbstractC2946u abstractC2946u3 = AbstractC2945t.f42549b;
                n.f(abstractC2946u3, "PRIVATE_TO_THIS");
                return abstractC2946u3;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                AbstractC2946u abstractC2946u4 = AbstractC2945t.f42550c;
                n.f(abstractC2946u4, "PROTECTED");
                return abstractC2946u4;
            case 5:
                AbstractC2946u abstractC2946u5 = AbstractC2945t.f42552e;
                n.f(abstractC2946u5, "PUBLIC");
                return abstractC2946u5;
            case 6:
                AbstractC2946u abstractC2946u6 = AbstractC2945t.f42553f;
                n.f(abstractC2946u6, "LOCAL");
                return abstractC2946u6;
            default:
                AbstractC2946u abstractC2946u7 = AbstractC2945t.f42548a;
                n.f(abstractC2946u7, "PRIVATE");
                return abstractC2946u7;
        }
    }

    public static final InterfaceC2928b.a b(O o10, k kVar) {
        n.g(o10, "<this>");
        int i10 = kVar == null ? -1 : a.f34692a[kVar.ordinal()];
        if (i10 == 1) {
            return InterfaceC2928b.a.DECLARATION;
        }
        if (i10 == 2) {
            return InterfaceC2928b.a.FAKE_OVERRIDE;
        }
        if (i10 != 3) {
            return i10 != 4 ? InterfaceC2928b.a.DECLARATION : InterfaceC2928b.a.SYNTHESIZED;
        }
        return InterfaceC2928b.a.DELEGATION;
    }
}
