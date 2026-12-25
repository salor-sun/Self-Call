package Ub;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p126ic.J0;
import p126ic.S;
import p126ic.W;
import p126ic.v0;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.EnumC2932f;
import p251rb.H;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2942p;
import p251rb.InterfaceC2943q;
import p251rb.N;
import p251rb.V;
import p251rb.b0;
import p251rb.c0;
import p251rb.i0;
import p251rb.u0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Qb.c f17490a = new Qb.c("kotlin.jvm.JvmName");

    public static boolean A(InterfaceC2939m interfaceC2939m) {
        return D(interfaceC2939m, EnumC2932f.ENUM_CLASS);
    }

    public static boolean B(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(36);
        }
        return D(interfaceC2939m, EnumC2932f.ENUM_ENTRY);
    }

    public static boolean C(InterfaceC2939m interfaceC2939m) {
        return D(interfaceC2939m, EnumC2932f.INTERFACE);
    }

    private static boolean D(InterfaceC2939m interfaceC2939m, EnumC2932f enumC2932f) {
        if (enumC2932f == null) {
            a(37);
        }
        return (interfaceC2939m instanceof InterfaceC2931e) && ((InterfaceC2931e) interfaceC2939m).l() == enumC2932f;
    }

    public static boolean E(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(1);
        }
        while (interfaceC2939m != null) {
            if (u(interfaceC2939m) || y(interfaceC2939m)) {
                return true;
            }
            interfaceC2939m = interfaceC2939m.b();
        }
        return false;
    }

    private static boolean F(S s10, InterfaceC2939m interfaceC2939m) {
        if (s10 == null) {
            a(30);
        }
        if (interfaceC2939m == null) {
            a(31);
        }
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (interfaceC2934hR == null) {
            return false;
        }
        InterfaceC2939m interfaceC2939mA = interfaceC2934hR.a();
        return (interfaceC2939mA instanceof InterfaceC2934h) && (interfaceC2939m instanceof InterfaceC2934h) && ((InterfaceC2934h) interfaceC2939m).n().equals(((InterfaceC2934h) interfaceC2939mA).n());
    }

    public static boolean G(InterfaceC2939m interfaceC2939m) {
        return (D(interfaceC2939m, EnumC2932f.CLASS) || D(interfaceC2939m, EnumC2932f.INTERFACE)) && ((InterfaceC2931e) interfaceC2939m).w() == E.SEALED;
    }

    public static boolean H(InterfaceC2931e interfaceC2931e, InterfaceC2931e interfaceC2931e2) {
        if (interfaceC2931e == null) {
            a(28);
        }
        if (interfaceC2931e2 == null) {
            a(29);
        }
        return I(interfaceC2931e.r(), interfaceC2931e2.a());
    }

    public static boolean I(S s10, InterfaceC2939m interfaceC2939m) {
        if (s10 == null) {
            a(32);
        }
        if (interfaceC2939m == null) {
            a(33);
        }
        if (F(s10, interfaceC2939m)) {
            return true;
        }
        Iterator it = s10.U0().m().iterator();
        while (it.hasNext()) {
            if (I((S) it.next(), interfaceC2939m)) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(InterfaceC2939m interfaceC2939m) {
        return interfaceC2939m != null && (interfaceC2939m.b() instanceof N);
    }

    public static boolean K(u0 u0Var, S s10) {
        if (u0Var == null) {
            a(65);
        }
        if (s10 == null) {
            a(66);
        }
        if (u0Var.S() || W.a(s10)) {
            return false;
        }
        if (J0.b(s10)) {
            return true;
        }
        p209ob.i iVarM = Yb.e.m(u0Var);
        if (!p209ob.i.t0(s10)) {
            p140jc.e eVar = p140jc.e.f38407a;
            if (!eVar.b(iVarM.X(), s10) && !eVar.b(iVarM.L().r(), s10) && !eVar.b(iVarM.i(), s10) && !p209ob.s.d(s10)) {
                return false;
            }
        }
        return true;
    }

    public static InterfaceC2928b L(InterfaceC2928b interfaceC2928b) {
        if (interfaceC2928b == null) {
            a(58);
        }
        while (interfaceC2928b.l() == InterfaceC2928b.a.FAKE_OVERRIDE) {
            Collection collectionD = interfaceC2928b.d();
            if (collectionD.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + interfaceC2928b);
            }
            interfaceC2928b = (InterfaceC2928b) collectionD.iterator().next();
        }
        return interfaceC2928b;
    }

    public static InterfaceC2943q M(InterfaceC2943q interfaceC2943q) {
        if (interfaceC2943q == null) {
            a(63);
        }
        if (interfaceC2943q instanceof InterfaceC2928b) {
            return L((InterfaceC2928b) interfaceC2943q);
        }
        if (interfaceC2943q == null) {
            a(64);
        }
        return interfaceC2943q;
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 60:
            case 63:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
            case 94:
                objArr[0] = "descriptor";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 45:
            case 66:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 67:
            case 68:
            case 69:
            case 76:
            case 77:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 65:
                objArr[0] = "variable";
                break;
            case 70:
                objArr[0] = "f";
                break;
            case 72:
                objArr[0] = "current";
                break;
            case 73:
                objArr[0] = "result";
                break;
            case 74:
                objArr[0] = "memberDescriptor";
                break;
            case 78:
            case 79:
            case 80:
                objArr[0] = "annotated";
                break;
            case 84:
            case 86:
            case 89:
            case 91:
                objArr[0] = "scope";
                break;
            case 87:
            case 90:
            case 92:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 59:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 61:
            case 62:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 71:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 75:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 82:
            case 83:
                objArr[1] = "getContainingSourceFile";
                break;
            case 85:
                objArr[1] = "getAllDescriptors";
                break;
            case 88:
                objArr[1] = "getFunctionByName";
                break;
            case 93:
                objArr[1] = "getPropertyByName";
                break;
            case 95:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 60:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 63:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 65:
            case 66:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 67:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 69:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 70:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 72:
            case 73:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 74:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 76:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 77:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 78:
                objArr[2] = "getJvmName";
                break;
            case 79:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 80:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
                objArr[2] = "getContainingSourceFile";
                break;
            case 84:
                objArr[2] = "getAllDescriptors";
                break;
            case 86:
            case 87:
                objArr[2] = "getFunctionByName";
                break;
            case 89:
            case 90:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 91:
            case 92:
                objArr[2] = "getPropertyByName";
                break;
            case 94:
                objArr[2] = "getDirectMember";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static boolean b(InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2) {
        if (interfaceC2939m == null) {
            a(16);
        }
        if (interfaceC2939m2 == null) {
            a(17);
        }
        return g(interfaceC2939m).equals(g(interfaceC2939m2));
    }

    private static void c(InterfaceC2927a interfaceC2927a, Set set) {
        if (interfaceC2927a == null) {
            a(72);
        }
        if (set == null) {
            a(73);
        }
        if (set.contains(interfaceC2927a)) {
            return;
        }
        Iterator it = interfaceC2927a.a().d().iterator();
        while (it.hasNext()) {
            InterfaceC2927a interfaceC2927aA = ((InterfaceC2927a) it.next()).a();
            c(interfaceC2927aA, set);
            set.add(interfaceC2927aA);
        }
    }

    public static Set d(InterfaceC2927a interfaceC2927a) {
        if (interfaceC2927a == null) {
            a(70);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c(interfaceC2927a.a(), linkedHashSet);
        return linkedHashSet;
    }

    public static InterfaceC2931e e(S s10) {
        if (s10 == null) {
            a(45);
        }
        return f(s10.U0());
    }

    public static InterfaceC2931e f(v0 v0Var) {
        if (v0Var == null) {
            a(46);
        }
        InterfaceC2931e interfaceC2931e = (InterfaceC2931e) v0Var.r();
        if (interfaceC2931e == null) {
            a(47);
        }
        return interfaceC2931e;
    }

    public static H g(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(21);
        }
        H hI = i(interfaceC2939m);
        if (hI == null) {
            a(22);
        }
        return hI;
    }

    public static H h(S s10) {
        if (s10 == null) {
            a(20);
        }
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (interfaceC2934hR == null) {
            return null;
        }
        return i(interfaceC2934hR);
    }

    public static H i(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(23);
        }
        while (interfaceC2939m != null) {
            if (interfaceC2939m instanceof H) {
                return (H) interfaceC2939m;
            }
            if (interfaceC2939m instanceof V) {
                return ((V) interfaceC2939m).G0();
            }
            interfaceC2939m = interfaceC2939m.b();
        }
        return null;
    }

    public static i0 j(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(81);
        }
        if (interfaceC2939m instanceof b0) {
            interfaceC2939m = ((b0) interfaceC2939m).a0();
        }
        if (interfaceC2939m instanceof InterfaceC2942p) {
            i0 i0VarB = ((InterfaceC2942p) interfaceC2939m).m().b();
            if (i0VarB == null) {
                a(82);
            }
            return i0VarB;
        }
        i0 i0Var = i0.f42541a;
        if (i0Var == null) {
            a(83);
        }
        return i0Var;
    }

    public static AbstractC2946u k(InterfaceC2931e interfaceC2931e, boolean z10) {
        if (interfaceC2931e == null) {
            a(48);
        }
        EnumC2932f enumC2932fL = interfaceC2931e.l();
        if (enumC2932fL == EnumC2932f.ENUM_CLASS || enumC2932fL.f()) {
            AbstractC2946u abstractC2946u = AbstractC2945t.f42548a;
            if (abstractC2946u == null) {
                a(49);
            }
            return abstractC2946u;
        }
        if (G(interfaceC2931e)) {
            if (z10) {
                AbstractC2946u abstractC2946u2 = AbstractC2945t.f42550c;
                if (abstractC2946u2 == null) {
                    a(50);
                }
                return abstractC2946u2;
            }
            AbstractC2946u abstractC2946u3 = AbstractC2945t.f42548a;
            if (abstractC2946u3 == null) {
                a(51);
            }
            return abstractC2946u3;
        }
        if (u(interfaceC2931e)) {
            AbstractC2946u abstractC2946u4 = AbstractC2945t.f42559l;
            if (abstractC2946u4 == null) {
                a(52);
            }
            return abstractC2946u4;
        }
        AbstractC2946u abstractC2946u5 = AbstractC2945t.f42552e;
        if (abstractC2946u5 == null) {
            a(53);
        }
        return abstractC2946u5;
    }

    public static c0 l(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(0);
        }
        if (interfaceC2939m instanceof InterfaceC2931e) {
            return ((InterfaceC2931e) interfaceC2939m).Q0();
        }
        return null;
    }

    public static Qb.d m(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(2);
        }
        Qb.c cVarO = o(interfaceC2939m);
        return cVarO != null ? cVarO.i() : p(interfaceC2939m);
    }

    public static Qb.c n(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(3);
        }
        Qb.c cVarO = o(interfaceC2939m);
        if (cVarO == null) {
            cVarO = p(interfaceC2939m).m();
        }
        if (cVarO == null) {
            a(4);
        }
        return cVarO;
    }

    private static Qb.c o(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(5);
        }
        if ((interfaceC2939m instanceof H) || p154kc.l.m(interfaceC2939m)) {
            return Qb.c.f13827d;
        }
        if (interfaceC2939m instanceof V) {
            return ((V) interfaceC2939m).f();
        }
        if (interfaceC2939m instanceof N) {
            return ((N) interfaceC2939m).f();
        }
        return null;
    }

    private static Qb.d p(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(6);
        }
        Qb.d dVarB = m(interfaceC2939m.b()).b(interfaceC2939m.getName());
        if (dVarB == null) {
            a(7);
        }
        return dVarB;
    }

    public static InterfaceC2939m q(InterfaceC2939m interfaceC2939m, Class cls) {
        if (cls == null) {
            a(18);
        }
        return r(interfaceC2939m, cls, true);
    }

    public static InterfaceC2939m r(InterfaceC2939m interfaceC2939m, Class cls, boolean z10) {
        if (cls == null) {
            a(19);
        }
        if (interfaceC2939m == null) {
            return null;
        }
        if (z10) {
            interfaceC2939m = interfaceC2939m.b();
        }
        while (interfaceC2939m != null) {
            if (cls.isInstance(interfaceC2939m)) {
                return interfaceC2939m;
            }
            interfaceC2939m = interfaceC2939m.b();
        }
        return null;
    }

    public static InterfaceC2931e s(InterfaceC2931e interfaceC2931e) {
        if (interfaceC2931e == null) {
            a(44);
        }
        Iterator it = interfaceC2931e.n().m().iterator();
        while (it.hasNext()) {
            InterfaceC2931e interfaceC2931eE = e((S) it.next());
            if (interfaceC2931eE.l() != EnumC2932f.INTERFACE) {
                return interfaceC2931eE;
            }
        }
        return null;
    }

    public static boolean t(InterfaceC2939m interfaceC2939m) {
        return D(interfaceC2939m, EnumC2932f.ANNOTATION_CLASS);
    }

    public static boolean u(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(34);
        }
        return v(interfaceC2939m) && interfaceC2939m.getName().equals(Qb.h.f13844b);
    }

    public static boolean v(InterfaceC2939m interfaceC2939m) {
        return D(interfaceC2939m, EnumC2932f.CLASS);
    }

    public static boolean w(InterfaceC2939m interfaceC2939m) {
        return v(interfaceC2939m) || A(interfaceC2939m);
    }

    public static boolean x(InterfaceC2939m interfaceC2939m) {
        return D(interfaceC2939m, EnumC2932f.OBJECT) && ((InterfaceC2931e) interfaceC2939m).f0();
    }

    public static boolean y(InterfaceC2939m interfaceC2939m) {
        return (interfaceC2939m instanceof InterfaceC2943q) && ((InterfaceC2943q) interfaceC2939m).g() == AbstractC2945t.f42553f;
    }

    public static boolean z(InterfaceC2931e interfaceC2931e, InterfaceC2931e interfaceC2931e2) {
        if (interfaceC2931e == null) {
            a(26);
        }
        if (interfaceC2931e2 == null) {
            a(27);
        }
        Iterator it = interfaceC2931e.n().m().iterator();
        while (it.hasNext()) {
            if (F((S) it.next(), interfaceC2931e2.a())) {
                return true;
            }
        }
        return false;
    }
}
