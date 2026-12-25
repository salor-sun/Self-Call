package p126ic;

import Na.AbstractC1199u;
import Na.O;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w0 extends E0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f37936c = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: ic.w0$a$a, reason: collision with other inner class name */
        public static final class C0492a extends w0 {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f37937d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f37938e;

            C0492a(Map map, boolean z10) {
                this.f37937d = map;
                this.f37938e = z10;
            }

            @Override // p126ic.E0
            public boolean a() {
                return this.f37938e;
            }

            @Override // p126ic.E0
            public boolean f() {
                return this.f37937d.isEmpty();
            }

            @Override // p126ic.w0
            public B0 k(v0 v0Var) {
                n.g(v0Var, "key");
                return (B0) this.f37937d.get(v0Var);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ w0 e(a aVar, Map map, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.d(map, z10);
        }

        public final E0 a(S s10) {
            n.g(s10, "kotlinType");
            return b(s10.U0(), s10.S0());
        }

        public final E0 b(v0 v0Var, List list) {
            n.g(v0Var, "typeConstructor");
            n.g(list, "arguments");
            List listB = v0Var.b();
            n.f(listB, "getParameters(...)");
            m0 m0Var = (m0) AbstractC1199u.x0(listB);
            if (m0Var == null || !m0Var.W()) {
                return new M(listB, list);
            }
            List listB2 = v0Var.b();
            n.f(listB2, "getParameters(...)");
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB2, 10));
            Iterator it = listB2.iterator();
            while (it.hasNext()) {
                arrayList.add(((m0) it.next()).n());
            }
            return e(this, O.r(AbstractC1199u.c1(arrayList, list)), false, 2, null);
        }

        public final w0 c(Map map) {
            n.g(map, "map");
            return e(this, map, false, 2, null);
        }

        public final w0 d(Map map, boolean z10) {
            n.g(map, "map");
            return new C0492a(map, z10);
        }

        private a() {
        }
    }

    public static final E0 i(v0 v0Var, List list) {
        return f37936c.b(v0Var, list);
    }

    public static final w0 j(Map map) {
        return f37936c.c(map);
    }

    @Override // p126ic.E0
    public B0 e(S s10) {
        n.g(s10, "key");
        return k(s10.U0());
    }

    public abstract B0 k(v0 v0Var);
}
