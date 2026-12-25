package p154kc;

import Ta.a;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'F' uses external variables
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
public final class k {

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final k f38624D0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final k f38627F;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final k f38640L0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final k f38643N;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public static final k f38656T0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final k f38659V;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private static final /* synthetic */ k[] f38664X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f38666Y0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final k f38671d0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final k f38679l0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final k f38693v0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f38702q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f38703r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final k f38686s = new k("UNRESOLVED_TYPE", 0, "Unresolved type for %s", true);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k f38688t = new k("UNRESOLVED_TYPE_PARAMETER_TYPE", 1, "Unresolved type parameter type", true);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final k f38690u = new k("UNRESOLVED_CLASS_TYPE", 2, "Unresolved class %s", true);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final k f38692v = new k("UNRESOLVED_JAVA_CLASS", 3, "Unresolved java class %s", true);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final k f38694w = new k("UNRESOLVED_DECLARATION", 4, "Unresolved declaration %s", true);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final k f38696x = new k("UNRESOLVED_KCLASS_CONSTANT_VALUE", 5, "Unresolved type for %s (arrayDimensions=%s)", true);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final k f38698y = new k("UNRESOLVED_TYPE_ALIAS", 6, "Unresolved type alias %s", false, 2, null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final k f38700z = new k("RETURN_TYPE", 7, "Return type for %s cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final k f38617A = new k("RETURN_TYPE_FOR_FUNCTION", 8, "Return type for function cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final k f38619B = new k("RETURN_TYPE_FOR_PROPERTY", 9, "Return type for property %s cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final k f38621C = new k("RETURN_TYPE_FOR_CONSTRUCTOR", 10, "Return type for constructor %s cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final k f38623D = new k("IMPLICIT_RETURN_TYPE_FOR_FUNCTION", 11, "Implicit return type for function %s cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final k f38625E = new k("IMPLICIT_RETURN_TYPE_FOR_PROPERTY", 12, "Implicit return type for property %s cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final k f38629G = new k("ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT", 14, "%s() return type", false, 2, null);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final k f38631H = new k("RECURSIVE_TYPE", 15, "Recursive type", false, 2, null);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final k f38633I = new k("RECURSIVE_TYPE_ALIAS", 16, "Recursive type alias %s", false, 2, null);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final k f38635J = new k("RECURSIVE_ANNOTATION_TYPE", 17, "Recursive annotation's type", false, 2, null);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final k f38637K = new k("CYCLIC_UPPER_BOUNDS", 18, "Cyclic upper bounds", false, 2, null);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final k f38639L = new k("CYCLIC_SUPERTYPES", 19, "Cyclic supertypes", false, 2, null);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final k f38641M = new k("UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE", 20, "Cannot infer a lambda context receiver type", false, 2, null);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final k f38645O = new k("UNINFERRED_TYPE_VARIABLE", 22, "Cannot infer a type variable %s", false, 2, null);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final k f38647P = new k("RESOLUTION_ERROR_TYPE", 23, "Resolution error type (%s)", false, 2, null);

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final k f38649Q = new k("ERROR_EXPECTED_TYPE", 24, "Error expected type", false, 2, null);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final k f38651R = new k("ERROR_DATA_FLOW_TYPE", 25, "Error type for data flow", false, 2, null);

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final k f38653S = new k("ERROR_WHILE_RECONSTRUCTING_BARE_TYPE", 26, "Failed to reconstruct type %s", false, 2, null);

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final k f38655T = new k("UNABLE_TO_SUBSTITUTE_TYPE", 27, "Unable to substitute type (%s)", false, 2, null);

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final k f38657U = new k("DONT_CARE", 28, "Special DONT_CARE type", false, 2, null);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final k f38661W = new k("FUNCTION_PLACEHOLDER_TYPE", 30, "Function placeholder type (arguments: %s)", false, 2, null);

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final k f38663X = new k("TYPE_FOR_COMPILER_EXCEPTION", 31, "Error type for a compiler exception while analyzing %s", false, 2, null);

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final k f38665Y = new k("ERROR_FLEXIBLE_TYPE", 32, "Error java flexible type with id %s. (%s..%s)", false, 2, null);

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final k f38667Z = new k("ERROR_RAW_TYPE", 33, "Error raw type %s", false, 2, null);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final k f38668a0 = new k("TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS", 34, "Inconsistent type %s (parameters.size = %s, arguments.size = %s)", false, 2, null);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final k f38669b0 = new k("ILLEGAL_TYPE_RANGE_FOR_DYNAMIC", 35, "Illegal type range for dynamic type %s..%s", false, 2, null);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final k f38670c0 = new k("CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER", 36, "Unknown type parameter %s. Please try recompiling module containing \"%s\"", false, 2, null);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final k f38672e0 = new k("INCONSISTENT_SUSPEND_FUNCTION", 38, "Inconsistent suspend function type in metadata with constructor %s", false, 2, null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final k f38673f0 = new k("UNEXPECTED_FLEXIBLE_TYPE_ID", 39, "Unexpected id of a flexible type %s. (%s..%s)", false, 2, null);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final k f38674g0 = new k("UNKNOWN_TYPE", 40, "Unknown type", false, 2, null);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final k f38675h0 = new k("NO_TYPE_SPECIFIED", 41, "No type specified for %s", false, 2, null);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final k f38676i0 = new k("NO_TYPE_FOR_LOOP_RANGE", 42, "Loop range has no type", false, 2, null);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final k f38677j0 = new k("NO_TYPE_FOR_LOOP_PARAMETER", 43, "Loop parameter has no type", false, 2, null);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final k f38678k0 = new k("MISSED_TYPE_FOR_PARAMETER", 44, "Missed a type for a value parameter %s", false, 2, null);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final k f38680m0 = new k("PARSE_ERROR_ARGUMENT", 46, "Error type for parse error argument %s", false, 2, null);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final k f38681n0 = new k("STAR_PROJECTION_IN_CALL", 47, "Error type for star projection directly passing as a call type argument", false, 2, null);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final k f38682o0 = new k("PROHIBITED_DYNAMIC_TYPE", 48, "Dynamic type in a not allowed context", false, 2, null);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final k f38683p0 = new k("NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT", 49, "Not an annotation type %s in the annotation context", false, 2, null);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final k f38684q0 = new k("UNIT_RETURN_TYPE_FOR_INC_DEC", 50, "Unit type returned by inc or dec", false, 2, null);

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final k f38685r0 = new k("RETURN_NOT_ALLOWED", 51, "Return not allowed", false, 2, null);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final k f38687s0 = new k("UNRESOLVED_PARCEL_TYPE", 52, "Unresolved 'Parcel' type", true);

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final k f38689t0 = new k("KAPT_ERROR_TYPE", 53, "Kapt error type", false, 2, null);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final k f38691u0 = new k("SYNTHETIC_ELEMENT_ERROR_TYPE", 54, "Error type for synthetic element", false, 2, null);

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final k f38695w0 = new k("ERROR_EXPRESSION_TYPE", 56, "Error expression type", false, 2, null);

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final k f38697x0 = new k("ERROR_RECEIVER_TYPE", 57, "Error receiver type for %s", false, 2, null);

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final k f38699y0 = new k("ERROR_CONSTANT_VALUE", 58, "Error constant value %s", false, 2, null);

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final k f38701z0 = new k("EMPTY_CALLABLE_REFERENCE", 59, "Empty callable reference", false, 2, null);

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final k f38618A0 = new k("UNSUPPORTED_CALLABLE_REFERENCE_TYPE", 60, "Unsupported callable reference type %s", false, 2, null);

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final k f38620B0 = new k("TYPE_FOR_DELEGATION", 61, "Error delegation type for %s", false, 2, null);

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final k f38622C0 = new k("UNAVAILABLE_TYPE_FOR_DECLARATION", 62, "Type is unavailable for declaration %s", false, 2, null);

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final k f38626E0 = new k("ERROR_TYPE_PROJECTION", 64, "Error type projection", false, 2, null);

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final k f38628F0 = new k("ERROR_SUPER_TYPE", 65, "Error super type", false, 2, null);

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final k f38630G0 = new k("SUPER_TYPE_FOR_ERROR_TYPE", 66, "Supertype of error type %s", false, 2, null);

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final k f38632H0 = new k("ERROR_PROPERTY_TYPE", 67, "Error property type", false, 2, null);

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final k f38634I0 = new k("ERROR_CLASS", 68, "Error class", false, 2, null);

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final k f38636J0 = new k("TYPE_FOR_ERROR_TYPE_CONSTRUCTOR", 69, "Type for error type constructor (%s)", false, 2, null);

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static final k f38638K0 = new k("INTERSECTION_OF_ERROR_TYPES", 70, "Intersection of error types %s", false, 2, null);

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public static final k f38642M0 = new k("NOT_FOUND_UNSIGNED_TYPE", 72, "Unsigned type %s not found", false, 2, null);

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public static final k f38644N0 = new k("ERROR_ENUM_TYPE", 73, "Not found the corresponding enum class for given enum entry %s.%s", false, 2, null);

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final k f38646O0 = new k("NO_RECORDED_TYPE", 74, "Not found recorded type for %s", false, 2, null);

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public static final k f38648P0 = new k("NOT_FOUND_DESCRIPTOR_FOR_FUNCTION", 75, "Descriptor not found for function %s", false, 2, null);

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public static final k f38650Q0 = new k("NOT_FOUND_DESCRIPTOR_FOR_CLASS", 76, "Cannot build class type, descriptor not found for builder %s", false, 2, null);

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public static final k f38652R0 = new k("NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER", 77, "Cannot build type parameter type, descriptor not found for builder %s", false, 2, null);

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public static final k f38654S0 = new k("UNMAPPED_ANNOTATION_TARGET_TYPE", 78, "Type for unmapped Java annotation target to Kotlin one", false, 2, null);

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public static final k f38658U0 = new k("NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION", 80, "No fqName for annotation %s", false, 2, null);

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public static final k f38660V0 = new k("NOT_FOUND_FQNAME", 81, "No fqName for %s", false, 2, null);

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public static final k f38662W0 = new k("TYPE_FOR_GENERATED_ERROR_EXPRESSION", 82, "Type for generated error expression", false, 2, null);

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f38627F = new k("IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR", 13, "Implicit return type for property accessor %s cannot be resolved", false, 2, defaultConstructorMarker);
        f38643N = new k("UNINFERRED_LAMBDA_PARAMETER_TYPE", 21, "Cannot infer a lambda parameter type", false, 2, defaultConstructorMarker);
        f38659V = new k("STUB_TYPE", 29, "Stub type %s", false, 2, defaultConstructorMarker);
        f38671d0 = new k("CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME", 37, "Couldn't deserialize type parameter %s in %s", false, 2, defaultConstructorMarker);
        f38679l0 = new k("MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER", 45, "Missed a type argument for a type parameter %s", false, 2, defaultConstructorMarker);
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        f38693v0 = new k("AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE", 55, "Error type in ad hoc resolve for lighter classes", false, 2, defaultConstructorMarker2);
        f38624D0 = new k("ERROR_TYPE_PARAMETER", 63, "Error type parameter", false, 2, defaultConstructorMarker2);
        f38640L0 = new k("CANNOT_COMPUTE_ERASED_BOUND", 71, "Cannot compute erased upper bound of a type parameter %s", false, 2, defaultConstructorMarker2);
        f38656T0 = new k("UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT", 79, "Unknown type for an array element of a java annotation argument", false, 2, defaultConstructorMarker2);
        k[] kVarArrA = a();
        f38664X0 = kVarArrA;
        f38666Y0 = a.a(kVarArrA);
    }

    private k(String str, int i10, String str2, boolean z10) {
        super(str, i10);
        this.f38702q = str2;
        this.f38703r = z10;
    }

    private static final /* synthetic */ k[] a() {
        return new k[]{f38686s, f38688t, f38690u, f38692v, f38694w, f38696x, f38698y, f38700z, f38617A, f38619B, f38621C, f38623D, f38625E, f38627F, f38629G, f38631H, f38633I, f38635J, f38637K, f38639L, f38641M, f38643N, f38645O, f38647P, f38649Q, f38651R, f38653S, f38655T, f38657U, f38659V, f38661W, f38663X, f38665Y, f38667Z, f38668a0, f38669b0, f38670c0, f38671d0, f38672e0, f38673f0, f38674g0, f38675h0, f38676i0, f38677j0, f38678k0, f38679l0, f38680m0, f38681n0, f38682o0, f38683p0, f38684q0, f38685r0, f38687s0, f38689t0, f38691u0, f38693v0, f38695w0, f38697x0, f38699y0, f38701z0, f38618A0, f38620B0, f38622C0, f38624D0, f38626E0, f38628F0, f38630G0, f38632H0, f38634I0, f38636J0, f38638K0, f38640L0, f38642M0, f38644N0, f38646O0, f38648P0, f38650Q0, f38652R0, f38654S0, f38656T0, f38658U0, f38660V0, f38662W0};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f38664X0.clone();
    }

    public final String f() {
        return this.f38702q;
    }

    public final boolean g() {
        return this.f38703r;
    }

    /* synthetic */ k(String str, int i10, String str2, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, str2, (i11 & 2) != 0 ? false : z10);
    }
}
