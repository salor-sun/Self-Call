package p209ob;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p027bc.k;
import p112hc.g;
import p112hc.n;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.D0;
import p126ic.J0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.s0;
import p126ic.v0;
import p251rb.AbstractC2944s;
import p251rb.AbstractC2950y;
import p251rb.H;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.N;
import p251rb.Z;
import p251rb.a0;
import p251rb.b0;
import p265sb.h;
import p293ub.F;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f40792g = f.o("<built-ins module>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private F f40793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p112hc.i f40794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p112hc.i f40795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p112hc.i f40796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f40797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n f40798f;

    class a implements p012ab.a {
        a() {
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection invoke() {
            return Arrays.asList(i.this.s().G(o.f40839A), i.this.s().G(o.f40841C), i.this.s().G(o.f40842D), i.this.s().G(o.f40840B));
        }
    }

    class b implements p012ab.a {
        b() {
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e invoke() {
            EnumMap enumMap = new EnumMap(l.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (l lVar : l.values()) {
                AbstractC2530d0 abstractC2530d0R = i.this.r(lVar.n().f());
                AbstractC2530d0 abstractC2530d0R2 = i.this.r(lVar.l().f());
                enumMap.put(lVar, abstractC2530d0R2);
                map.put(abstractC2530d0R, abstractC2530d0R2);
                map2.put(abstractC2530d0R2, abstractC2530d0R);
            }
            return new e(enumMap, map, map2, null);
        }
    }

    class c implements Function1 {
        c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC2931e c(f fVar) {
            InterfaceC2934h interfaceC2934hF = i.this.t().f(fVar, p363zb.d.FROM_BUILTINS);
            if (interfaceC2934hF == null) {
                throw new AssertionError("Built-in class " + o.f40839A.b(fVar) + " is not found");
            }
            if (interfaceC2934hF instanceof InterfaceC2931e) {
                return (InterfaceC2931e) interfaceC2934hF;
            }
            throw new AssertionError("Must be a class descriptor " + fVar + ", but was " + interfaceC2934hF);
        }
    }

    class d implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ F f40802q;

        d(F f10) {
            this.f40802q = f10;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void invoke() {
            if (i.this.f40793a == null) {
                i.this.f40793a = this.f40802q;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + i.this.f40793a + " (attempting to reset to " + this.f40802q + ")");
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map f40804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f40805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map f40806c;

        /* synthetic */ e(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i10 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private e(Map map, Map map2, Map map3) {
            if (map == null) {
                a(0);
            }
            if (map2 == null) {
                a(1);
            }
            if (map3 == null) {
                a(2);
            }
            this.f40804a = map;
            this.f40805b = map2;
            this.f40806c = map3;
        }
    }

    protected i(n nVar) {
        if (nVar == null) {
            a(0);
        }
        this.f40798f = nVar;
        this.f40796d = nVar.c(new a());
        this.f40795c = nVar.c(new b());
        this.f40797e = nVar.i(new c());
    }

    public static boolean A0(S s10) {
        if (s10 == null) {
            a(131);
        }
        return j0(s10, o.a.f40896K0.i());
    }

    private static S B(S s10, H h10) {
        Qb.b bVarN;
        Qb.b bVarA;
        InterfaceC2931e interfaceC2931eB;
        if (s10 == null) {
            a(71);
        }
        if (h10 == null) {
            a(72);
        }
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (interfaceC2934hR == null) {
            return null;
        }
        s sVar = s.f40993a;
        if (!sVar.b(interfaceC2934hR.getName()) || (bVarN = Yb.e.n(interfaceC2934hR)) == null || (bVarA = sVar.a(bVarN)) == null || (interfaceC2931eB = AbstractC2950y.b(h10, bVarA)) == null) {
            return null;
        }
        return interfaceC2931eB.r();
    }

    public static boolean B0(S s10) {
        if (s10 == null) {
            a(129);
        }
        return j0(s10, o.a.f40892I0.i());
    }

    public static boolean C0(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(10);
        }
        while (interfaceC2939m != null) {
            if (interfaceC2939m instanceof N) {
                return ((N) interfaceC2939m).f().h(o.f40874z);
            }
            interfaceC2939m = interfaceC2939m.b();
        }
        return false;
    }

    public static boolean D0(S s10) {
        if (s10 == null) {
            a(142);
        }
        return n0(s10, o.a.f40933f);
    }

    public static boolean E0(S s10) {
        if (s10 == null) {
            a(132);
        }
        return y0(s10) || B0(s10) || z0(s10) || A0(s10);
    }

    public static l O(S s10) {
        if (s10 == null) {
            a(92);
        }
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (interfaceC2934hR == null) {
            return null;
        }
        return Q(interfaceC2934hR);
    }

    public static l Q(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(77);
        }
        if (o.a.f40914T0.contains(interfaceC2939m.getName())) {
            return (l) o.a.f40918V0.get(Ub.i.m(interfaceC2939m));
        }
        return null;
    }

    private InterfaceC2931e R(l lVar) {
        if (lVar == null) {
            a(16);
        }
        return q(lVar.n().f());
    }

    public static l T(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(76);
        }
        if (o.a.f40912S0.contains(interfaceC2939m.getName())) {
            return (l) o.a.f40916U0.get(Ub.i.m(interfaceC2939m));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 3:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                case 5:
                case 6:
                case 7:
                case 8:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                case 3:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                case 5:
                case 6:
                case 7:
                case 8:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                                        case 65:
                                        case 66:
                                        case 67:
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
            case 72:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 54:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT /* 128 */:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 161:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
            case 70:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case 160:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "getBuiltInsPackageScope";
        } else if (i10 == 13) {
            objArr[1] = "getBuiltInClassByFqName";
        } else if (i10 == 15) {
            objArr[1] = "getBuiltInClassByName";
        } else if (i10 == 69) {
            objArr[1] = "getArrayElementType";
        } else if (i10 == 74) {
            objArr[1] = "getPrimitiveArrayKotlinType";
        } else if (i10 == 81 || i10 == 84) {
            objArr[1] = "getArrayType";
        } else if (i10 == 86) {
            objArr[1] = "getEnumType";
        } else if (i10 != 87) {
            switch (i10) {
                case 3:
                    objArr[1] = "getAdditionalClassPartsProvider";
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    objArr[1] = "getPlatformDependentDeclarationFilter";
                    break;
                case 5:
                    objArr[1] = "getClassDescriptorFactories";
                    break;
                case 6:
                    objArr[1] = "getStorageManager";
                    break;
                case 7:
                    objArr[1] = "getBuiltInsModule";
                    break;
                case 8:
                    objArr[1] = "getBuiltInPackagesImportedByDefault";
                    break;
                default:
                    switch (i10) {
                        case 18:
                            objArr[1] = "getSuspendFunction";
                            break;
                        case 19:
                            objArr[1] = "getKFunction";
                            break;
                        case 20:
                            objArr[1] = "getKSuspendFunction";
                            break;
                        case 21:
                            objArr[1] = "getKClass";
                            break;
                        case 22:
                            objArr[1] = "getKType";
                            break;
                        case 23:
                            objArr[1] = "getKCallable";
                            break;
                        case 24:
                            objArr[1] = "getKProperty";
                            break;
                        case 25:
                            objArr[1] = "getKProperty0";
                            break;
                        case 26:
                            objArr[1] = "getKProperty1";
                            break;
                        case 27:
                            objArr[1] = "getKProperty2";
                            break;
                        case 28:
                            objArr[1] = "getKMutableProperty0";
                            break;
                        case 29:
                            objArr[1] = "getKMutableProperty1";
                            break;
                        case 30:
                            objArr[1] = "getKMutableProperty2";
                            break;
                        case 31:
                            objArr[1] = "getIterator";
                            break;
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                            objArr[1] = "getIterable";
                            break;
                        case 33:
                            objArr[1] = "getMutableIterable";
                            break;
                        case 34:
                            objArr[1] = "getMutableIterator";
                            break;
                        case 35:
                            objArr[1] = "getCollection";
                            break;
                        case 36:
                            objArr[1] = "getMutableCollection";
                            break;
                        case 37:
                            objArr[1] = "getList";
                            break;
                        case 38:
                            objArr[1] = "getMutableList";
                            break;
                        case 39:
                            objArr[1] = "getSet";
                            break;
                        case 40:
                            objArr[1] = "getMutableSet";
                            break;
                        case 41:
                            objArr[1] = "getMap";
                            break;
                        case 42:
                            objArr[1] = "getMutableMap";
                            break;
                        case 43:
                            objArr[1] = "getMapEntry";
                            break;
                        case 44:
                            objArr[1] = "getMutableMapEntry";
                            break;
                        case 45:
                            objArr[1] = "getListIterator";
                            break;
                        case 46:
                            objArr[1] = "getMutableListIterator";
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                    objArr[1] = "getBuiltInTypeByClassName";
                                    break;
                                case 49:
                                    objArr[1] = "getNothingType";
                                    break;
                                case 50:
                                    objArr[1] = "getNullableNothingType";
                                    break;
                                case 51:
                                    objArr[1] = "getAnyType";
                                    break;
                                case 52:
                                    objArr[1] = "getNullableAnyType";
                                    break;
                                case 53:
                                    objArr[1] = "getDefaultBound";
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                            objArr[1] = "getPrimitiveKotlinType";
                                            break;
                                        case 56:
                                            objArr[1] = "getNumberType";
                                            break;
                                        case 57:
                                            objArr[1] = "getByteType";
                                            break;
                                        case 58:
                                            objArr[1] = "getShortType";
                                            break;
                                        case 59:
                                            objArr[1] = "getIntType";
                                            break;
                                        case 60:
                                            objArr[1] = "getLongType";
                                            break;
                                        case 61:
                                            objArr[1] = "getFloatType";
                                            break;
                                        case 62:
                                            objArr[1] = "getDoubleType";
                                            break;
                                        case 63:
                                            objArr[1] = "getCharType";
                                            break;
                                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                                            objArr[1] = "getBooleanType";
                                            break;
                                        case 65:
                                            objArr[1] = "getUnitType";
                                            break;
                                        case 66:
                                            objArr[1] = "getStringType";
                                            break;
                                        case 67:
                                            objArr[1] = "getIterableType";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "getAnnotationType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 70:
                objArr[2] = "getArrayElementTypeOrNull";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT /* 128 */:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isDeprecated";
                break;
            case 161:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                case 3:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    switch (i10) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                                        case 65:
                                        case 66:
                                        case 67:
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

    public static boolean b0(InterfaceC2931e interfaceC2931e) {
        if (interfaceC2931e == null) {
            a(108);
        }
        return e(interfaceC2931e, o.a.f40925b);
    }

    public static boolean c0(S s10) {
        if (s10 == null) {
            a(139);
        }
        return i0(s10, o.a.f40925b);
    }

    public static boolean d0(S s10) {
        if (s10 == null) {
            a(88);
        }
        return i0(s10, o.a.f40939i);
    }

    private static boolean e(InterfaceC2934h interfaceC2934h, Qb.d dVar) {
        if (interfaceC2934h == null) {
            a(103);
        }
        if (dVar == null) {
            a(104);
        }
        return interfaceC2934h.getName().equals(dVar.j()) && dVar.equals(Ub.i.m(interfaceC2934h));
    }

    public static boolean e0(S s10) {
        if (s10 == null) {
            a(90);
        }
        return d0(s10) || r0(s10);
    }

    public static boolean f0(InterfaceC2931e interfaceC2931e) {
        if (interfaceC2931e == null) {
            a(89);
        }
        return e(interfaceC2931e, o.a.f40939i) || Q(interfaceC2931e) != null;
    }

    public static boolean g0(S s10) {
        if (s10 == null) {
            a(110);
        }
        return j0(s10, o.a.f40941j);
    }

    public static boolean h0(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(9);
        }
        return Ub.i.r(interfaceC2939m, p209ob.c.class, false) != null;
    }

    private static boolean i0(S s10, Qb.d dVar) {
        if (s10 == null) {
            a(97);
        }
        if (dVar == null) {
            a(98);
        }
        return x0(s10.U0(), dVar);
    }

    private static boolean j0(S s10, Qb.d dVar) {
        if (s10 == null) {
            a(134);
        }
        if (dVar == null) {
            a(135);
        }
        return i0(s10, dVar) && !s10.V0();
    }

    public static boolean k0(S s10) {
        if (s10 == null) {
            a(141);
        }
        return q0(s10);
    }

    public static boolean l0(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            a(160);
        }
        if (interfaceC2939m.a().getAnnotations().k(o.a.f40971y)) {
            return true;
        }
        if (interfaceC2939m instanceof Z) {
            Z z10 = (Z) interfaceC2939m;
            boolean zS = z10.S();
            a0 a0VarH = z10.h();
            b0 b0VarJ = z10.j();
            if (a0VarH != null && l0(a0VarH) && (!zS || (b0VarJ != null && l0(b0VarJ)))) {
                return true;
            }
        }
        return false;
    }

    public static boolean m0(InterfaceC2931e interfaceC2931e) {
        if (interfaceC2931e == null) {
            a(158);
        }
        return e(interfaceC2931e, o.a.f40946l0);
    }

    private static boolean n0(S s10, Qb.d dVar) {
        if (s10 == null) {
            a(105);
        }
        if (dVar == null) {
            a(106);
        }
        return !s10.V0() && i0(s10, dVar);
    }

    public static boolean o0(S s10) {
        if (s10 == null) {
            a(136);
        }
        return p0(s10) && !J0.l(s10);
    }

    public static boolean p0(S s10) {
        if (s10 == null) {
            a(138);
        }
        return i0(s10, o.a.f40927c);
    }

    private InterfaceC2931e q(String str) {
        if (str == null) {
            a(14);
        }
        InterfaceC2931e interfaceC2931e = (InterfaceC2931e) this.f40797e.c(f.l(str));
        if (interfaceC2931e == null) {
            a(15);
        }
        return interfaceC2931e;
    }

    public static boolean q0(S s10) {
        if (s10 == null) {
            a(140);
        }
        return c0(s10) && s10.V0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC2530d0 r(String str) {
        if (str == null) {
            a(47);
        }
        AbstractC2530d0 abstractC2530d0R = q(str).r();
        if (abstractC2530d0R == null) {
            a(48);
        }
        return abstractC2530d0R;
    }

    public static boolean r0(S s10) {
        if (s10 == null) {
            a(91);
        }
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        return (interfaceC2934hR == null || Q(interfaceC2934hR) == null) ? false : true;
    }

    public static boolean s0(InterfaceC2931e interfaceC2931e) {
        if (interfaceC2931e == null) {
            a(96);
        }
        return T(interfaceC2931e) != null;
    }

    public static boolean t0(S s10) {
        if (s10 == null) {
            a(94);
        }
        return !s10.V0() && u0(s10);
    }

    public static boolean u0(S s10) {
        if (s10 == null) {
            a(95);
        }
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        return (interfaceC2934hR instanceof InterfaceC2931e) && s0((InterfaceC2931e) interfaceC2934hR);
    }

    public static boolean v0(InterfaceC2931e interfaceC2931e) {
        if (interfaceC2931e == null) {
            a(107);
        }
        return e(interfaceC2931e, o.a.f40925b) || e(interfaceC2931e, o.a.f40927c);
    }

    public static boolean w0(S s10) {
        return s10 != null && n0(s10, o.a.f40937h);
    }

    public static boolean x0(v0 v0Var, Qb.d dVar) {
        if (v0Var == null) {
            a(101);
        }
        if (dVar == null) {
            a(102);
        }
        InterfaceC2934h interfaceC2934hR = v0Var.r();
        return (interfaceC2934hR instanceof InterfaceC2931e) && e(interfaceC2934hR, dVar);
    }

    public static boolean y0(S s10) {
        if (s10 == null) {
            a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        }
        return j0(s10, o.a.f40890H0.i());
    }

    public static boolean z0(S s10) {
        if (s10 == null) {
            a(130);
        }
        return j0(s10, o.a.f40894J0.i());
    }

    public AbstractC2530d0 A() {
        AbstractC2530d0 abstractC2530d0S = S(l.DOUBLE);
        if (abstractC2530d0S == null) {
            a(62);
        }
        return abstractC2530d0S;
    }

    public AbstractC2530d0 C() {
        AbstractC2530d0 abstractC2530d0S = S(l.FLOAT);
        if (abstractC2530d0S == null) {
            a(61);
        }
        return abstractC2530d0S;
    }

    public InterfaceC2931e D(int i10) {
        return q(o.b(i10));
    }

    public AbstractC2530d0 E() {
        AbstractC2530d0 abstractC2530d0S = S(l.INT);
        if (abstractC2530d0S == null) {
            a(59);
        }
        return abstractC2530d0S;
    }

    public InterfaceC2931e F() {
        InterfaceC2931e interfaceC2931eP = p(o.a.f40946l0.m());
        if (interfaceC2931eP == null) {
            a(21);
        }
        return interfaceC2931eP;
    }

    public void F0(F f10) {
        if (f10 == null) {
            a(1);
        }
        this.f40798f.d(new d(f10));
    }

    public AbstractC2530d0 G() {
        AbstractC2530d0 abstractC2530d0S = S(l.LONG);
        if (abstractC2530d0S == null) {
            a(60);
        }
        return abstractC2530d0S;
    }

    public InterfaceC2931e H() {
        return q("Nothing");
    }

    public AbstractC2530d0 I() {
        AbstractC2530d0 abstractC2530d0R = H().r();
        if (abstractC2530d0R == null) {
            a(49);
        }
        return abstractC2530d0R;
    }

    public AbstractC2530d0 J() {
        AbstractC2530d0 abstractC2530d0B1 = i().Y0(true);
        if (abstractC2530d0B1 == null) {
            a(52);
        }
        return abstractC2530d0B1;
    }

    public AbstractC2530d0 K() {
        AbstractC2530d0 abstractC2530d0B1 = I().Y0(true);
        if (abstractC2530d0B1 == null) {
            a(50);
        }
        return abstractC2530d0B1;
    }

    public InterfaceC2931e L() {
        return q("Number");
    }

    public AbstractC2530d0 M() {
        AbstractC2530d0 abstractC2530d0R = L().r();
        if (abstractC2530d0R == null) {
            a(56);
        }
        return abstractC2530d0R;
    }

    protected p279tb.c N() {
        tb.c.b bVar = tb.c.b.f43295a;
        if (bVar == null) {
            a(4);
        }
        return bVar;
    }

    public AbstractC2530d0 P(l lVar) {
        if (lVar == null) {
            a(73);
        }
        AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) ((e) this.f40795c.invoke()).f40804a.get(lVar);
        if (abstractC2530d0 == null) {
            a(74);
        }
        return abstractC2530d0;
    }

    public AbstractC2530d0 S(l lVar) {
        if (lVar == null) {
            a(54);
        }
        AbstractC2530d0 abstractC2530d0R = R(lVar).r();
        if (abstractC2530d0R == null) {
            a(55);
        }
        return abstractC2530d0R;
    }

    public AbstractC2530d0 U() {
        AbstractC2530d0 abstractC2530d0S = S(l.SHORT);
        if (abstractC2530d0S == null) {
            a(58);
        }
        return abstractC2530d0S;
    }

    protected n V() {
        n nVar = this.f40798f;
        if (nVar == null) {
            a(6);
        }
        return nVar;
    }

    public InterfaceC2931e W() {
        return q("String");
    }

    public AbstractC2530d0 X() {
        AbstractC2530d0 abstractC2530d0R = W().r();
        if (abstractC2530d0R == null) {
            a(66);
        }
        return abstractC2530d0R;
    }

    public InterfaceC2931e Y(int i10) {
        InterfaceC2931e interfaceC2931eP = p(o.f40867s.b(f.l(o.d(i10))));
        if (interfaceC2931eP == null) {
            a(18);
        }
        return interfaceC2931eP;
    }

    public InterfaceC2931e Z() {
        return q("Unit");
    }

    public AbstractC2530d0 a0() {
        AbstractC2530d0 abstractC2530d0R = Z().r();
        if (abstractC2530d0R == null) {
            a(65);
        }
        return abstractC2530d0R;
    }

    protected void f(boolean z10) {
        F f10 = new F(f40792g, this.f40798f, this, null);
        this.f40793a = f10;
        f10.V0(p209ob.b.f40784a.c().a(this.f40798f, this.f40793a, w(), N(), g(), z10));
        F f11 = this.f40793a;
        f11.d1(f11);
    }

    protected p279tb.a g() {
        p279tb.a.C0586a c0586a = p279tb.a.C0586a.f43293a;
        if (c0586a == null) {
            a(3);
        }
        return c0586a;
    }

    public InterfaceC2931e h() {
        return q("Any");
    }

    public AbstractC2530d0 i() {
        AbstractC2530d0 abstractC2530d0R = h().r();
        if (abstractC2530d0R == null) {
            a(51);
        }
        return abstractC2530d0R;
    }

    public InterfaceC2931e j() {
        return q("Array");
    }

    public S k(S s10) {
        if (s10 == null) {
            a(68);
        }
        S sL = l(s10);
        if (sL != null) {
            return sL;
        }
        throw new IllegalStateException("not array: " + s10);
    }

    public S l(S s10) {
        S sB;
        if (s10 == null) {
            a(70);
        }
        if (d0(s10)) {
            if (s10.S0().size() != 1) {
                return null;
            }
            return ((B0) s10.S0().get(0)).getType();
        }
        S sN = J0.n(s10);
        S s11 = (S) ((e) this.f40795c.invoke()).f40806c.get(sN);
        if (s11 != null) {
            return s11;
        }
        H h10 = Ub.i.h(sN);
        if (h10 == null || (sB = B(sN, h10)) == null) {
            return null;
        }
        return sB;
    }

    public AbstractC2530d0 m(N0 n10, S s10) {
        if (n10 == null) {
            a(82);
        }
        if (s10 == null) {
            a(83);
        }
        AbstractC2530d0 abstractC2530d0N = n(n10, s10, h.f43060m.b());
        if (abstractC2530d0N == null) {
            a(84);
        }
        return abstractC2530d0N;
    }

    public AbstractC2530d0 n(N0 n10, S s10, h hVar) {
        if (n10 == null) {
            a(78);
        }
        if (s10 == null) {
            a(79);
        }
        if (hVar == null) {
            a(80);
        }
        AbstractC2530d0 abstractC2530d0H = V.h(s0.b(hVar), j(), Collections.singletonList(new D0(n10, s10)));
        if (abstractC2530d0H == null) {
            a(81);
        }
        return abstractC2530d0H;
    }

    public AbstractC2530d0 o() {
        AbstractC2530d0 abstractC2530d0S = S(l.BOOLEAN);
        if (abstractC2530d0S == null) {
            a(64);
        }
        return abstractC2530d0S;
    }

    public InterfaceC2931e p(Qb.c cVar) {
        if (cVar == null) {
            a(12);
        }
        InterfaceC2931e interfaceC2931eD = AbstractC2944s.d(s(), cVar, p363zb.d.FROM_BUILTINS);
        if (interfaceC2931eD == null) {
            a(13);
        }
        return interfaceC2931eD;
    }

    public F s() {
        if (this.f40793a == null) {
            this.f40793a = (F) this.f40794b.invoke();
        }
        F f10 = this.f40793a;
        if (f10 == null) {
            a(7);
        }
        return f10;
    }

    public k t() {
        k kVarQ = s().G(o.f40839A).q();
        if (kVarQ == null) {
            a(11);
        }
        return kVarQ;
    }

    public AbstractC2530d0 u() {
        AbstractC2530d0 abstractC2530d0S = S(l.BYTE);
        if (abstractC2530d0S == null) {
            a(57);
        }
        return abstractC2530d0S;
    }

    public AbstractC2530d0 v() {
        AbstractC2530d0 abstractC2530d0S = S(l.CHAR);
        if (abstractC2530d0S == null) {
            a(63);
        }
        return abstractC2530d0S;
    }

    protected Iterable w() {
        List listSingletonList = Collections.singletonList(new p223pb.a(this.f40798f, s()));
        if (listSingletonList == null) {
            a(5);
        }
        return listSingletonList;
    }

    public InterfaceC2931e x() {
        InterfaceC2931e interfaceC2931eP = p(o.a.f40920X);
        if (interfaceC2931eP == null) {
            a(35);
        }
        return interfaceC2931eP;
    }

    public InterfaceC2931e y() {
        return q("Comparable");
    }

    public AbstractC2530d0 z() {
        AbstractC2530d0 abstractC2530d0J = J();
        if (abstractC2530d0J == null) {
            a(53);
        }
        return abstractC2530d0J;
    }
}
