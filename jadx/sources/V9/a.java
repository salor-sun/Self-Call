package V9;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.types.ValueOrUndefined;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p025ba.j;
import p026bb.E;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'u' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final a f17973A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final a f17974B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final a f17975C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final a f17976D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final a f17977E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final a f17978F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final a f17979G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final a f17980H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final a f17981I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final a f17982J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final a f17983K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final a f17984L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final a f17985M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final a f17986N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final a f17987O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final /* synthetic */ a[] f17988P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f17989Q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f17990s = new a("NONE", 0, E.b(Void.class), 0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f17991t = new a("DOUBLE", 1, E.b(Double.TYPE), 0, 2, null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f17992u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f17993v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f17994w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f17995x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f17996y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f17997z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p125ib.d f17998q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f17999r;

    static {
        Class cls = Integer.TYPE;
        f17992u = new a("INT", 2, E.b(cls), 0, 2, null);
        f17993v = new a("LONG", 3, E.b(Long.TYPE), 0, 2, null);
        f17994w = new a("FLOAT", 4, E.b(Float.TYPE), 0, 2, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        f17995x = new a("BOOLEAN", 5, E.b(Boolean.TYPE), 0, 2, defaultConstructorMarker);
        f17996y = new a("STRING", 6, E.b(String.class), 0, 2, null);
        f17997z = new a("JS_OBJECT", 7, E.b(JavaScriptObject.class), 0, 2, null);
        f17973A = new a("JS_VALUE", 8, E.b(JavaScriptValue.class), 0, 2, null);
        f17974B = new a("READABLE_ARRAY", 9, E.b(ReadableArray.class), 0, 2, null);
        f17975C = new a("READABLE_MAP", 10, E.b(ReadableMap.class), 0, 2, null);
        f17976D = new a("UINT8_TYPED_ARRAY", 11, E.b(byte[].class), 0, 2, null);
        f17977E = new a("TYPED_ARRAY", 12, E.b(j.class), 0, 2, null);
        f17978F = new a("PRIMITIVE_ARRAY", 13, E.b(Object[].class), 0, 2, defaultConstructorMarker);
        f17979G = new a("ARRAY", 14, E.b(Object[].class), 0, 2, null);
        f17980H = new a("LIST", 15, E.b(List.class), 0, 2, null);
        f17981I = new a("MAP", 16, E.b(Map.class), 0, 2, null);
        f17982J = new a("VIEW_TAG", 17, E.b(cls), 0, 2, null);
        f17983K = new a("SHARED_OBJECT_ID", 18, E.b(cls), 0, 2, null);
        f17984L = new a("JS_FUNCTION", 19, E.b(JavaScriptFunction.class), 0, 2, null);
        f17985M = new a("ANY", 20, E.b(Object.class), 0, 2, null);
        f17986N = new a("NULLABLE", 21, E.b(Object.class), 0, 2, null);
        f17987O = new a("VALUE_OR_UNDEFINED", 22, E.b(ValueOrUndefined.class), 0, 2, null);
        a[] aVarArrA = a();
        f17988P = aVarArrA;
        f17989Q = Ta.a.a(aVarArrA);
    }

    private a(String str, int i10, p125ib.d dVar, int i11) {
        super(str, i10);
        this.f17998q = dVar;
        this.f17999r = i11;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{f17990s, f17991t, f17992u, f17993v, f17994w, f17995x, f17996y, f17997z, f17973A, f17974B, f17975C, f17976D, f17977E, f17978F, f17979G, f17980H, f17981I, f17982J, f17983K, f17984L, f17985M, f17986N, f17987O};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f17988P.clone();
    }

    public final p125ib.d f() {
        return this.f17998q;
    }

    public final int g() {
        return this.f17999r;
    }

    /* synthetic */ a(String str, int i10, p125ib.d dVar, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, dVar, (i12 & 2) != 0 ? b.b() : i11);
    }
}
