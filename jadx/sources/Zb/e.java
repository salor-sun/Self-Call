package Zb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p209ob.l;

/* JADX INFO: loaded from: classes2.dex */
public enum e {
    BOOLEAN(l.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(l.CHAR, "char", "C", "java.lang.Character"),
    BYTE(l.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(l.SHORT, "short", "S", "java.lang.Short"),
    INT(l.INT, "int", "I", "java.lang.Integer"),
    FLOAT(l.FLOAT, "float", "F", "java.lang.Float"),
    LONG(l.LONG, "long", "J", "java.lang.Long"),
    DOUBLE(l.DOUBLE, "double", "D", "java.lang.Double");


    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final Map f19677C = new HashMap();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final Map f19678D = new EnumMap(l.class);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Map f19679E = new HashMap();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Set f19680F = new HashSet();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final Map f19681G = new HashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l f19689q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f19690r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f19691s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Qb.c f19692t;

    static {
        for (e eVar : values()) {
            f19677C.put(eVar.j(), eVar);
            f19678D.put(eVar.l(), eVar);
            f19679E.put(eVar.h(), eVar);
            String strReplace = eVar.f19692t.a().replace('.', '/');
            f19680F.add(strReplace);
            f19681G.put(strReplace, "(" + eVar.f19691s + ")L" + strReplace + ";");
        }
    }

    e(l lVar, String str, String str2, String str3) {
        if (lVar == null) {
            a(8);
        }
        if (str == null) {
            a(9);
        }
        if (str2 == null) {
            a(10);
        }
        if (str3 == null) {
            a(11);
        }
        this.f19689q = lVar;
        this.f19690r = str;
        this.f19691s = str2;
        this.f19692t = new Qb.c(str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                case 13:
                case 14:
                case 15:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                case 13:
                case 14:
                case 15:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "methodDescriptor";
                break;
            case 3:
            case 9:
                objArr[0] = "name";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case 5:
                objArr[0] = "type";
                break;
            case 7:
            case 10:
                objArr[0] = "desc";
                break;
            case 8:
                objArr[0] = "primitiveType";
                break;
            case 11:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 13:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 14:
                    objArr[1] = "getDesc";
                    break;
                case 15:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "isBoxingMethodDescriptor";
                break;
            case 3:
            case 5:
                objArr[2] = "get";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "getByDesc";
                break;
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static e f(String str) {
        if (str == null) {
            a(3);
        }
        e eVar = (e) f19677C.get(str);
        if (eVar != null) {
            return eVar;
        }
        throw new AssertionError("Non-primitive type name passed: " + str);
    }

    public static e g(l lVar) {
        if (lVar == null) {
            a(5);
        }
        e eVar = (e) f19678D.get(lVar);
        if (eVar == null) {
            a(6);
        }
        return eVar;
    }

    public String h() {
        String str = this.f19691s;
        if (str == null) {
            a(14);
        }
        return str;
    }

    public String j() {
        String str = this.f19690r;
        if (str == null) {
            a(13);
        }
        return str;
    }

    public l l() {
        l lVar = this.f19689q;
        if (lVar == null) {
            a(12);
        }
        return lVar;
    }

    public Qb.c m() {
        Qb.c cVar = this.f19692t;
        if (cVar == null) {
            a(15);
        }
        return cVar;
    }
}
