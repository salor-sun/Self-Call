package W9;

import X9.g;
import expo.modules.kotlin.views.r;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c f18228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f18229l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map f18230m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f18231n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Function2 f18232o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f18233p;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a(c cVar, a0 a0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        a0 a0VarC;
        cVar = (i10 & 1) != 0 ? null : cVar;
        this(cVar, (i10 & 2) != 0 ? (cVar == null || (a0VarC = cVar.c()) == null) ? null : expo.modules.kotlin.types.c.b(a0VarC) : a0Var);
    }

    public final void A(r rVar) {
        n.g(rVar, "definition");
        if (rVar.d() != null) {
            if (this.f18230m.containsKey(rVar.d())) {
                throw new IllegalArgumentException(("The module definition defines more than one view with name " + rVar.d() + ".").toString());
            }
            this.f18230m.put(rVar.d(), rVar);
        }
        if (this.f18230m.containsKey("DEFAULT_MODULE_VIEW")) {
            return;
        }
        this.f18230m.put("DEFAULT_MODULE_VIEW", rVar);
    }

    public final void u(String str) {
        n.g(str, "name");
        this.f18229l = str;
    }

    public final void v(Function2 function2) {
        n.g(function2, "body");
        this.f18232o = function2;
    }

    public final e w() {
        String simpleName = this.f18229l;
        if (simpleName == null) {
            c cVar = this.f18228k;
            simpleName = cVar != null ? cVar.getClass().getSimpleName() : null;
        }
        String str = simpleName;
        if (str != null) {
            return new e(str, m(), this.f18230m, this.f18231n, this.f18232o, this.f18233p);
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final List x() {
        return this.f18233p;
    }

    public final Map y() {
        return this.f18231n;
    }

    public final c z() {
        return this.f18228k;
    }

    public a(c cVar, a0 a0Var) {
        super(a0Var);
        this.f18228k = cVar;
        this.f18230m = new LinkedHashMap();
        this.f18231n = new LinkedHashMap();
        this.f18233p = new ArrayList();
    }
}
