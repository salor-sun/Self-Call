package p126ic;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p182mc.d;
import p182mc.i;
import p182mc.j;
import p182mc.r;
import p266sc.k;

/* JADX INFO: loaded from: classes2.dex */
public class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f37915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f37917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f37918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f37919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC2554q f37920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final r f37921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f37922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f37923i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayDeque f37924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set f37925k;

    public interface a {

        /* JADX INFO: renamed from: ic.u0$a$a, reason: collision with other inner class name */
        public static final class C0490a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f37926a;

            @Override // ic.u0.a
            public void a(p012ab.a aVar) {
                n.g(aVar, "block");
                if (this.f37926a) {
                    return;
                }
                this.f37926a = ((Boolean) aVar.invoke()).booleanValue();
            }

            public final boolean b() {
                return this.f37926a;
            }
        }

        void a(p012ab.a aVar);
    }

    public enum b {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f37931u = Ta.a.a(a());
    }

    public static abstract class c {

        public static abstract class a extends c {
            public a() {
                super(null);
            }
        }

        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f37932a = new b();

            private b() {
                super(null);
            }

            @Override // ic.u0.c
            public j a(u0 u0Var, i iVar) {
                n.g(u0Var, "state");
                n.g(iVar, "type");
                return u0Var.j().c0(iVar);
            }
        }

        /* JADX INFO: renamed from: ic.u0$c$c, reason: collision with other inner class name */
        public static final class C0491c extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0491c f37933a = new C0491c();

            private C0491c() {
                super(null);
            }

            @Override // ic.u0.c
            public /* bridge */ /* synthetic */ j a(u0 u0Var, i iVar) {
                return (j) b(u0Var, iVar);
            }

            public Void b(u0 u0Var, i iVar) {
                n.g(u0Var, "state");
                n.g(iVar, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        public static final class d extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f37934a = new d();

            private d() {
                super(null);
            }

            @Override // ic.u0.c
            public j a(u0 u0Var, i iVar) {
                n.g(u0Var, "state");
                n.g(iVar, "type");
                return u0Var.j().Y(iVar);
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract j a(u0 u0Var, i iVar);

        private c() {
        }
    }

    public u0(boolean z10, boolean z11, boolean z12, boolean z13, r rVar, AbstractC2554q abstractC2554q, r rVar2) {
        n.g(rVar, "typeSystemContext");
        n.g(abstractC2554q, "kotlinTypePreparator");
        n.g(rVar2, "kotlinTypeRefiner");
        this.f37915a = z10;
        this.f37916b = z11;
        this.f37917c = z12;
        this.f37918d = z13;
        this.f37919e = rVar;
        this.f37920f = abstractC2554q;
        this.f37921g = rVar2;
    }

    public static /* synthetic */ Boolean d(u0 u0Var, i iVar, i iVar2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return u0Var.c(iVar, iVar2, z10);
    }

    public Boolean c(i iVar, i iVar2, boolean z10) {
        n.g(iVar, "subType");
        n.g(iVar2, "superType");
        return null;
    }

    public final void e() {
        ArrayDeque arrayDeque = this.f37924j;
        n.d(arrayDeque);
        arrayDeque.clear();
        Set set = this.f37925k;
        n.d(set);
        set.clear();
        this.f37923i = false;
    }

    public boolean f(i iVar, i iVar2) {
        n.g(iVar, "subType");
        n.g(iVar2, "superType");
        return true;
    }

    public b g(j jVar, d dVar) {
        n.g(jVar, "subType");
        n.g(dVar, "superType");
        return b.CHECK_SUBTYPE_AND_LOWER;
    }

    public final ArrayDeque h() {
        return this.f37924j;
    }

    public final Set i() {
        return this.f37925k;
    }

    public final r j() {
        return this.f37919e;
    }

    public final void k() {
        this.f37923i = true;
        if (this.f37924j == null) {
            this.f37924j = new ArrayDeque(4);
        }
        if (this.f37925k == null) {
            this.f37925k = k.f43166s.a();
        }
    }

    public final boolean l(i iVar) {
        n.g(iVar, "type");
        return this.f37918d && this.f37919e.V(iVar);
    }

    public final boolean m() {
        return this.f37917c;
    }

    public final boolean n() {
        return this.f37915a;
    }

    public final boolean o() {
        return this.f37916b;
    }

    public final i p(i iVar) {
        n.g(iVar, "type");
        return this.f37920f.a(iVar);
    }

    public final i q(i iVar) {
        n.g(iVar, "type");
        return this.f37921g.a(iVar);
    }

    public boolean r(Function1 function1) {
        n.g(function1, "block");
        a.C0490a c0490a = new a.C0490a();
        function1.c(c0490a);
        return c0490a.b();
    }
}
