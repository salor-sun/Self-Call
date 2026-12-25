package p251rb;

import Yb.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p026bb.x;
import p112hc.i;
import p112hc.m;
import p112hc.n;
import p125ib.k;
import p126ic.v0;
import p140jc.g;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2931e f42536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f42537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f42538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f42539d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ k[] f42535f = {E.j(new x(f0.class, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f42534e = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f0 a(InterfaceC2931e interfaceC2931e, n nVar, g gVar, Function1 function1) {
            p026bb.n.g(interfaceC2931e, "classDescriptor");
            p026bb.n.g(nVar, "storageManager");
            p026bb.n.g(gVar, "kotlinTypeRefinerForOwnerModule");
            p026bb.n.g(function1, "scopeFactory");
            return new f0(interfaceC2931e, nVar, function1, gVar, null);
        }

        private a() {
        }
    }

    public /* synthetic */ f0(InterfaceC2931e interfaceC2931e, n nVar, Function1 function1, g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2931e, nVar, function1, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p027bc.k d(f0 f0Var, g gVar) {
        return (p027bc.k) f0Var.f42537b.c(gVar);
    }

    private final p027bc.k e() {
        return (p027bc.k) m.a(this.f42539d, this, f42535f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p027bc.k f(f0 f0Var) {
        return (p027bc.k) f0Var.f42537b.c(f0Var.f42538c);
    }

    public final p027bc.k c(g gVar) {
        p026bb.n.g(gVar, "kotlinTypeRefiner");
        if (!gVar.d(e.s(this.f42536a))) {
            return e();
        }
        v0 v0VarN = this.f42536a.n();
        p026bb.n.f(v0VarN, "getTypeConstructor(...)");
        return !gVar.e(v0VarN) ? e() : gVar.c(this.f42536a, new e0(this, gVar));
    }

    private f0(InterfaceC2931e interfaceC2931e, n nVar, Function1 function1, g gVar) {
        this.f42536a = interfaceC2931e;
        this.f42537b = function1;
        this.f42538c = gVar;
        this.f42539d = nVar.c(new d0(this));
    }
}
