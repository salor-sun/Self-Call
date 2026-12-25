package P8;

import M8.C1064e1;
import M8.C1067f1;
import M8.C1101i1;
import M8.C1127r1;
import M8.C1131t;
import M8.C1134u;
import M8.C1137v;
import M8.EnumC1058c1;
import M8.EnumC1070g1;
import M8.EnumC1113m1;
import M8.EnumC1140w;
import M8.F;
import M8.G;
import M8.I1;
import M8.J1;
import M8.K1;
import M8.N;
import M8.P;
import M8.P1;
import M8.Q0;
import M8.R0;
import M8.S0;
import M8.T0;
import M8.U0;
import M8.W0;
import M8.X0;
import Ma.r;
import Na.AbstractC1199u;
import com.android.billingclient.api.C1999i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p308vc.l;
import p308vc.o;
import p308vc.q;
import p327x3.A;
import p327x3.C3096a;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12867a = new a();

    private a() {
    }

    private final Q0 a(int i10, long j10) {
        if (j10 == 0) {
            return Q0.FreeTrial;
        }
        if (i10 == 3) {
            return Q0.PayUpFront;
        }
        if (i10 == 2) {
            return Q0.PayAsYouGo;
        }
        return i10 == 1 ? Q0.PayAsYouGo : Q0.Unknown;
    }

    private final C1999i.c b(List list) {
        C1999i.d dVarF;
        List listA;
        C1999i.c cVar;
        Iterator it = list.iterator();
        do {
            Object obj = null;
            if (!it.hasNext()) {
                C1999i.e eVar = (C1999i.e) AbstractC1199u.l0(list);
                if (eVar == null || (dVarF = eVar.f()) == null || (listA = dVarF.a()) == null) {
                    return null;
                }
                return (C1999i.c) AbstractC1199u.x0(listA);
            }
            List listA2 = ((C1999i.e) it.next()).f().a();
            n.f(listA2, "getPricingPhaseList(...)");
            for (Object obj2 : listA2) {
                if (((C1999i.c) obj2).f() == 1) {
                    obj = obj2;
                    break;
                }
            }
            cVar = (C1999i.c) obj;
        } while (cVar == null);
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    private final J1 c(String str) {
        l lVarB;
        Integer numN;
        K1 k10;
        if (str.length() == 0 || (lVarB = o.b(new o("P(\\d+)([DWMY])"), str, 0, 2, null)) == null || (numN = q.n((String) lVarB.b().get(1))) == null) {
            return null;
        }
        int iIntValue = numN.intValue();
        String str2 = (String) lVarB.b().get(2);
        int iHashCode = str2.hashCode();
        if (iHashCode != 68) {
            if (iHashCode != 77) {
                if (iHashCode != 87) {
                    if (iHashCode == 89 && str2.equals("Y")) {
                        k10 = K1.Year;
                    } else {
                        k10 = K1.Unknown;
                    }
                } else if (str2.equals("W")) {
                    k10 = K1.Week;
                } else {
                    k10 = K1.Unknown;
                }
            } else if (str2.equals("M")) {
                k10 = K1.Month;
            } else {
                k10 = K1.Unknown;
            }
        } else if (str2.equals("D")) {
            k10 = K1.Day;
        } else {
            k10 = K1.Unknown;
        }
        return new J1(k10, iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fd  */
    private final C1137v e(C1999i.b bVar) {
        Object objB;
        Object objB2;
        Object objB3;
        Integer numB;
        Object objB4;
        String string;
        Object objB5;
        String strB;
        Object objB6;
        P1 p10;
        Object objB7;
        Object objB8;
        C1127r1 c1127r1;
        Object objB9;
        Object objB10;
        C1999i.b.a aVarA = bVar.a();
        try {
            Ma.q.a aVar = Ma.q.f10928r;
            objB = Ma.q.b(bVar.e());
        } catch (Throwable th) {
            Ma.q.a aVar2 = Ma.q.f10928r;
            objB = Ma.q.b(r.a(th));
        }
        if (Ma.q.f(objB)) {
            objB = null;
        }
        String str = (String) objB;
        String strB2 = bVar.b();
        n.f(strB2, "getFormattedPrice(...)");
        double dI = bVar.i() / 1000000.0d;
        String strJ = bVar.j();
        n.f(strJ, "getPriceCurrencyCode(...)");
        EnumC1140w enumC1140w = EnumC1140w.OneTime;
        String strG = bVar.g();
        try {
            List listF = bVar.f();
            if (listF == null) {
                listF = AbstractC1199u.l();
            }
            objB2 = Ma.q.b(listF);
        } catch (Throwable th2) {
            Ma.q.a aVar3 = Ma.q.f10928r;
            objB2 = Ma.q.b(r.a(th2));
        }
        if (Ma.q.d(objB2) != null) {
            objB2 = AbstractC1199u.l();
        }
        List list = (List) objB2;
        try {
            Long lC = bVar.c();
            objB3 = Ma.q.b(lC != null ? lC.toString() : null);
        } catch (Throwable th3) {
            Ma.q.a aVar4 = Ma.q.f10928r;
            objB3 = Ma.q.b(r.a(th3));
        }
        if (Ma.q.f(objB3)) {
            objB3 = null;
        }
        String str2 = (String) objB3;
        if (aVarA != null) {
            try {
                numB = aVarA.b();
            } catch (Throwable th4) {
                Ma.q.a aVar5 = Ma.q.f10928r;
                objB4 = Ma.q.b(r.a(th4));
            }
        } else {
            numB = null;
        }
        objB4 = Ma.q.b(numB);
        if (Ma.q.f(objB4)) {
            objB4 = null;
        }
        Integer num = (Integer) objB4;
        if (aVarA != null) {
            try {
                C1999i.b.a.C0382a c0382aA = aVarA.a();
                if (c0382aA != null) {
                    string = Long.valueOf(c0382aA.a()).toString();
                } else {
                    string = null;
                }
                objB5 = Ma.q.b(string);
            } catch (Throwable th5) {
                Ma.q.a aVar6 = Ma.q.f10928r;
                objB5 = Ma.q.b(r.a(th5));
            }
        } else {
            string = null;
            objB5 = Ma.q.b(string);
        }
        if (Ma.q.f(objB5)) {
            objB5 = null;
        }
        String str3 = (String) objB5;
        if (aVarA != null) {
            try {
                C1999i.b.a.C0382a c0382aA2 = aVarA.a();
                if (c0382aA2 != null) {
                    strB = c0382aA2.b();
                } else {
                    strB = null;
                }
                objB6 = Ma.q.b(strB);
            } catch (Throwable th6) {
                Ma.q.a aVar7 = Ma.q.f10928r;
                objB6 = Ma.q.b(r.a(th6));
            }
        } else {
            strB = null;
            objB6 = Ma.q.b(strB);
        }
        if (Ma.q.f(objB6)) {
            objB6 = null;
        }
        String str4 = (String) objB6;
        C1999i.b.e eVarM = bVar.m();
        if (eVarM != null) {
            p10 = new P1(String.valueOf(eVarM.a()), String.valueOf(eVarM.b()));
        } else {
            p10 = null;
        }
        C1999i.b.C0383b c0383bD = bVar.d();
        P p11 = c0383bD != null ? new P(c0383bD.a(), c0383bD.b()) : null;
        try {
            objB7 = Ma.q.b(bVar.h());
        } catch (Throwable th7) {
            Ma.q.a aVar8 = Ma.q.f10928r;
            objB7 = Ma.q.b(r.a(th7));
        }
        if (Ma.q.f(objB7)) {
            objB7 = null;
        }
        C1999i.b.c cVar = (C1999i.b.c) objB7;
        S0 s10 = cVar != null ? new S0(String.valueOf(cVar.a()), String.valueOf(cVar.b())) : null;
        try {
            objB8 = Ma.q.b(bVar.l());
        } catch (Throwable th8) {
            Ma.q.a aVar9 = Ma.q.f10928r;
            objB8 = Ma.q.b(r.a(th8));
        }
        if (Ma.q.f(objB8)) {
            objB8 = null;
        }
        C1999i.b.d dVar = (C1999i.b.d) objB8;
        if (dVar != null) {
            String strB3 = dVar.b();
            n.f(strB3, "getRentalPeriod(...)");
            try {
                objB10 = Ma.q.b(dVar.a());
            } catch (Throwable th9) {
                Ma.q.a aVar10 = Ma.q.f10928r;
                objB10 = Ma.q.b(r.a(th9));
            }
            if (Ma.q.f(objB10)) {
                objB10 = null;
            }
            c1127r1 = new C1127r1((String) objB10, strB3);
        } else {
            c1127r1 = null;
        }
        try {
            objB9 = Ma.q.b(bVar.k());
        } catch (Throwable th10) {
            Ma.q.a aVar11 = Ma.q.f10928r;
            objB9 = Ma.q.b(r.a(th10));
        }
        return new C1137v(strJ, str3, strB2, str4, str2, str, p11, list, strG, num, s10, dI, (String) (Ma.q.f(objB9) ? null : objB9), c1127r1, enumC1140w, p10);
    }

    private final X0 g(C1999i.b bVar) {
        Object objB;
        Object objB2;
        C1134u c1134u;
        C1131t c1131t;
        P1 p10;
        Object objB3;
        Object objB4;
        C1127r1 c1127r1;
        Object objB5;
        Object objB6;
        Object objB7;
        Object objB8;
        Object objB9;
        C1999i.b.a aVarA = bVar.a();
        if (aVarA != null) {
            try {
                Ma.q.a aVar = Ma.q.f10928r;
                objB = Ma.q.b(aVarA.b());
            } catch (Throwable th) {
                Ma.q.a aVar2 = Ma.q.f10928r;
                objB = Ma.q.b(r.a(th));
            }
            if (Ma.q.f(objB)) {
                objB = null;
            }
            Integer num = (Integer) objB;
            try {
                C1999i.b.a.C0382a c0382aA = aVarA.a();
                if (c0382aA != null) {
                    String strValueOf = String.valueOf(c0382aA.a());
                    String strB = c0382aA.b();
                    n.f(strB, "getFormattedDiscountAmount(...)");
                    c1131t = new C1131t(strValueOf, strB);
                } else {
                    c1131t = null;
                }
                objB2 = Ma.q.b(c1131t);
            } catch (Throwable th2) {
                Ma.q.a aVar3 = Ma.q.f10928r;
                objB2 = Ma.q.b(r.a(th2));
            }
            if (Ma.q.f(objB2)) {
                objB2 = null;
            }
            c1134u = new C1134u((C1131t) objB2, num);
        } else {
            c1134u = null;
        }
        C1999i.b.e eVarM = bVar.m();
        if (eVarM != null) {
            p10 = new P1(String.valueOf(eVarM.a()), String.valueOf(eVarM.b()));
        } else {
            p10 = null;
        }
        C1999i.b.C0383b c0383bD = bVar.d();
        P p11 = c0383bD != null ? new P(c0383bD.a(), c0383bD.b()) : null;
        try {
            Ma.q.a aVar4 = Ma.q.f10928r;
            objB3 = Ma.q.b(bVar.h());
        } catch (Throwable th3) {
            Ma.q.a aVar5 = Ma.q.f10928r;
            objB3 = Ma.q.b(r.a(th3));
        }
        if (Ma.q.f(objB3)) {
            objB3 = null;
        }
        C1999i.b.c cVar = (C1999i.b.c) objB3;
        S0 s10 = cVar != null ? new S0(String.valueOf(cVar.a()), String.valueOf(cVar.b())) : null;
        try {
            objB4 = Ma.q.b(bVar.l());
        } catch (Throwable th4) {
            Ma.q.a aVar6 = Ma.q.f10928r;
            objB4 = Ma.q.b(r.a(th4));
        }
        if (Ma.q.f(objB4)) {
            objB4 = null;
        }
        C1999i.b.d dVar = (C1999i.b.d) objB4;
        if (dVar != null) {
            String strB2 = dVar.b();
            n.f(strB2, "getRentalPeriod(...)");
            try {
                objB9 = Ma.q.b(dVar.a());
            } catch (Throwable th5) {
                Ma.q.a aVar7 = Ma.q.f10928r;
                objB9 = Ma.q.b(r.a(th5));
            }
            if (Ma.q.f(objB9)) {
                objB9 = null;
            }
            c1127r1 = new C1127r1((String) objB9, strB2);
        } else {
            c1127r1 = null;
        }
        try {
            objB5 = Ma.q.b(bVar.k());
        } catch (Throwable th6) {
            Ma.q.a aVar8 = Ma.q.f10928r;
            objB5 = Ma.q.b(r.a(th6));
        }
        if (Ma.q.f(objB5)) {
            objB5 = null;
        }
        String str = (String) objB5;
        try {
            objB6 = Ma.q.b(bVar.e());
        } catch (Throwable th7) {
            Ma.q.a aVar9 = Ma.q.f10928r;
            objB6 = Ma.q.b(r.a(th7));
        }
        if (Ma.q.f(objB6)) {
            objB6 = null;
        }
        String str2 = (String) objB6;
        String strG = bVar.g();
        if (strG == null) {
            strG = "";
        }
        String str3 = strG;
        try {
            List listF = bVar.f();
            if (listF == null) {
                listF = AbstractC1199u.l();
            }
            objB7 = Ma.q.b(listF);
        } catch (Throwable th8) {
            Ma.q.a aVar10 = Ma.q.f10928r;
            objB7 = Ma.q.b(r.a(th8));
        }
        if (Ma.q.d(objB7) != null) {
            objB7 = AbstractC1199u.l();
        }
        List list = (List) objB7;
        String strB3 = bVar.b();
        n.f(strB3, "getFormattedPrice(...)");
        String strJ = bVar.j();
        n.f(strJ, "getPriceCurrencyCode(...)");
        String strValueOf2 = String.valueOf(bVar.i());
        try {
            Long lC = bVar.c();
            objB8 = Ma.q.b(lC != null ? lC.toString() : null);
        } catch (Throwable th9) {
            Ma.q.a aVar11 = Ma.q.f10928r;
            objB8 = Ma.q.b(r.a(th9));
        }
        return new X0(c1134u, strB3, (String) (Ma.q.f(objB8) ? null : objB8), p11, str2, list, str3, s10, strValueOf2, strJ, str, c1127r1, p10);
    }

    private final I1 i(C1999i.e eVar) {
        Object objB;
        String strB;
        List listA = eVar.f().a();
        n.f(listA, "getPricingPhaseList(...)");
        C1999i.c cVar = (C1999i.c) AbstractC1199u.l0(listA);
        String strC = cVar != null ? cVar.c() : null;
        String str = strC == null ? "" : strC;
        String strE = cVar != null ? cVar.e() : null;
        String str2 = strE == null ? "" : strE;
        double d10 = cVar != null ? cVar.d() / 1000000.0d : 0.0d;
        J1 j1C = (cVar == null || (strB = cVar.b()) == null) ? null : f12867a.c(strB);
        Q0 q0A = cVar != null ? f12867a.a(cVar.f(), cVar.d()) : null;
        EnumC1140w enumC1140w = ((eVar.c() == null && cVar != null && cVar.d() == 0) || eVar.c() == null) ? EnumC1140w.Introductory : EnumC1140w.Promotional;
        EnumC1140w enumC1140w2 = enumC1140w;
        try {
            Ma.q.a aVar = Ma.q.f10928r;
            objB = Ma.q.b(eVar.b());
        } catch (Throwable th) {
            Ma.q.a aVar2 = Ma.q.f10928r;
            objB = Ma.q.b(r.a(th));
        }
        if (Ma.q.f(objB)) {
            objB = null;
        }
        C1999i.a aVar3 = (C1999i.a) objB;
        N n10 = aVar3 != null ? new N(aVar3.a(), aVar3.b()) : null;
        String strC2 = eVar.c();
        if (strC2 == null) {
            strC2 = eVar.a();
            n.f(strC2, "getBasePlanId(...)");
        }
        String str3 = strC2;
        Integer numValueOf = cVar != null ? Integer.valueOf(cVar.a()) : null;
        String strA = eVar.a();
        String strE2 = eVar.e();
        List listD = eVar.d();
        List<C1999i.c> listA2 = eVar.f().a();
        n.f(listA2, "getPricingPhaseList(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listA2, 10));
        for (C1999i.c cVar2 : listA2) {
            int iA = cVar2.a();
            String strB2 = cVar2.b();
            n.f(strB2, "getBillingPeriod(...)");
            String strC3 = cVar2.c();
            n.f(strC3, "getFormattedPrice(...)");
            String strValueOf = String.valueOf(cVar2.d());
            String strE3 = cVar2.e();
            n.f(strE3, "getPriceCurrencyCode(...)");
            arrayList.add(new T0(iA, strB2, strC3, strValueOf, strE3, cVar2.f()));
        }
        return new I1(strA, str2, str, str3, n10, null, null, null, null, listD, strE2, q0A, j1C, numValueOf, d10, new U0(arrayList), null, null, enumC1140w2, 197088, null);
    }

    public final EnumC1058c1 d(int i10) {
        if (i10 != 3) {
            return i10 != 4 ? EnumC1058c1.Unknown : EnumC1058c1.NoOffersAvailable;
        }
        return EnumC1058c1.NotFound;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad A[LOOP:1: B:43:0x00a7->B:45:0x00ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4  */
    public final W0 f(C1999i c1999i) {
        Object objB;
        List list;
        List listE;
        n.g(c1999i, "<this>");
        try {
            Ma.q.a aVar = Ma.q.f10928r;
            objB = Ma.q.b(c1999i.d());
        } catch (Throwable th) {
            Ma.q.a aVar2 = Ma.q.f10928r;
            objB = Ma.q.b(r.a(th));
        }
        List listE2 = null;
        if (Ma.q.f(objB)) {
            objB = null;
        }
        List<C1999i.b> listL = (List) objB;
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        C1999i.b bVarC = c1999i.c();
        String strB = bVarC != null ? bVarC.b() : null;
        String str = strB == null ? "" : strB;
        String strJ = bVarC != null ? bVarC.j() : null;
        String str2 = strJ == null ? "" : strJ;
        long jI = bVarC != null ? bVarC.i() : 0L;
        if (listL.isEmpty()) {
            if (bVarC != null) {
                listE = AbstractC1199u.e(f12867a.g(bVarC));
            } else {
                list = null;
            }
            if (!listL.isEmpty()) {
                listE2 = new ArrayList(AbstractC1199u.w(listL, 10));
                for (C1999i.b bVar : listL) {
                    a aVar3 = f12867a;
                    n.d(bVar);
                    listE2.add(aVar3.e(bVar));
                }
            } else if (bVarC != null) {
                listE2 = AbstractC1199u.e(f12867a.e(bVarC));
            }
            List list2 = listE2;
            String strA = c1999i.a();
            String strA2 = c1999i.a();
            n.f(strA2, "getDescription(...)");
            String strB2 = c1999i.b();
            String strE = c1999i.e();
            n.f(strE, "getProductId(...)");
            String strB3 = c1999i.b();
            n.f(strB3, "getName(...)");
            F f10 = F.Android;
            Double dValueOf = Double.valueOf(jI / 1000000.0d);
            EnumC1058c1 enumC1058c1 = EnumC1058c1.Ok;
            String strH = c1999i.h();
            n.f(strH, "getTitle(...)");
            return new W0(str2, strA, strA2, list2, strB2, str, strE, strB3, list, f10, dValueOf, enumC1058c1, null, null, strH, EnumC1070g1.InApp);
        }
        listE = new ArrayList(AbstractC1199u.w(listL, 10));
        for (C1999i.b bVar2 : listL) {
            a aVar4 = f12867a;
            n.d(bVar2);
            listE.add(aVar4.g(bVar2));
        }
        list = listE;
        if (!listL.isEmpty()) {
            listE2 = new ArrayList(AbstractC1199u.w(listL, 10));
            while (r0.hasNext()) {
                a aVar5 = f12867a;
                n.d(bVar);
                listE2.add(aVar5.e(bVar));
            }
        } else if (bVarC != null) {
            listE2 = AbstractC1199u.e(f12867a.e(bVarC));
        }
        List list3 = listE2;
        String strA3 = c1999i.a();
        String strA4 = c1999i.a();
        n.f(strA4, "getDescription(...)");
        String strB4 = c1999i.b();
        String strE2 = c1999i.e();
        n.f(strE2, "getProductId(...)");
        String strB5 = c1999i.b();
        n.f(strB5, "getName(...)");
        F f11 = F.Android;
        Double dValueOf2 = Double.valueOf(jI / 1000000.0d);
        EnumC1058c1 enumC1058c2 = EnumC1058c1.Ok;
        String strH2 = c1999i.h();
        n.f(strH2, "getTitle(...)");
        return new W0(str2, strA3, strA4, list3, strB4, str, strE2, strB5, list, f11, dValueOf2, enumC1058c2, null, null, strH2, EnumC1070g1.InApp);
    }

    public final C1101i1 h(A a10, String str, String str2) {
        Object objB;
        Boolean bool;
        Object objB2;
        R0 r10;
        n.g(a10, "<this>");
        n.g(str, "productType");
        EnumC1113m1 enumC1113m1A = b.a(EnumC1113m1.f10686r, a10.h());
        if (n.c(str, "subs")) {
            try {
                Ma.q.a aVar = Ma.q.f10928r;
                Object objInvoke = a10.getClass().getMethod("isSuspended", null).invoke(a10, null);
                objB = Ma.q.b(objInvoke instanceof Boolean ? (Boolean) objInvoke : null);
            } catch (Throwable th) {
                Ma.q.a aVar2 = Ma.q.f10928r;
                objB = Ma.q.b(r.a(th));
            }
            if (Ma.q.f(objB)) {
                objB = null;
            }
            bool = (Boolean) objB;
        } else {
            bool = null;
        }
        try {
            Ma.q.a aVar3 = Ma.q.f10928r;
            objB2 = Ma.q.b(a10.f());
        } catch (Throwable th2) {
            Ma.q.a aVar4 = Ma.q.f10928r;
            objB2 = Ma.q.b(r.a(th2));
        }
        if (Ma.q.f(objB2)) {
            objB2 = null;
        }
        A.a aVar5 = (A.a) objB2;
        if (aVar5 != null) {
            List listA = aVar5.a();
            n.f(listA, "getProducts(...)");
            String strB = aVar5.b();
            n.f(strB, "getPurchaseToken(...)");
            r10 = new R0(listA, strB);
        } else {
            r10 = null;
        }
        boolean zN = a10.n();
        String strD = a10.d();
        String strB2 = a10.b();
        String strC = a10.c();
        if (strC == null) {
            strC = a10.j();
            n.f(strC, "getPurchaseToken(...)");
        }
        String str3 = strC;
        List listG = a10.g();
        boolean zM = a10.m();
        boolean zN2 = a10.n();
        C3096a c3096aA = a10.a();
        String strA = c3096aA != null ? c3096aA.a() : null;
        C3096a c3096aA2 = a10.a();
        String strB3 = c3096aA2 != null ? c3096aA2.b() : null;
        String strE = a10.e();
        F f10 = F.Android;
        List listG2 = a10.g();
        n.f(listG2, "getProducts(...)");
        String str4 = (String) AbstractC1199u.l0(listG2);
        if (str4 == null) {
            str4 = "";
        }
        return new C1101i1(Boolean.valueOf(zN), str2, strD, strB2, str3, listG, Boolean.valueOf(zM), zN2, bool, strA, strB3, strE, r10, f10, str4, enumC1113m1A, a10.j(), a10.k(), a10.l(), G.Google, a10.i(), a10.c());
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01be  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d3 A[LOOP:4: B:67:0x01cd->B:69:0x01d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:77:0x0223  */
    /* JADX WARN: Code duplicated, block: B:78:0x0236  */
    public final C1064e1 j(C1999i c1999i) {
        Object objB;
        List list;
        List listE;
        C1999i.b bVarC;
        List list2;
        List listE2;
        Double dValueOf;
        Object objB2;
        n.g(c1999i, "<this>");
        List listG = c1999i.g();
        if (listG == null) {
            listG = AbstractC1199u.l();
        }
        List<C1999i.e> list3 = listG;
        C1999i.c cVarB = b(list3);
        String strC = cVarB != null ? cVarB.c() : null;
        String str = strC == null ? "" : strC;
        String strE = cVarB != null ? cVarB.e() : null;
        String str2 = strE == null ? "" : strE;
        int i10 = 10;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list3, 10));
        for (C1999i.e eVar : list3) {
            try {
                Ma.q.a aVar = Ma.q.f10928r;
                objB2 = Ma.q.b(eVar.b());
            } catch (Throwable th) {
                Ma.q.a aVar2 = Ma.q.f10928r;
                objB2 = Ma.q.b(r.a(th));
            }
            if (Ma.q.f(objB2)) {
                objB2 = null;
            }
            C1999i.a aVar3 = (C1999i.a) objB2;
            N n10 = aVar3 != null ? new N(aVar3.a(), aVar3.b()) : null;
            String strA = eVar.a();
            n.f(strA, "getBasePlanId(...)");
            String strC2 = eVar.c();
            List listD = eVar.d();
            n.f(listD, "getOfferTags(...)");
            String strE2 = eVar.e();
            n.f(strE2, "getOfferToken(...)");
            List<C1999i.c> listA = eVar.f().a();
            n.f(listA, "getPricingPhaseList(...)");
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(listA, i10));
            for (C1999i.c cVar : listA) {
                int iA = cVar.a();
                String strB = cVar.b();
                n.f(strB, "getBillingPeriod(...)");
                String strC3 = cVar.c();
                List list4 = listD;
                n.f(strC3, "getFormattedPrice(...)");
                String strValueOf = String.valueOf(cVar.d());
                String strE3 = cVar.e();
                n.f(strE3, "getPriceCurrencyCode(...)");
                arrayList2.add(new T0(iA, strB, strC3, strValueOf, strE3, cVar.f()));
                listD = list4;
            }
            arrayList.add(new C1067f1(strA, n10, strC2, listD, strE2, new U0(arrayList2)));
            i10 = 10;
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(list3, 10));
        for (C1999i.e eVar2 : list3) {
            a aVar4 = f12867a;
            n.d(eVar2);
            arrayList3.add(aVar4.i(eVar2));
        }
        try {
            Ma.q.a aVar5 = Ma.q.f10928r;
            objB = Ma.q.b(c1999i.d());
        } catch (Throwable th2) {
            Ma.q.a aVar6 = Ma.q.f10928r;
            objB = Ma.q.b(r.a(th2));
        }
        if (Ma.q.f(objB)) {
            objB = null;
        }
        List<C1999i.b> listL = (List) objB;
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        if (listL.isEmpty()) {
            C1999i.b bVarC2 = c1999i.c();
            if (bVarC2 != null) {
                listE = AbstractC1199u.e(f12867a.g(bVarC2));
            } else {
                list = null;
            }
            if (!listL.isEmpty()) {
                bVarC = c1999i.c();
                if (bVarC != null) {
                    listE2 = AbstractC1199u.e(f12867a.e(bVarC));
                } else {
                    list2 = null;
                }
                String strA2 = c1999i.a();
                String strA3 = c1999i.a();
                n.f(strA3, "getDescription(...)");
                String strB2 = c1999i.b();
                String strE4 = c1999i.e();
                n.f(strE4, "getProductId(...)");
                String strB3 = c1999i.b();
                n.f(strB3, "getName(...)");
                F f10 = F.Android;
                if (cVarB != null) {
                    dValueOf = Double.valueOf(cVarB.d() / 1000000.0d);
                } else {
                    dValueOf = null;
                }
                EnumC1058c1 enumC1058c1 = EnumC1058c1.Ok;
                String strH = c1999i.h();
                n.f(strH, "getTitle(...)");
                return new C1064e1(str2, strA2, strA3, list2, strB2, str, strE4, strB3, list, f10, dValueOf, enumC1058c1, arrayList, arrayList3, strH, EnumC1070g1.Subs);
            }
            listE2 = new ArrayList(AbstractC1199u.w(listL, 10));
            for (C1999i.b bVar : listL) {
                a aVar7 = f12867a;
                n.d(bVar);
                listE2.add(aVar7.e(bVar));
            }
            list2 = listE2;
            String strA4 = c1999i.a();
            String strA5 = c1999i.a();
            n.f(strA5, "getDescription(...)");
            String strB4 = c1999i.b();
            String strE5 = c1999i.e();
            n.f(strE5, "getProductId(...)");
            String strB5 = c1999i.b();
            n.f(strB5, "getName(...)");
            F f11 = F.Android;
            if (cVarB != null) {
                dValueOf = Double.valueOf(cVarB.d() / 1000000.0d);
            } else {
                dValueOf = null;
            }
            EnumC1058c1 enumC1058c2 = EnumC1058c1.Ok;
            String strH2 = c1999i.h();
            n.f(strH2, "getTitle(...)");
            return new C1064e1(str2, strA4, strA5, list2, strB4, str, strE5, strB5, list, f11, dValueOf, enumC1058c2, arrayList, arrayList3, strH2, EnumC1070g1.Subs);
        }
        listE = new ArrayList(AbstractC1199u.w(listL, 10));
        for (C1999i.b bVar2 : listL) {
            a aVar8 = f12867a;
            n.d(bVar2);
            listE.add(aVar8.g(bVar2));
        }
        list = listE;
        if (!listL.isEmpty()) {
            bVarC = c1999i.c();
            if (bVarC != null) {
                listE2 = AbstractC1199u.e(f12867a.e(bVarC));
            } else {
                list2 = null;
            }
            String strA6 = c1999i.a();
            String strA7 = c1999i.a();
            n.f(strA7, "getDescription(...)");
            String strB6 = c1999i.b();
            String strE6 = c1999i.e();
            n.f(strE6, "getProductId(...)");
            String strB7 = c1999i.b();
            n.f(strB7, "getName(...)");
            F f12 = F.Android;
            if (cVarB != null) {
                dValueOf = Double.valueOf(cVarB.d() / 1000000.0d);
            } else {
                dValueOf = null;
            }
            EnumC1058c1 enumC1058c3 = EnumC1058c1.Ok;
            String strH3 = c1999i.h();
            n.f(strH3, "getTitle(...)");
            return new C1064e1(str2, strA6, strA7, list2, strB6, str, strE6, strB7, list, f12, dValueOf, enumC1058c3, arrayList, arrayList3, strH3, EnumC1070g1.Subs);
        }
        listE2 = new ArrayList(AbstractC1199u.w(listL, 10));
        while (r0.hasNext()) {
            a aVar9 = f12867a;
            n.d(bVar);
            listE2.add(aVar9.e(bVar));
        }
        list2 = listE2;
        String strA8 = c1999i.a();
        String strA9 = c1999i.a();
        n.f(strA9, "getDescription(...)");
        String strB8 = c1999i.b();
        String strE7 = c1999i.e();
        n.f(strE7, "getProductId(...)");
        String strB9 = c1999i.b();
        n.f(strB9, "getName(...)");
        F f13 = F.Android;
        if (cVarB != null) {
            dValueOf = Double.valueOf(cVarB.d() / 1000000.0d);
        } else {
            dValueOf = null;
        }
        EnumC1058c1 enumC1058c4 = EnumC1058c1.Ok;
        String strH4 = c1999i.h();
        n.f(strH4, "getTitle(...)");
        return new C1064e1(str2, strA8, strA9, list2, strB8, str, strE7, strB9, list, f13, dValueOf, enumC1058c4, arrayList, arrayList3, strH4, EnumC1070g1.Subs);
    }

    public final W0 k(String str, EnumC1058c1 enumC1058c1) {
        n.g(str, "productId");
        n.g(enumC1058c1, "status");
        return new W0("", null, "", null, null, "", str, "", null, F.Android, null, enumC1058c1, null, null, "", EnumC1070g1.InApp, 12554, null);
    }

    public final C1064e1 l(String str, EnumC1058c1 enumC1058c1) {
        n.g(str, "productId");
        n.g(enumC1058c1, "status");
        return new C1064e1("", null, "", null, null, "", str, "", null, F.Android, null, enumC1058c1, AbstractC1199u.l(), AbstractC1199u.l(), "", EnumC1070g1.Subs, 266, null);
    }
}
