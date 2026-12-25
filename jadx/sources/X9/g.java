package X9;

import L9.s;
import Ma.D;
import Na.AbstractC1193n;
import Na.O;
import com.facebook.react.bridge.BaseJavaModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f18641a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private S9.g f18643c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p012ab.a f18642b = new p012ab.a() { // from class: X9.f
        @Override // p012ab.a
        public final Object invoke() {
            return g.t();
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f18644d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map f18645e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f18646f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f18647g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map f18648h = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f18649i = new LinkedHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f18650j = new ArrayList();

    public static final class a implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ d.EnumC0271d f18652r;

        public a(d.EnumC0271d enumC0271d) {
            this.f18652r = enumC0271d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) {
            p026bb.n.g(objArr, "<unused var>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            String str = (String) sVar;
            Iterator it = g.this.f18650j.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a(this.f18652r, str);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f18653q = new b();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class c implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ d.EnumC0271d f18655r;

        public c(d.EnumC0271d enumC0271d) {
            this.f18655r = enumC0271d;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            String str = (String) objArr[0];
            Iterator it = g.this.f18650j.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a(this.f18655r, str);
            }
            return D.f10906a;
        }
    }

    public g(a0 a0Var) {
        this.f18641a = a0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f(Pair[] pairArr) {
        return O.u(pairArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map t() {
        return O.i();
    }

    public final U9.b c(String str) {
        p026bb.n.g(str, "name");
        U9.b bVar = new U9.b(str, this.f18641a);
        this.f18647g.put(str, bVar);
        return bVar;
    }

    public final void d(p012ab.a aVar) {
        p026bb.n.g(aVar, "legacyConstantsProvider");
        this.f18642b = aVar;
    }

    public final void e(final Pair... pairArr) {
        p026bb.n.g(pairArr, "constants");
        this.f18642b = new p012ab.a() { // from class: X9.e
            @Override // p012ab.a
            public final Object invoke() {
                return g.f(pairArr);
            }
        };
    }

    public final void g(String... strArr) {
        p026bb.n.g(strArr, "events");
        this.f18643c = new S9.g((String[]) AbstractC1193n.e(strArr).toArray(new String[0]));
    }

    public final void h(p012ab.a aVar) {
        p026bb.n.g(aVar, "body");
        this.f18650j.add(new d(d.EnumC0271d.StartObserving, d.a.f18633a, aVar));
    }

    public final void i(String str, p012ab.a aVar) {
        p026bb.n.g(str, "eventName");
        p026bb.n.g(aVar, "body");
        this.f18650j.add(new d(d.EnumC0271d.StartObserving, new d.c(str), aVar));
    }

    public final void j(p012ab.a aVar) {
        p026bb.n.g(aVar, "body");
        this.f18650j.add(new d(d.EnumC0271d.StopObserving, d.a.f18633a, aVar));
    }

    public final void k(String str, p012ab.a aVar) {
        p026bb.n.g(str, "eventName");
        p026bb.n.g(aVar, "body");
        this.f18650j.add(new d(d.EnumC0271d.StopObserving, new d.c(str), aVar));
    }

    public final i m() {
        U9.a nVar;
        U9.a fVar;
        for (d.EnumC0271d enumC0271d : d.EnumC0271d.f()) {
            if (!this.f18646f.containsKey(enumC0271d.g())) {
                String strG = enumC0271d.g();
                if (p026bb.n.c(String.class, s.class)) {
                    fVar = new U9.f(strG, new C1967b[0], new a(enumC0271d));
                } else {
                    a0 a0VarP = p();
                    C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(String.class), Boolean.FALSE));
                    if (c1967b == null) {
                        c1967b = new C1967b(new P(E.b(String.class), false, b.f18653q), a0VarP);
                    }
                    C1967b[] c1967bArr = {c1967b};
                    c cVar = new c(enumC0271d);
                    if (p026bb.n.c(D.class, Integer.TYPE)) {
                        nVar = new U9.l(strG, c1967bArr, cVar);
                    } else if (p026bb.n.c(D.class, Boolean.TYPE)) {
                        nVar = new U9.h(strG, c1967bArr, cVar);
                    } else if (p026bb.n.c(D.class, Double.TYPE)) {
                        nVar = new U9.i(strG, c1967bArr, cVar);
                    } else if (p026bb.n.c(D.class, Float.TYPE)) {
                        nVar = new U9.j(strG, c1967bArr, cVar);
                    } else {
                        nVar = p026bb.n.c(D.class, String.class) ? new U9.n(strG, c1967bArr, cVar) : new U9.s(strG, c1967bArr, cVar);
                    }
                    fVar = nVar;
                }
                n().put(strG, fVar);
            }
        }
        Map map = this.f18646f;
        Map map2 = this.f18647g;
        LinkedHashMap linkedHashMap = new LinkedHashMap(O.e(map2.size()));
        for (Map.Entry entry : map2.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((U9.b) entry.getValue()).a());
        }
        Map mapW = O.w(O.o(map, linkedHashMap));
        p012ab.a aVar = this.f18642b;
        Map map3 = this.f18644d;
        Map map4 = this.f18645e;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(O.e(map4.size()));
        Iterator it = map4.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            entry2.getKey();
            android.support.v4.media.session.b.a(entry2.getValue());
            throw null;
        }
        Map mapO = O.o(map3, linkedHashMap2);
        S9.g gVar = this.f18643c;
        Map map5 = this.f18648h;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(O.e(map5.size()));
        for (Map.Entry entry3 : map5.entrySet()) {
            linkedHashMap3.put(entry3.getKey(), ((m) entry3.getValue()).a());
        }
        Map map6 = this.f18649i;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(O.e(map6.size()));
        for (Map.Entry entry4 : map6.entrySet()) {
            linkedHashMap4.put(entry4.getKey(), ((X9.c) entry4.getValue()).a());
        }
        return new i(aVar, mapO, mapW, gVar, linkedHashMap3, linkedHashMap4);
    }

    public final Map n() {
        return this.f18646f;
    }

    public final Map o() {
        return this.f18649i;
    }

    public final a0 p() {
        return this.f18641a;
    }

    public final S9.g q() {
        return this.f18643c;
    }

    public final Map r() {
        return this.f18648h;
    }

    public final Map s() {
        return this.f18644d;
    }
}
