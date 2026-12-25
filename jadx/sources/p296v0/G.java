package p296v0;

import K0.t;
import Na.AbstractC1199u;
import Z.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.p;
import p198o0.I;
import p225q.AbstractC2869n;
import p225q.AbstractC2870o;
import p225q.F;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator[] f44375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function2 f44376b;

    static final class a extends p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f44377r = new a();

        /* JADX INFO: renamed from: v0.G$a$a, reason: collision with other inner class name */
        static final class C0603a extends p implements p012ab.a {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final C0603a f44378r = new C0603a();

            C0603a() {
                super(0);
            }

            @Override // p012ab.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        static final class b extends p implements p012ab.a {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final b f44379r = new b();

            b() {
                super(0);
            }

            @Override // p012ab.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer w(s sVar, s sVar2) {
            l lVarY = sVar.y();
            x xVar = x.f44485a;
            return Integer.valueOf(Float.compare(((Number) lVarY.s(xVar.K(), C0603a.f44378r)).floatValue(), ((Number) sVar2.y().s(xVar.K(), b.f44379r)).floatValue()));
        }
    }

    static final class b extends p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f44380r = new b();

        b() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    public static final class c implements Comparator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Comparator f44381q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Comparator f44382r;

        public c(Comparator comparator, Comparator comparator2) {
            this.f44381q = comparator;
            this.f44382r = comparator2;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iCompare = this.f44381q.compare(obj, obj2);
            return iCompare != 0 ? iCompare : this.f44382r.compare(((s) obj).s(), ((s) obj2).s());
        }
    }

    public static final class d implements Comparator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Comparator f44383q;

        public d(Comparator comparator) {
            this.f44383q = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iCompare = this.f44383q.compare(obj, obj2);
            return iCompare != 0 ? iCompare : Pa.a.d(Integer.valueOf(((s) obj).q()), Integer.valueOf(((s) obj2).q()));
        }
    }

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i10 = 0;
        while (i10 < 2) {
            comparatorArr[i10] = new d(new c(i10 == 0 ? C3041h.f44411q : C3038e.f44394q, I.f39965g0.b()));
            i10++;
        }
        f44375a = comparatorArr;
        f44376b = a.f44377r;
    }

    private static final void b(s sVar, ArrayList arrayList, Function1 function1, Function1 function2, F f10) {
        boolean zBooleanValue = ((Boolean) sVar.y().s(x.f44485a.t(), b.f44380r)).booleanValue();
        if ((zBooleanValue || ((Boolean) function2.c(sVar)).booleanValue()) && ((Boolean) function1.c(sVar)).booleanValue()) {
            arrayList.add(sVar);
        }
        if (zBooleanValue) {
            f10.q(sVar.q(), f(sVar, function1, function2, sVar.m()));
            return;
        }
        List listM = sVar.m();
        int size = listM.size();
        for (int i10 = 0; i10 < size; i10++) {
            b((s) listM.get(i10), arrayList, function1, function2, f10);
        }
    }

    private static final boolean c(ArrayList arrayList, s sVar) {
        float fH = sVar.l().h();
        float fC = sVar.l().c();
        boolean z10 = fH >= fC;
        int iN = AbstractC1199u.n(arrayList);
        if (iN >= 0) {
            int i10 = 0;
            while (true) {
                g gVar = (g) ((Pair) arrayList.get(i10)).c();
                boolean z11 = gVar.h() >= gVar.c();
                if (!z10 && !z11 && Math.max(fH, gVar.h()) < Math.min(fC, gVar.c())) {
                    arrayList.set(i10, new Pair(gVar.i(0.0f, fH, Float.POSITIVE_INFINITY, fC), ((Pair) arrayList.get(i10)).d()));
                    ((List) ((Pair) arrayList.get(i10)).d()).add(sVar);
                    return true;
                }
                if (i10 != iN) {
                    i10++;
                }
            }
        }
        return false;
    }

    public static final List d(s sVar, List list, Function1 function1, AbstractC2869n abstractC2869n) {
        int size = 0;
        char c10 = sVar.r().getLayoutDirection() == t.Rtl ? (char) 1 : (char) 0;
        ArrayList arrayList = new ArrayList(list.size() / 2);
        int iN = AbstractC1199u.n(list);
        if (iN >= 0) {
            int i10 = 0;
            while (true) {
                s sVar2 = (s) list.get(i10);
                if (i10 == 0 || !c(arrayList, sVar2)) {
                    arrayList.add(new Pair(sVar2.l(), AbstractC1199u.r(sVar2)));
                }
                if (i10 == iN) {
                    break;
                }
                i10++;
            }
        }
        AbstractC1199u.A(arrayList, H.f44384q);
        ArrayList arrayList2 = new ArrayList();
        Comparator comparator = f44375a[c10 ^ 1];
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            Pair pair = (Pair) arrayList.get(i11);
            AbstractC1199u.A((List) pair.d(), comparator);
            arrayList2.addAll((Collection) pair.d());
        }
        final Function2 function2 = f44376b;
        AbstractC1199u.A(arrayList2, new Comparator() { // from class: v0.F
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return G.e(function2, obj, obj2);
            }
        });
        while (size <= AbstractC1199u.n(arrayList2)) {
            List list2 = (List) abstractC2869n.b(((s) arrayList2.get(size)).q());
            if (list2 != null) {
                if (((Boolean) function1.c(arrayList2.get(size))).booleanValue()) {
                    size++;
                } else {
                    arrayList2.remove(size);
                }
                arrayList2.addAll(size, list2);
                size += list2.size();
            } else {
                size++;
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.w(obj, obj2)).intValue();
    }

    public static final List f(s sVar, Function1 function1, Function1 function2, List list) {
        F fC = AbstractC2870o.c();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            b((s) list.get(i10), arrayList, function1, function2, fC);
        }
        return d(sVar, arrayList, function2, fC);
    }
}
