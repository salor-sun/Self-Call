package p126ic;

import p026bb.E;
import p026bb.x;
import p069eb.c;
import p125ib.k;
import p224pc.n;
import p265sb.h;

/* JADX INFO: renamed from: ic.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2556t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ k[] f37910a = {E.j(new x(AbstractC2556t.class, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;", 1))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f37911b;

    static {
        n nVarD = r0.f37907r.d(E.b(C2555s.class));
        p026bb.n.e(nVarD, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f37911b = nVarD;
    }

    public static final h a(r0 r0Var) {
        h hVarE;
        p026bb.n.g(r0Var, "<this>");
        C2555s c2555sB = b(r0Var);
        return (c2555sB == null || (hVarE = c2555sB.e()) == null) ? h.f43060m.b() : hVarE;
    }

    public static final C2555s b(r0 r0Var) {
        p026bb.n.g(r0Var, "<this>");
        return (C2555s) f37911b.a(r0Var, f37910a[0]);
    }
}
