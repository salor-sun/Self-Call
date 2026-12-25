package p338y0;

import Na.AbstractC1199u;
import Na.C1192m;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p111hb.g;

/* JADX INFO: renamed from: y0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3210f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C3206d f45604a = new C3206d("", null, 2, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: y0.f$a */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Pa.a.d(Integer.valueOf(((C3206d.C0618d) obj).h()), Integer.valueOf(((C3206d.C0618d) obj2).h()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e(List list, List list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        if (list2.isEmpty()) {
            return list;
        }
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add((C3206d.C0618d) list.get(i10));
        }
        int size2 = list2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            arrayList.add((C3206d.C0618d) list2.get(i11));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(List list, int i10, int i11) {
        if (!(i10 <= i11)) {
            D0.a.a("start (" + i10 + ") should be less than or equal to end (" + i11 + ')');
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            C3206d.C0618d c0618d = (C3206d.C0618d) list.get(i12);
            if (i(i10, i11, c0618d.h(), c0618d.f())) {
                arrayList.add(new C3206d.C0618d(c0618d.g(), Math.max(i10, c0618d.h()) - i10, Math.min(i11, c0618d.f()) - i10, c0618d.i()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private static final List g(C3206d c3206d, int i10, int i11, Function1 function1) {
        List listC;
        if (i10 == i11 || (listC = c3206d.c()) == null) {
            return null;
        }
        if (i10 != 0 || i11 < c3206d.i().length()) {
            ArrayList arrayList = new ArrayList(listC.size());
            int size = listC.size();
            for (int i12 = 0; i12 < size; i12++) {
                C3206d.C0618d c0618d = (C3206d.C0618d) listC.get(i12);
                if ((function1 != null ? ((Boolean) function1.c(c0618d.g())).booleanValue() : true) && i(i10, i11, c0618d.h(), c0618d.f())) {
                    arrayList.add(new C3206d.C0618d((C3206d.a) c0618d.g(), g.m(c0618d.h(), i10, i11) - i10, g.m(c0618d.f(), i10, i11) - i10, c0618d.i()));
                }
            }
            return arrayList;
        }
        if (function1 == null) {
            return listC;
        }
        ArrayList arrayList2 = new ArrayList(listC.size());
        int size2 = listC.size();
        for (int i13 = 0; i13 < size2; i13++) {
            Object obj = listC.get(i13);
            if (((Boolean) function1.c(((C3206d.C0618d) obj).g())).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    static /* synthetic */ List h(C3206d c3206d, int i10, int i11, Function1 function1, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            function1 = null;
        }
        return g(c3206d, i10, i11, function1);
    }

    public static final boolean i(int i10, int i11, int i12, int i13) {
        return ((i10 < i13) & (i12 < i11)) | (((i10 == i11) | (i12 == i13)) & (i10 == i12));
    }

    public static final List j(C3206d c3206d, A a10) {
        List listL;
        List listF = c3206d.f();
        if (listF == null || (listL = AbstractC1199u.N0(listF, new a())) == null) {
            listL = AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList();
        C1192m c1192m = new C1192m();
        int size = listL.size();
        int iF = 0;
        for (int i10 = 0; i10 < size; i10++) {
            C3206d.C0618d c0618d = (C3206d.C0618d) listL.get(i10);
            C3206d.C0618d c0618dE = C3206d.C0618d.e(c0618d, a10.l((A) c0618d.g()), 0, 0, null, 14, null);
            while (iF < c0618dE.h() && !c1192m.isEmpty()) {
                C3206d.C0618d c0618d2 = (C3206d.C0618d) c1192m.last();
                if (c0618dE.h() < c0618d2.f()) {
                    arrayList.add(new C3206d.C0618d(c0618d2.g(), iF, c0618dE.h()));
                    iF = c0618dE.h();
                } else {
                    arrayList.add(new C3206d.C0618d(c0618d2.g(), iF, c0618d2.f()));
                    iF = c0618d2.f();
                    while (!c1192m.isEmpty() && iF == ((C3206d.C0618d) c1192m.last()).f()) {
                        c1192m.removeLast();
                    }
                }
            }
            if (iF < c0618dE.h()) {
                arrayList.add(new C3206d.C0618d(a10, iF, c0618dE.h()));
                iF = c0618dE.h();
            }
            C3206d.C0618d c0618d3 = (C3206d.C0618d) c1192m.s();
            if (c0618d3 == null) {
                c1192m.add(new C3206d.C0618d(c0618dE.g(), c0618dE.h(), c0618dE.f()));
            } else if (c0618d3.h() == c0618dE.h() && c0618d3.f() == c0618dE.f()) {
                c1192m.removeLast();
                c1192m.add(new C3206d.C0618d(((A) c0618d3.g()).l((A) c0618dE.g()), c0618dE.h(), c0618dE.f()));
            } else if (c0618d3.h() == c0618d3.f()) {
                arrayList.add(new C3206d.C0618d(c0618d3.g(), c0618d3.h(), c0618d3.f()));
                c1192m.removeLast();
                c1192m.add(new C3206d.C0618d(c0618dE.g(), c0618dE.h(), c0618dE.f()));
            } else {
                if (c0618d3.f() < c0618dE.f()) {
                    throw new IllegalArgumentException();
                }
                c1192m.add(new C3206d.C0618d(((A) c0618d3.g()).l((A) c0618dE.g()), c0618dE.h(), c0618dE.f()));
            }
        }
        while (iF <= c3206d.i().length() && !c1192m.isEmpty()) {
            C3206d.C0618d c0618d4 = (C3206d.C0618d) c1192m.last();
            arrayList.add(new C3206d.C0618d(c0618d4.g(), iF, c0618d4.f()));
            iF = c0618d4.f();
            while (!c1192m.isEmpty() && iF == ((C3206d.C0618d) c1192m.last()).f()) {
                c1192m.removeLast();
            }
        }
        if (iF < c3206d.i().length()) {
            arrayList.add(new C3206d.C0618d(a10, iF, c3206d.i().length()));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C3206d.C0618d(a10, 0, 0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3206d k(C3206d c3206d, int i10, int i11) {
        String strSubstring;
        if (i10 != i11) {
            strSubstring = c3206d.i().substring(i10, i11);
            n.f(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        List listG = g(c3206d, i10, i11, new Function1() { // from class: y0.e
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(AbstractC3210f.l((C3206d.a) obj));
            }
        });
        if (listG == null) {
            listG = AbstractC1199u.l();
        }
        return new C3206d(strSubstring, listG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(C3206d.a aVar) {
        return !(aVar instanceof A);
    }
}
