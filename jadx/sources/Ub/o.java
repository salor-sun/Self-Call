package Ub;

import Ma.D;
import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p126ic.C2535g;
import p126ic.L;
import p126ic.S;
import p126ic.W;
import p126ic.u0;
import p126ic.v0;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2943q;
import p251rb.InterfaceC2951z;
import p251rb.Y;
import p251rb.Z;
import p251rb.c0;
import p251rb.m0;
import p251rb.t0;
import p293ub.AbstractC3027s;
import p293ub.J;
import p293ub.K;

/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List f17502e = AbstractC1199u.U0(ServiceLoader.load(j.class, j.class.getClassLoader()));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f17503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final jc.e.a f17504g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p140jc.g f17505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p140jc.f f17506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final jc.e.a f17507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function2 f17508d;

    static class a implements jc.e.a {
        a() {
        }

        private static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // jc.e.a
        public boolean a(v0 v0Var, v0 v0Var2) {
            if (v0Var == null) {
                b(0);
            }
            if (v0Var2 == null) {
                b(1);
            }
            return v0Var.equals(v0Var2);
        }
    }

    static class b implements Function2 {
        b() {
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Pair w(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2) {
            return new Pair(interfaceC2927a, interfaceC2927a2);
        }
    }

    static class c implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC2939m f17509q;

        c(InterfaceC2939m interfaceC2939m) {
            this.f17509q = interfaceC2939m;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean c(InterfaceC2928b interfaceC2928b) {
            return Boolean.valueOf(interfaceC2928b.b() == this.f17509q);
        }
    }

    static class e implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC2931e f17510q;

        e(InterfaceC2931e interfaceC2931e) {
            this.f17510q = interfaceC2931e;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean c(InterfaceC2928b interfaceC2928b) {
            boolean z10 = false;
            if (!AbstractC2945t.g(interfaceC2928b.g()) && AbstractC2945t.h(interfaceC2928b, this.f17510q, false)) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    static class g implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ n f17511q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC2928b f17512r;

        g(n nVar, InterfaceC2928b interfaceC2928b) {
            this.f17511q = nVar;
            this.f17512r = interfaceC2928b;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public D c(InterfaceC2928b interfaceC2928b) {
            this.f17511q.b(this.f17512r, interfaceC2928b);
            return D.f10906a;
        }
    }

    static /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f17514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f17515c;

        static {
            int[] iArr = new int[E.values().length];
            f17515c = iArr;
            try {
                iArr[E.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17515c[E.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17515c[E.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17515c[E.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[i.a.values().length];
            f17514b = iArr2;
            try {
                iArr2[i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17514b[i.a.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17514b[i.a.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[j.b.values().length];
            f17513a = iArr3;
            try {
                iArr3[j.b.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f17513a[j.b.INCOMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f17513a[j.b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final i f17516c = new i(a.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f17517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f17518b;

        public enum a {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public i(a aVar, String str) {
            if (aVar == null) {
                a(3);
            }
            if (str == null) {
                a(4);
            }
            this.f17517a = aVar;
            this.f17518b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 3 : 2];
            if (i10 == 1 || i10 == 2) {
                objArr[0] = "debugMessage";
            } else if (i10 == 3) {
                objArr[0] = "success";
            } else if (i10 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            } else {
                objArr[0] = "debugMessage";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = "success";
                    break;
            }
            if (i10 == 1) {
                objArr[2] = "incompatible";
            } else if (i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        public static i b(String str) {
            if (str == null) {
                a(2);
            }
            return new i(a.CONFLICT, str);
        }

        public static i d(String str) {
            if (str == null) {
                a(1);
            }
            return new i(a.INCOMPATIBLE, str);
        }

        public static i e() {
            i iVar = f17516c;
            if (iVar == null) {
                a(0);
            }
            return iVar;
        }

        public a c() {
            a aVar = this.f17517a;
            if (aVar == null) {
                a(5);
            }
            return aVar;
        }

        public String toString() {
            return this.f17517a + ": " + this.f17518b;
        }
    }

    static {
        a aVar = new a();
        f17504g = aVar;
        f17503f = new o(aVar, jc.g.a.f38409a, jc.f.a.f38408a, null);
    }

    private o(jc.e.a aVar, p140jc.g gVar, p140jc.f fVar, Function2 function2) {
        if (aVar == null) {
            a(5);
        }
        if (gVar == null) {
            a(6);
        }
        if (fVar == null) {
            a(7);
        }
        this.f17507c = aVar;
        this.f17505a = gVar;
        this.f17506b = fVar;
        this.f17508d = function2;
    }

    private static boolean A(Y y10, Y y11) {
        if (y10 == null || y11 == null) {
            return true;
        }
        return H(y10, y11);
    }

    public static boolean B(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2) {
        if (interfaceC2927a == null) {
            a(65);
        }
        if (interfaceC2927a2 == null) {
            a(66);
        }
        S sE = interfaceC2927a.e();
        S sE2 = interfaceC2927a2.e();
        if (!H(interfaceC2927a, interfaceC2927a2)) {
            return false;
        }
        u0 u0VarL = f17503f.l(interfaceC2927a.getTypeParameters(), interfaceC2927a2.getTypeParameters());
        if (interfaceC2927a instanceof InterfaceC2951z) {
            return G(interfaceC2927a, sE, interfaceC2927a2, sE2, u0VarL);
        }
        if (!(interfaceC2927a instanceof Z)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC2927a.getClass());
        }
        Z z10 = (Z) interfaceC2927a;
        Z z11 = (Z) interfaceC2927a2;
        if (!A(z10.j(), z11.j())) {
            return false;
        }
        if (z10.S() && z11.S()) {
            return C2535g.f37870a.m(u0VarL, sE.X0(), sE2.X0());
        }
        return (z10.S() || !z11.S()) && G(interfaceC2927a, sE, interfaceC2927a2, sE2, u0VarL);
    }

    private static boolean C(InterfaceC2927a interfaceC2927a, Collection collection) {
        if (interfaceC2927a == null) {
            a(69);
        }
        if (collection == null) {
            a(70);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!B(interfaceC2927a, (InterfaceC2927a) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean G(InterfaceC2927a interfaceC2927a, S s10, InterfaceC2927a interfaceC2927a2, S s11, u0 u0Var) {
        if (interfaceC2927a == null) {
            a(71);
        }
        if (s10 == null) {
            a(72);
        }
        if (interfaceC2927a2 == null) {
            a(73);
        }
        if (s11 == null) {
            a(74);
        }
        if (u0Var == null) {
            a(75);
        }
        return C2535g.f37870a.t(u0Var, s10.X0(), s11.X0());
    }

    private static boolean H(InterfaceC2943q interfaceC2943q, InterfaceC2943q interfaceC2943q2) {
        if (interfaceC2943q == null) {
            a(67);
        }
        if (interfaceC2943q2 == null) {
            a(68);
        }
        Integer numD = AbstractC2945t.d(interfaceC2943q.g(), interfaceC2943q2.g());
        return numD == null || numD.intValue() >= 0;
    }

    public static boolean I(p251rb.D d10, p251rb.D d11, boolean z10) {
        if (d10 == null) {
            a(55);
        }
        if (d11 == null) {
            a(56);
        }
        return !AbstractC2945t.g(d11.g()) && AbstractC2945t.h(d11, d10, z10);
    }

    public static boolean J(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, boolean z10, boolean z11) {
        if (interfaceC2927a == null) {
            a(13);
        }
        if (interfaceC2927a2 == null) {
            a(14);
        }
        if (!interfaceC2927a.equals(interfaceC2927a2) && Ub.g.f17489a.k(interfaceC2927a.a(), interfaceC2927a2.a(), z10, z11)) {
            return true;
        }
        InterfaceC2927a interfaceC2927aA = interfaceC2927a2.a();
        Iterator it = Ub.i.d(interfaceC2927a).iterator();
        while (it.hasNext()) {
            if (Ub.g.f17489a.k(interfaceC2927aA, (InterfaceC2927a) it.next(), z10, z11)) {
                return true;
            }
        }
        return false;
    }

    public static void K(InterfaceC2928b interfaceC2928b, Function1 function1) {
        AbstractC2946u abstractC2946u;
        if (interfaceC2928b == null) {
            a(105);
        }
        for (InterfaceC2928b interfaceC2928b2 : interfaceC2928b.d()) {
            if (interfaceC2928b2.g() == AbstractC2945t.f42554g) {
                K(interfaceC2928b2, function1);
            }
        }
        if (interfaceC2928b.g() != AbstractC2945t.f42554g) {
            return;
        }
        AbstractC2946u abstractC2946uH = h(interfaceC2928b);
        if (abstractC2946uH == null) {
            if (function1 != null) {
                function1.c(interfaceC2928b);
            }
            abstractC2946u = AbstractC2945t.f42552e;
        } else {
            abstractC2946u = abstractC2946uH;
        }
        if (interfaceC2928b instanceof K) {
            ((K) interfaceC2928b).j1(abstractC2946u);
            Iterator it = ((Z) interfaceC2928b).B().iterator();
            while (it.hasNext()) {
                K((Y) it.next(), abstractC2946uH == null ? null : function1);
            }
            return;
        }
        if (interfaceC2928b instanceof AbstractC3027s) {
            ((AbstractC3027s) interfaceC2928b).q1(abstractC2946u);
            return;
        }
        J j10 = (J) interfaceC2928b;
        j10.U0(abstractC2946u);
        if (abstractC2946u != j10.a0().g()) {
            j10.S0(false);
        }
    }

    public static Object L(Collection collection, Function1 function1) {
        Object next;
        if (collection == null) {
            a(76);
        }
        if (function1 == null) {
            a(77);
        }
        if (collection.size() == 1) {
            Object objI0 = AbstractC1199u.i0(collection);
            if (objI0 == null) {
                a(78);
            }
            return objI0;
        }
        ArrayList arrayList = new ArrayList(2);
        List listY0 = AbstractC1199u.y0(collection, function1);
        Object objI1 = AbstractC1199u.i0(collection);
        InterfaceC2927a interfaceC2927a = (InterfaceC2927a) function1.c(objI1);
        for (Object obj : collection) {
            InterfaceC2927a interfaceC2927a2 = (InterfaceC2927a) function1.c(obj);
            if (C(interfaceC2927a2, listY0)) {
                arrayList.add(obj);
            }
            if (B(interfaceC2927a2, interfaceC2927a) && !B(interfaceC2927a, interfaceC2927a2)) {
                objI1 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objI1 == null) {
                a(79);
            }
            return objI1;
        }
        if (arrayList.size() == 1) {
            Object objI2 = AbstractC1199u.i0(arrayList);
            if (objI2 == null) {
                a(80);
            }
            return objI2;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (L.b(((InterfaceC2927a) function1.c(next)).e()));
        if (next != null) {
            return next;
        }
        Object objI3 = AbstractC1199u.i0(arrayList);
        if (objI3 == null) {
            a(82);
        }
        return objI3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case 80:
                                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case 31:
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
                                case 82:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            i11 = 2;
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case 40:
                objArr[0] = "firstParameters";
                break;
            case 41:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case 50:
                objArr[0] = "name";
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case 60:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 85:
            case 104:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 61:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = "a";
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 86:
            case 91:
            case 107:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case 83:
                objArr[0] = "overridables";
                break;
            case 77:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case 102:
                objArr[0] = "overrider";
                break;
            case 98:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i10 == 11 || i10 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i10 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i10 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i10 == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i10 == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i10 == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 40:
            case 41:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 61:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 91:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case 102:
            case 103:
            case 104:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
                                case 82:
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    private static boolean b(Collection collection) {
        if (collection == null) {
            a(61);
        }
        if (collection.size() < 2) {
            return true;
        }
        return AbstractC1199u.Y(collection, new c(((InterfaceC2928b) collection.iterator().next()).b()));
    }

    private static boolean c(m0 m0Var, m0 m0Var2, u0 u0Var) {
        if (m0Var == null) {
            a(47);
        }
        if (m0Var2 == null) {
            a(48);
        }
        if (u0Var == null) {
            a(49);
        }
        List<S> upperBounds = m0Var.getUpperBounds();
        ArrayList arrayList = new ArrayList(m0Var2.getUpperBounds());
        if (upperBounds.size() != arrayList.size()) {
            return false;
        }
        for (S s10 : upperBounds) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (d(s10, (S) listIterator.next(), u0Var)) {
                    listIterator.remove();
                }
            }
            return false;
        }
        return true;
    }

    private static boolean d(S s10, S s11, u0 u0Var) {
        if (s10 == null) {
            a(44);
        }
        if (s11 == null) {
            a(45);
        }
        if (u0Var == null) {
            a(46);
        }
        if (W.a(s10) && W.a(s11)) {
            return true;
        }
        return C2535g.f37870a.m(u0Var, s10.X0(), s11.X0());
    }

    private static i e(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2) {
        if ((interfaceC2927a.T() == null) != (interfaceC2927a2.T() == null)) {
            return i.d("Receiver presence mismatch");
        }
        if (interfaceC2927a.k().size() != interfaceC2927a2.k().size()) {
            return i.d("Value parameter number mismatch");
        }
        return null;
    }

    private static void f(InterfaceC2928b interfaceC2928b, Set set) {
        if (interfaceC2928b == null) {
            a(17);
        }
        if (set == null) {
            a(18);
        }
        if (interfaceC2928b.l().a()) {
            set.add(interfaceC2928b);
            return;
        }
        if (interfaceC2928b.d().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + interfaceC2928b);
        }
        Iterator it = interfaceC2928b.d().iterator();
        while (it.hasNext()) {
            f((InterfaceC2928b) it.next(), set);
        }
    }

    private static List g(InterfaceC2927a interfaceC2927a) {
        c0 c0VarT = interfaceC2927a.T();
        ArrayList arrayList = new ArrayList();
        if (c0VarT != null) {
            arrayList.add(c0VarT.getType());
        }
        Iterator it = interfaceC2927a.k().iterator();
        while (it.hasNext()) {
            arrayList.add(((t0) it.next()).getType());
        }
        return arrayList;
    }

    private static AbstractC2946u h(InterfaceC2928b interfaceC2928b) {
        if (interfaceC2928b == null) {
            a(106);
        }
        Collection<InterfaceC2928b> collectionD = interfaceC2928b.d();
        AbstractC2946u abstractC2946uU = u(collectionD);
        if (abstractC2946uU == null) {
            return null;
        }
        if (interfaceC2928b.l() != InterfaceC2928b.a.FAKE_OVERRIDE) {
            return abstractC2946uU.f();
        }
        for (InterfaceC2928b interfaceC2928b2 : collectionD) {
            if (interfaceC2928b2.w() != E.ABSTRACT && !interfaceC2928b2.g().equals(abstractC2946uU)) {
                return null;
            }
        }
        return abstractC2946uU;
    }

    public static o i(p140jc.g gVar, jc.e.a aVar) {
        if (gVar == null) {
            a(3);
        }
        if (aVar == null) {
            a(4);
        }
        return new o(aVar, gVar, jc.f.a.f38408a, null);
    }

    private static void j(Collection collection, InterfaceC2931e interfaceC2931e, n nVar) {
        if (collection == null) {
            a(83);
        }
        if (interfaceC2931e == null) {
            a(84);
        }
        if (nVar == null) {
            a(85);
        }
        Collection collectionT = t(interfaceC2931e, collection);
        boolean zIsEmpty = collectionT.isEmpty();
        if (!zIsEmpty) {
            collection = collectionT;
        }
        InterfaceC2928b interfaceC2928bO = ((InterfaceC2928b) L(collection, new d())).O(interfaceC2931e, n(collection, interfaceC2931e), zIsEmpty ? AbstractC2945t.f42555h : AbstractC2945t.f42554g, InterfaceC2928b.a.FAKE_OVERRIDE, false);
        nVar.d(interfaceC2928bO, collection);
        nVar.a(interfaceC2928bO);
    }

    private static void k(InterfaceC2931e interfaceC2931e, Collection collection, n nVar) {
        if (interfaceC2931e == null) {
            a(62);
        }
        if (collection == null) {
            a(63);
        }
        if (nVar == null) {
            a(64);
        }
        if (b(collection)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                j(Collections.singleton((InterfaceC2928b) it.next()), interfaceC2931e, nVar);
            }
        } else {
            LinkedList linkedList = new LinkedList(collection);
            while (!linkedList.isEmpty()) {
                j(q(w.a(linkedList), linkedList, nVar), interfaceC2931e, nVar);
            }
        }
    }

    private u0 l(List list, List list2) {
        if (list == null) {
            a(40);
        }
        if (list2 == null) {
            a(41);
        }
        if (list.isEmpty()) {
            u0 u0VarG0 = new p(null, this.f17507c, this.f17505a, this.f17506b, this.f17508d).G0(true, true, false);
            if (u0VarG0 == null) {
                a(42);
            }
            return u0VarG0;
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.put(((m0) list.get(i10)).n(), ((m0) list2.get(i10)).n());
        }
        u0 u0VarG1 = new p(map, this.f17507c, this.f17505a, this.f17506b, this.f17508d).G0(true, true, false);
        if (u0VarG1 == null) {
            a(43);
        }
        return u0VarG1;
    }

    public static o m(p140jc.g gVar) {
        if (gVar == null) {
            a(0);
        }
        return new o(f17504g, gVar, jc.f.a.f38408a, null);
    }

    private static E n(Collection collection, InterfaceC2931e interfaceC2931e) {
        if (collection == null) {
            a(86);
        }
        if (interfaceC2931e == null) {
            a(87);
        }
        Iterator it = collection.iterator();
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (it.hasNext()) {
            InterfaceC2928b interfaceC2928b = (InterfaceC2928b) it.next();
            int i10 = h.f17515c[interfaceC2928b.w().ordinal()];
            if (i10 == 1) {
                E e10 = E.FINAL;
                if (e10 == null) {
                    a(88);
                }
                return e10;
            }
            if (i10 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + interfaceC2928b);
            }
            if (i10 == 3) {
                z11 = true;
            } else if (i10 == 4) {
                z12 = true;
            }
        }
        if (interfaceC2931e.o0() && interfaceC2931e.w() != E.ABSTRACT && interfaceC2931e.w() != E.SEALED) {
            z10 = true;
        }
        if (z11 && !z12) {
            E e11 = E.OPEN;
            if (e11 == null) {
                a(89);
            }
            return e11;
        }
        if (!z11 && z12) {
            E eW = z10 ? interfaceC2931e.w() : E.ABSTRACT;
            if (eW == null) {
                a(90);
            }
            return eW;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            hashSet.addAll(z((InterfaceC2928b) it2.next()));
        }
        return y(r(hashSet), z10, interfaceC2931e.w());
    }

    private Collection o(InterfaceC2928b interfaceC2928b, Collection collection, InterfaceC2931e interfaceC2931e, n nVar) {
        if (interfaceC2928b == null) {
            a(57);
        }
        if (collection == null) {
            a(58);
        }
        if (interfaceC2931e == null) {
            a(59);
        }
        if (nVar == null) {
            a(60);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        p266sc.k kVarB = p266sc.k.b();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC2928b interfaceC2928b2 = (InterfaceC2928b) it.next();
            i.a aVarC = D(interfaceC2928b2, interfaceC2928b, interfaceC2931e).c();
            boolean zI = I(interfaceC2928b, interfaceC2928b2, false);
            int i10 = h.f17514b[aVarC.ordinal()];
            if (i10 == 1) {
                if (zI) {
                    kVarB.add(interfaceC2928b2);
                }
                arrayList.add(interfaceC2928b2);
            } else if (i10 == 2) {
                if (zI) {
                    nVar.c(interfaceC2928b2, interfaceC2928b);
                }
                arrayList.add(interfaceC2928b2);
            }
        }
        nVar.d(interfaceC2928b, kVarB);
        return arrayList;
    }

    public static Collection p(Object obj, Collection collection, Function1 function1, Function1 function2) {
        if (obj == null) {
            a(97);
        }
        if (collection == null) {
            a(98);
        }
        if (function1 == null) {
            a(99);
        }
        if (function2 == null) {
            a(100);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        InterfaceC2927a interfaceC2927a = (InterfaceC2927a) function1.c(obj);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC2927a interfaceC2927a2 = (InterfaceC2927a) function1.c(next);
            if (obj == next) {
                it.remove();
            } else {
                i.a aVarX = x(interfaceC2927a, interfaceC2927a2);
                if (aVarX == i.a.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (aVarX == i.a.CONFLICT) {
                    function2.c(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    private static Collection q(InterfaceC2928b interfaceC2928b, Queue queue, n nVar) {
        if (interfaceC2928b == null) {
            a(102);
        }
        if (queue == null) {
            a(103);
        }
        if (nVar == null) {
            a(104);
        }
        return p(interfaceC2928b, queue, new f(), new g(nVar, interfaceC2928b));
    }

    public static Set r(Set set) {
        if (set == null) {
            a(8);
        }
        return s(set, !set.isEmpty() && Yb.e.y(Yb.e.s((InterfaceC2939m) set.iterator().next())), null, new b());
    }

    public static Set s(Set set, boolean z10, p012ab.a aVar, Function2 function2) {
        if (set == null) {
            a(9);
        }
        if (function2 == null) {
            a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (aVar != null) {
                aVar.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(obj);
                    break;
                }
                Pair pair = (Pair) function2.w(obj, it.next());
                InterfaceC2927a interfaceC2927a = (InterfaceC2927a) pair.getFirst();
                InterfaceC2927a interfaceC2927a2 = (InterfaceC2927a) pair.getSecond();
                if (!J(interfaceC2927a, interfaceC2927a2, z10, true)) {
                    if (J(interfaceC2927a2, interfaceC2927a, z10, true)) {
                        break;
                    }
                } else {
                    it.remove();
                }
            }
        }
        return linkedHashSet;
    }

    public static Collection t(InterfaceC2931e interfaceC2931e, Collection collection) {
        if (interfaceC2931e == null) {
            a(94);
        }
        if (collection == null) {
            a(95);
        }
        List listF0 = AbstractC1199u.f0(collection, new e(interfaceC2931e));
        if (listF0 == null) {
            a(96);
        }
        return listF0;
    }

    public static AbstractC2946u u(Collection collection) {
        AbstractC2946u abstractC2946u;
        if (collection == null) {
            a(107);
        }
        if (collection.isEmpty()) {
            return AbstractC2945t.f42559l;
        }
        Iterator it = collection.iterator();
        loop0: while (true) {
            abstractC2946u = null;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                AbstractC2946u abstractC2946uG = ((InterfaceC2928b) it.next()).g();
                if (abstractC2946u != null) {
                    Integer numD = AbstractC2945t.d(abstractC2946uG, abstractC2946u);
                    if (numD == null) {
                        break;
                    }
                    if (numD.intValue() > 0) {
                    }
                }
                abstractC2946u = abstractC2946uG;
            }
        }
        if (abstractC2946u == null) {
            return null;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Integer numD2 = AbstractC2945t.d(abstractC2946u, ((InterfaceC2928b) it2.next()).g());
            if (numD2 == null || numD2.intValue() < 0) {
                return null;
            }
        }
        return abstractC2946u;
    }

    public static i w(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2) {
        boolean z10;
        if (interfaceC2927a == null) {
            a(38);
        }
        if (interfaceC2927a2 == null) {
            a(39);
        }
        boolean z11 = interfaceC2927a instanceof InterfaceC2951z;
        if ((z11 && !(interfaceC2927a2 instanceof InterfaceC2951z)) || (((z10 = interfaceC2927a instanceof Z)) && !(interfaceC2927a2 instanceof Z))) {
            return i.d("Member kind mismatch");
        }
        if (!z11 && !z10) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC2927a);
        }
        if (!interfaceC2927a.getName().equals(interfaceC2927a2.getName())) {
            return i.d("Name mismatch");
        }
        i iVarE = e(interfaceC2927a, interfaceC2927a2);
        if (iVarE != null) {
            return iVarE;
        }
        return null;
    }

    public static i.a x(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2) {
        o oVar = f17503f;
        i.a aVarC = oVar.D(interfaceC2927a2, interfaceC2927a, null).c();
        i.a aVarC2 = oVar.D(interfaceC2927a, interfaceC2927a2, null).c();
        i.a aVar = i.a.OVERRIDABLE;
        if (aVarC == aVar && aVarC2 == aVar) {
            return aVar;
        }
        i.a aVar2 = i.a.CONFLICT;
        return (aVarC == aVar2 || aVarC2 == aVar2) ? aVar2 : i.a.INCOMPATIBLE;
    }

    private static E y(Collection collection, boolean z10, E e10) {
        if (collection == null) {
            a(91);
        }
        if (e10 == null) {
            a(92);
        }
        E e11 = E.ABSTRACT;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC2928b interfaceC2928b = (InterfaceC2928b) it.next();
            E eW = (z10 && interfaceC2928b.w() == E.ABSTRACT) ? e10 : interfaceC2928b.w();
            if (eW.compareTo(e11) < 0) {
                e11 = eW;
            }
        }
        if (e11 == null) {
            a(93);
        }
        return e11;
    }

    public static Set z(InterfaceC2928b interfaceC2928b) {
        if (interfaceC2928b == null) {
            a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        f(interfaceC2928b, linkedHashSet);
        return linkedHashSet;
    }

    public i D(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, InterfaceC2931e interfaceC2931e) {
        if (interfaceC2927a == null) {
            a(19);
        }
        if (interfaceC2927a2 == null) {
            a(20);
        }
        i iVarE = E(interfaceC2927a, interfaceC2927a2, interfaceC2931e, false);
        if (iVarE == null) {
            a(21);
        }
        return iVarE;
    }

    public i E(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, InterfaceC2931e interfaceC2931e, boolean z10) {
        if (interfaceC2927a == null) {
            a(22);
        }
        if (interfaceC2927a2 == null) {
            a(23);
        }
        i iVarF = F(interfaceC2927a, interfaceC2927a2, z10);
        boolean z11 = iVarF.c() == i.a.OVERRIDABLE;
        for (j jVar : f17502e) {
            if (jVar.b() != j.a.CONFLICTS_ONLY && (!z11 || jVar.b() != j.a.SUCCESS_ONLY)) {
                int i10 = h.f17513a[jVar.a(interfaceC2927a, interfaceC2927a2, interfaceC2931e).ordinal()];
                if (i10 == 1) {
                    z11 = true;
                } else if (i10 == 2) {
                    i iVarD = i.d("External condition");
                    if (iVarD == null) {
                        a(24);
                    }
                    return iVarD;
                }
            }
        }
        if (!z11) {
            return iVarF;
        }
        for (j jVar2 : f17502e) {
            if (jVar2.b() == j.a.CONFLICTS_ONLY) {
                int i11 = h.f17513a[jVar2.a(interfaceC2927a, interfaceC2927a2, interfaceC2931e).ordinal()];
                if (i11 == 1) {
                    throw new IllegalStateException("Contract violation in " + jVar2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i11 == 2) {
                    i iVarD2 = i.d("External condition");
                    if (iVarD2 == null) {
                        a(26);
                    }
                    return iVarD2;
                }
            }
        }
        i iVarE = i.e();
        if (iVarE == null) {
            a(27);
        }
        return iVarE;
    }

    public i F(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, boolean z10) {
        if (interfaceC2927a == null) {
            a(28);
        }
        if (interfaceC2927a2 == null) {
            a(29);
        }
        i iVarW = w(interfaceC2927a, interfaceC2927a2);
        if (iVarW != null) {
            return iVarW;
        }
        List listG = g(interfaceC2927a);
        List listG2 = g(interfaceC2927a2);
        List typeParameters = interfaceC2927a.getTypeParameters();
        List typeParameters2 = interfaceC2927a2.getTypeParameters();
        int i10 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i10 < listG.size()) {
                if (!p140jc.e.f38407a.b((S) listG.get(i10), (S) listG2.get(i10))) {
                    i iVarD = i.d("Type parameter number mismatch");
                    if (iVarD == null) {
                        a(31);
                    }
                    return iVarD;
                }
                i10++;
            }
            i iVarB = i.b("Type parameter number mismatch");
            if (iVarB == null) {
                a(32);
            }
            return iVarB;
        }
        u0 u0VarL = l(typeParameters, typeParameters2);
        for (int i11 = 0; i11 < typeParameters.size(); i11++) {
            if (!c((m0) typeParameters.get(i11), (m0) typeParameters2.get(i11), u0VarL)) {
                i iVarD2 = i.d("Type parameter bounds mismatch");
                if (iVarD2 == null) {
                    a(33);
                }
                return iVarD2;
            }
        }
        while (i10 < listG.size()) {
            if (!d((S) listG.get(i10), (S) listG2.get(i10), u0VarL)) {
                i iVarD3 = i.d("Value parameter type mismatch");
                if (iVarD3 == null) {
                    a(34);
                }
                return iVarD3;
            }
            i10++;
        }
        if ((interfaceC2927a instanceof InterfaceC2951z) && (interfaceC2927a2 instanceof InterfaceC2951z) && ((InterfaceC2951z) interfaceC2927a).s() != ((InterfaceC2951z) interfaceC2927a2).s()) {
            i iVarB2 = i.b("Incompatible suspendability");
            if (iVarB2 == null) {
                a(35);
            }
            return iVarB2;
        }
        if (z10) {
            S sE = interfaceC2927a.e();
            S sE2 = interfaceC2927a2.e();
            if (sE != null && sE2 != null && ((!W.a(sE2) || !W.a(sE)) && !C2535g.f37870a.t(u0VarL, sE2.X0(), sE.X0()))) {
                i iVarB3 = i.b("Return type mismatch");
                if (iVarB3 == null) {
                    a(36);
                }
                return iVarB3;
            }
        }
        i iVarE = i.e();
        if (iVarE == null) {
            a(37);
        }
        return iVarE;
    }

    public void v(Qb.f fVar, Collection collection, Collection collection2, InterfaceC2931e interfaceC2931e, n nVar) {
        if (fVar == null) {
            a(50);
        }
        if (collection == null) {
            a(51);
        }
        if (collection2 == null) {
            a(52);
        }
        if (interfaceC2931e == null) {
            a(53);
        }
        if (nVar == null) {
            a(54);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            linkedHashSet.removeAll(o((InterfaceC2928b) it.next(), collection, interfaceC2931e, nVar));
        }
        k(interfaceC2931e, linkedHashSet, nVar);
    }

    static class d implements Function1 {
        d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC2928b c(InterfaceC2928b interfaceC2928b) {
            return interfaceC2928b;
        }
    }

    static class f implements Function1 {
        f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC2927a c(InterfaceC2928b interfaceC2928b) {
            return interfaceC2928b;
        }
    }
}
