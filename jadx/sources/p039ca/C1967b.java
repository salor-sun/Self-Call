package p039ca;

import L9.c;
import Ma.j;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.b;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p012ab.a;
import p125ib.n;

/* JADX INFO: renamed from: ca.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1967b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f27869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f27870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f27871c;

    public C1967b(n nVar, a0 a0Var) {
        p026bb.n.g(nVar, "kType");
        this.f27869a = nVar;
        this.f27870b = a0Var;
        this.f27871c = j.b(new a() { // from class: ca.a
            @Override // p012ab.a
            public final Object invoke() {
                return C1967b.d(this.f27868q);
            }
        });
    }

    public static /* synthetic */ Object c(C1967b c1967b, Object obj, c cVar, boolean z10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            cVar = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return c1967b.b(obj, cVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b d(C1967b c1967b) {
        b bVarA;
        a0 a0Var = c1967b.f27870b;
        return (a0Var == null || (bVarA = a0Var.a(c1967b.f27869a)) == null) ? d0.f27875a.a(c1967b.f27869a) : bVarA;
    }

    private final b e() {
        return (b) this.f27871c.getValue();
    }

    public final Object b(Object obj, c cVar, boolean z10) {
        return (z10 || !e().b() || (obj instanceof Dynamic)) ? e().a(obj, cVar, z10) : obj;
    }

    public final ExpectedType f() {
        return e().c();
    }

    public final n g() {
        return this.f27869a;
    }

    public /* synthetic */ C1967b(n nVar, a0 a0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, (i10 & 2) != 0 ? null : a0Var);
    }
}
