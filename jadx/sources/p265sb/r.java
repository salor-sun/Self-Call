package p265sb;

import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum r {
    CLASS("class", false, 2, null),
    ANNOTATION_CLASS("annotation class", false, 2, null),
    TYPE_PARAMETER("type parameter", false),
    PROPERTY("property", false, 2, null),
    FIELD("field", false, 2, null),
    LOCAL_VARIABLE("local variable", false, 2, null),
    VALUE_PARAMETER("value parameter", false, 2, null),
    CONSTRUCTOR("constructor", false, 2, null),
    FUNCTION("function", false, 2, null),
    PROPERTY_GETTER("getter", false, 2, null),
    PROPERTY_SETTER("setter", false, 2, null),
    TYPE("type usage", false),
    EXPRESSION("expression", false),
    FILE("file", false),
    TYPEALIAS("typealias", false),
    TYPE_PROJECTION("type projection", false),
    STAR_PROJECTION("star projection", false),
    PROPERTY_PARAMETER("property constructor parameter", false),
    CLASS_ONLY("class", false),
    OBJECT("object", false),
    STANDALONE_OBJECT("standalone object", false),
    COMPANION_OBJECT("companion object", false),
    INTERFACE("interface", false),
    ENUM_CLASS("enum class", false),
    ENUM_ENTRY("enum entry", false),
    LOCAL_CLASS("local class", false),
    LOCAL_FUNCTION("local function", false),
    MEMBER_FUNCTION("member function", false),
    TOP_LEVEL_FUNCTION("top level function", false),
    MEMBER_PROPERTY("member property", false),
    MEMBER_PROPERTY_WITH_BACKING_FIELD("member property with backing field", false),
    MEMBER_PROPERTY_WITH_DELEGATE("member property with delegate", false),
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("member property without backing field or delegate", false),
    TOP_LEVEL_PROPERTY("top level property", false),
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD("top level property with backing field", false),
    TOP_LEVEL_PROPERTY_WITH_DELEGATE("top level property with delegate", false),
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("top level property without backing field or delegate", false),
    BACKING_FIELD("backing field", false, 2, null),
    INITIALIZER("initializer", false),
    DESTRUCTURING_DECLARATION("destructuring declaration", false),
    LAMBDA_EXPRESSION("lambda expression", false),
    ANONYMOUS_FUNCTION("anonymous function", false),
    OBJECT_LITERAL("object literal", false);


    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final List f43081A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final List f43083B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final List f43085C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final List f43086D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final List f43087E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final List f43088F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final List f43089G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final List f43090H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final Map f43091I;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Set f43131u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Set f43133v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final List f43135w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List f43137x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List f43139y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final List f43141z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f43143q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f43144r;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f43084B0 = Ta.a.a(a());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f43127s = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final HashMap f43129t = new HashMap();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        for (r rVar : f()) {
            f43129t.put(rVar.name(), rVar);
        }
        EnumEntries enumEntriesF = f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : enumEntriesF) {
            if (((r) obj).f43144r) {
                arrayList.add(obj);
            }
        }
        f43131u = AbstractC1199u.Y0(arrayList);
        f43133v = AbstractC1199u.Y0(f());
        r rVar2 = ANNOTATION_CLASS;
        r rVar3 = CLASS;
        f43135w = AbstractC1199u.o(rVar2, rVar3);
        f43137x = AbstractC1199u.o(LOCAL_CLASS, rVar3);
        f43139y = AbstractC1199u.o(CLASS_ONLY, rVar3);
        r rVar4 = COMPANION_OBJECT;
        r rVar5 = OBJECT;
        f43141z = AbstractC1199u.o(rVar4, rVar5, rVar3);
        f43081A = AbstractC1199u.o(STANDALONE_OBJECT, rVar5, rVar3);
        f43083B = AbstractC1199u.o(INTERFACE, rVar3);
        f43085C = AbstractC1199u.o(ENUM_CLASS, rVar3);
        r rVar6 = ENUM_ENTRY;
        r rVar7 = PROPERTY;
        r rVar8 = FIELD;
        f43086D = AbstractC1199u.o(rVar6, rVar7, rVar8);
        r rVar9 = PROPERTY_SETTER;
        f43087E = AbstractC1199u.e(rVar9);
        r rVar10 = PROPERTY_GETTER;
        f43088F = AbstractC1199u.e(rVar10);
        f43089G = AbstractC1199u.e(FUNCTION);
        r rVar11 = FILE;
        f43090H = AbstractC1199u.e(rVar11);
        e eVar = e.CONSTRUCTOR_PARAMETER;
        r rVar12 = VALUE_PARAMETER;
        f43091I = O.l(v.a(eVar, rVar12), v.a(e.FIELD, rVar8), v.a(e.PROPERTY, rVar7), v.a(e.FILE, rVar11), v.a(e.PROPERTY_GETTER, rVar10), v.a(e.PROPERTY_SETTER, rVar9), v.a(e.RECEIVER, rVar12), v.a(e.SETTER_PARAMETER, rVar12), v.a(e.PROPERTY_DELEGATE_FIELD, rVar8));
    }

    r(String str, boolean z10) {
        this.f43143q = str;
        this.f43144r = z10;
    }

    public static EnumEntries f() {
        return f43084B0;
    }

    /* synthetic */ r(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }
}
