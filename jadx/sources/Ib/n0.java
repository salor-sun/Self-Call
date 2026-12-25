package Ib;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f7704a = new LinkedHashMap();

    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0 f7706b;

        /* JADX INFO: renamed from: Ib.n0$a$a, reason: collision with other inner class name */
        public final class C0112a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f7707a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f7708b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final List f7709c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Pair f7710d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ a f7711e;

            public C0112a(a aVar, String str, String str2) {
                p026bb.n.g(str, "functionName");
                this.f7711e = aVar;
                this.f7707a = str;
                this.f7708b = str2;
                this.f7709c = new ArrayList();
                this.f7710d = Ma.v.a("V", null);
            }

            public final Pair a() {
                Jb.F f10 = Jb.F.f7918a;
                String strC = this.f7711e.c();
                String str = this.f7707a;
                List list = this.f7709c;
                ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).c());
                }
                String strM = f10.m(strC, f10.k(str, arrayList, (String) this.f7710d.c()));
                r0 r0Var = (r0) this.f7710d.d();
                List list2 = this.f7709c;
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((r0) ((Pair) it2.next()).d());
                }
                return Ma.v.a(strM, new g0(r0Var, arrayList2, this.f7708b));
            }

            public final void b(String str, C0936h... c0936hArr) {
                r0 r0Var;
                p026bb.n.g(str, "type");
                p026bb.n.g(c0936hArr, "qualifiers");
                List list = this.f7709c;
                if (c0936hArr.length == 0) {
                    r0Var = null;
                } else {
                    Iterable<Na.K> iterableW0 = AbstractC1193n.W0(c0936hArr);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(iterableW0, 10)), 16));
                    for (Na.K k10 : iterableW0) {
                        linkedHashMap.put(Integer.valueOf(k10.c()), (C0936h) k10.d());
                    }
                    r0Var = new r0(linkedHashMap);
                }
                list.add(Ma.v.a(str, r0Var));
            }

            public final void c(Zb.e eVar) {
                p026bb.n.g(eVar, "type");
                String strH = eVar.h();
                p026bb.n.f(strH, "getDesc(...)");
                this.f7710d = Ma.v.a(strH, null);
            }

            public final void d(String str, C0936h... c0936hArr) {
                p026bb.n.g(str, "type");
                p026bb.n.g(c0936hArr, "qualifiers");
                Iterable<Na.K> iterableW0 = AbstractC1193n.W0(c0936hArr);
                LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(iterableW0, 10)), 16));
                for (Na.K k10 : iterableW0) {
                    linkedHashMap.put(Integer.valueOf(k10.c()), (C0936h) k10.d());
                }
                this.f7710d = Ma.v.a(str, new r0(linkedHashMap));
            }
        }

        public a(n0 n0Var, String str) {
            p026bb.n.g(str, "className");
            this.f7706b = n0Var;
            this.f7705a = str;
        }

        public static /* synthetic */ void b(a aVar, String str, String str2, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            aVar.a(str, str2, function1);
        }

        public final void a(String str, String str2, Function1 function1) {
            p026bb.n.g(str, "name");
            p026bb.n.g(function1, "block");
            Map map = this.f7706b.f7704a;
            C0112a c0112a = new C0112a(this, str, str2);
            function1.c(c0112a);
            Pair pairA = c0112a.a();
            map.put(pairA.c(), pairA.d());
        }

        public final String c() {
            return this.f7705a;
        }
    }

    public final Map b() {
        return this.f7704a;
    }
}
