package p212p0;

import Na.AbstractC1199u;
import Z.e;
import android.support.v4.media.session.b;
import java.util.ArrayList;
import java.util.List;
import p026bb.p;
import p087g1.B;
import p296v0.l;
import p296v0.m;
import p296v0.s;
import p296v0.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: p0.a$a, reason: collision with other inner class name */
    static final class C0545a extends p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final C0545a f41017r = new C0545a();

        C0545a() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    private static final boolean a(List list) {
        List listL;
        long jT;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() <= 1) {
            listL = AbstractC1199u.l();
        } else {
            ArrayList arrayList = new ArrayList();
            Object obj = list.get(0);
            int iN = AbstractC1199u.n(list);
            int i10 = 0;
            while (i10 < iN) {
                i10++;
                Object obj2 = list.get(i10);
                s sVar = (s) obj2;
                s sVar2 = (s) obj;
                arrayList.add(e.d(e.e((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (sVar2.k().d() >> 32)) - Float.intBitsToFloat((int) (sVar.k().d() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (sVar2.k().d() & 4294967295L)) - Float.intBitsToFloat((int) (sVar.k().d() & 4294967295L))))) & 4294967295L))));
                obj = obj2;
            }
            listL = arrayList;
        }
        if (listL.size() == 1) {
            jT = ((e) AbstractC1199u.j0(listL)).t();
        } else {
            if (listL.isEmpty()) {
                M0.a.e("Empty collection can't be reduced.");
            }
            Object objJ0 = AbstractC1199u.j0(listL);
            int iN2 = AbstractC1199u.n(listL);
            if (1 <= iN2) {
                int i11 = 1;
                while (true) {
                    objJ0 = e.d(e.q(((e) objJ0).t(), ((e) listL.get(i11)).t()));
                    if (i11 == iN2) {
                        break;
                    }
                    i11++;
                }
            }
            jT = ((e) objJ0).t();
        }
        return Float.intBitsToFloat((int) (4294967295L & jT)) < Float.intBitsToFloat((int) (jT >> 32));
    }

    public static final void b(s sVar, B b10) {
        l lVarP = sVar.p();
        x xVar = x.f44485a;
        b.a(m.a(lVarP, xVar.a()));
        ArrayList arrayList = new ArrayList();
        if (m.a(sVar.p(), xVar.B()) != null) {
            List listV = sVar.v();
            int size = listV.size();
            for (int i10 = 0; i10 < size; i10++) {
                s sVar2 = (s) listV.get(i10);
                if (sVar2.p().n(x.f44485a.C())) {
                    arrayList.add(sVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zA = a(arrayList);
        b10.w0(B.e.b(zA ? 1 : arrayList.size(), zA ? arrayList.size() : 1, false, 0));
    }

    public static final void c(s sVar, B b10) {
        l lVarP = sVar.p();
        x xVar = x.f44485a;
        b.a(m.a(lVarP, xVar.b()));
        s sVarT = sVar.t();
        if (sVarT == null || m.a(sVarT.p(), xVar.B()) == null) {
            return;
        }
        b.a(m.a(sVarT.p(), xVar.a()));
        if (sVar.p().n(xVar.C())) {
            ArrayList arrayList = new ArrayList();
            List listV = sVarT.v();
            int size = listV.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                s sVar2 = (s) listV.get(i11);
                if (sVar2.p().n(x.f44485a.C())) {
                    arrayList.add(sVar2);
                    if (sVar2.s().x0() < sVar.s().x0()) {
                        i10++;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zA = a(arrayList);
            B.f fVarB = B.f.b(zA ? 0 : i10, 1, zA ? i10 : 0, 1, false, ((Boolean) sVar.p().s(x.f44485a.C(), C0545a.f41017r)).booleanValue());
            if (fVarB != null) {
                b10.x0(fVarB);
            }
        }
    }
}
