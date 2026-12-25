package p124ia;

import Ma.D;
import Ma.v;
import Na.AbstractC1199u;
import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.B;
import com.facebook.react.uimanager.C2088a;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import expo.modules.kotlin.views.p;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.E;
import p026bb.n;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    public static final class a implements Function2 {
        public final void a(View view, Integer num) {
            n.g(view, "view");
            C2088a.o(view, num);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((View) obj, (Integer) obj2);
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: ia.b$b, reason: collision with other inner class name */
    public static final class C0489b implements o {
        public final void a(View view, int i10, Integer num) {
            n.g(view, "view");
            C2088a.q(view, p260s6.o.f42931q.a(i10), num);
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            a((View) obj, ((Number) obj2).intValue(), (Integer) obj3);
            return D.f10906a;
        }
    }

    public static final class c implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o f37732q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Object f37733r;

        public c(o oVar, Object obj) {
            this.f37732q = oVar;
            this.f37733r = obj;
        }

        public final void a(View view, Object obj) {
            n.g(view, "view");
            this.f37732q.r(view, this.f37733r, obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((View) obj, obj2);
            return D.f10906a;
        }
    }

    public static final class d implements o {
        public final void a(View view, int i10, Float f10) {
            n.g(view, "view");
            C2088a.r(view, (p260s6.d) p260s6.d.f().get(i10), f10 != null ? new A(f10.floatValue(), B.POINT) : null);
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            a((View) obj, ((Number) obj2).intValue(), (Float) obj3);
            return D.f10906a;
        }
    }

    public static final class e implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o f37734q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f37735r;

        public e(o oVar, int i10) {
            this.f37734q = oVar;
            this.f37735r = i10;
        }

        public final void a(View view, Object obj) {
            n.g(view, "view");
            this.f37734q.r(view, Integer.valueOf(this.f37735r), obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((View) obj, obj2);
            return D.f10906a;
        }
    }

    public static final class f implements Function2 {
        public final void a(View view, String str) {
            n.g(view, "view");
            C2088a.s(view, str != null ? p260s6.f.f42884q.a(str) : null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((View) obj, (String) obj2);
            return D.f10906a;
        }
    }

    public static final class g implements o {
        public final void a(View view, int i10, Float f10) {
            n.g(view, "view");
            C2088a.t(view, (p260s6.o) p260s6.o.f().get(i10), Float.valueOf(f10 != null ? f10.floatValue() : Float.NaN));
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            a((View) obj, ((Number) obj2).intValue(), (Float) obj3);
            return D.f10906a;
        }
    }

    public static final class h implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o f37736q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f37737r;

        public h(o oVar, int i10) {
            this.f37736q = oVar;
            this.f37737r = i10;
        }

        public final void a(View view, Object obj) {
            n.g(view, "view");
            this.f37736q.r(view, Integer.valueOf(this.f37737r), obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((View) obj, obj2);
            return D.f10906a;
        }
    }

    public static final class i implements Function2 {
        public final void a(View view, ReadableArray readableArray) {
            n.g(view, "view");
            if (readableArray == null) {
                C2088a.v(view, AbstractC1199u.l());
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                s6.g.a aVar = p260s6.g.f42890g;
                ReadableMap map = readableArray.getMap(i10);
                Context context = view.getContext();
                n.f(context, "getContext(...)");
                p260s6.g gVarA = aVar.a(map, context);
                if (gVarA != null) {
                    arrayList.add(gVarA);
                }
            }
            C2088a.v(view, arrayList);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((View) obj, (ReadableArray) obj2);
            return D.f10906a;
        }
    }

    private static final void a(p pVar) {
        a aVar = new a();
        Map mapG = pVar.g();
        C1969d c1969d = C1969d.f27873a;
        C1967b c1967b = (C1967b) c1969d.a().get(new Pair(E.b(Integer.class), Boolean.TRUE));
        if (c1967b == null) {
            c1967b = new C1967b(new P(E.b(Integer.class), true, p124ia.a.f37731q), null);
        }
        mapG.put("backgroundColor", new expo.modules.kotlin.views.c("backgroundColor", c1967b, aVar));
    }

    private static final void b(p pVar) {
        Pair[] pairArr = {v.a("borderColor", 8), v.a("borderLeftColor", 0), v.a("borderRightColor", 2), v.a("borderTopColor", 1), v.a("borderBottomColor", 3), v.a("borderStartColor", 4), v.a("borderEndColor", 5), v.a("borderBlockColor", 9), v.a("borderBlockEndColor", 10), v.a("borderBlockStartColor", 11)};
        C0489b c0489b = new C0489b();
        for (int i10 = 0; i10 < 10; i10++) {
            Pair pair = pairArr[i10];
            String str = (String) pair.getFirst();
            c cVar = new c(c0489b, pair.getSecond());
            Map mapG = pVar.g();
            C1969d c1969d = C1969d.f27873a;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(E.b(Integer.class), Boolean.TRUE));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(Integer.class), true, p124ia.c.f37738q), null);
            }
            mapG.put(str, new expo.modules.kotlin.views.c(str, c1967b, cVar));
        }
    }

    private static final void c(p pVar) {
        String[] strArr = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS, "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"};
        d dVar = new d();
        int i10 = 0;
        int i11 = 0;
        while (i10 < 13) {
            String str = strArr[i10];
            int i12 = i11 + 1;
            e eVar = new e(dVar, i11);
            Map mapG = pVar.g();
            C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(Float.class), Boolean.TRUE));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(Float.class), true, p124ia.d.f37739q), null);
            }
            mapG.put(str, new expo.modules.kotlin.views.c(str, c1967b, eVar));
            i10++;
            i11 = i12;
        }
    }

    private static final void d(p pVar) {
        f fVar = new f();
        Map mapG = pVar.g();
        C1969d c1969d = C1969d.f27873a;
        C1967b c1967b = (C1967b) c1969d.a().get(new Pair(E.b(String.class), Boolean.TRUE));
        if (c1967b == null) {
            c1967b = new C1967b(new P(E.b(String.class), true, p124ia.e.f37740q), null);
        }
        mapG.put("borderStyle", new expo.modules.kotlin.views.c("borderStyle", c1967b, fVar));
    }

    private static final void e(p pVar) {
        String[] strArr = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"};
        g gVar = new g();
        int i10 = 0;
        int i11 = 0;
        while (i10 < 7) {
            String str = strArr[i10];
            int i12 = i11 + 1;
            h hVar = new h(gVar, i11);
            Map mapG = pVar.g();
            C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(Float.class), Boolean.TRUE));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(Float.class), true, p124ia.f.f37741q), null);
            }
            mapG.put(str, new expo.modules.kotlin.views.c(str, c1967b, hVar));
            i10++;
            i11 = i12;
        }
    }

    private static final void f(p pVar) {
        i iVar = new i();
        Map mapG = pVar.g();
        C1969d c1969d = C1969d.f27873a;
        C1967b c1967b = (C1967b) c1969d.a().get(new Pair(E.b(ReadableArray.class), Boolean.TRUE));
        if (c1967b == null) {
            c1967b = new C1967b(new P(E.b(ReadableArray.class), true, p124ia.g.f37742q), null);
        }
        mapG.put("boxShadow", new expo.modules.kotlin.views.c("boxShadow", c1967b, iVar));
    }

    public static final void g(p pVar) {
        n.g(pVar, "<this>");
        b(pVar);
        e(pVar);
        c(pVar);
        d(pVar);
        a(pVar);
        f(pVar);
    }
}
