package Hc;

import Na.AbstractC1199u;
import Na.O;
import java.io.IOException;
import java.net.CookieHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CookieHandler f7137c;

    public w(CookieHandler cookieHandler) {
        p026bb.n.g(cookieHandler, "cookieHandler");
        this.f7137c = cookieHandler;
    }

    private final List e(u uVar, String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int iQ = Ic.e.q(str, ";,", i10, length);
            int iP = Ic.e.p(str, '=', i10, iQ);
            String strZ = Ic.e.Z(str, i10, iP);
            if (!p308vc.q.N(strZ, "$", false, 2, null)) {
                String strZ2 = iP < iQ ? Ic.e.Z(str, iP + 1, iQ) : "";
                if (p308vc.q.N(strZ2, "\"", false, 2, null) && p308vc.q.x(strZ2, "\"", false, 2, null)) {
                    strZ2 = strZ2.substring(1, strZ2.length() - 1);
                    p026bb.n.f(strZ2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(new m.a().d(strZ).e(strZ2).b(uVar.h()).a());
            }
            i10 = iQ + 1;
        }
        return arrayList;
    }

    @Override // Hc.n
    public List b(u uVar) {
        p026bb.n.g(uVar, "url");
        try {
            Map<String, List<String>> map = this.f7137c.get(uVar.r(), O.i());
            p026bb.n.f(map, "cookieHeaders");
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (p308vc.q.y("Cookie", key, true) || p308vc.q.y("Cookie2", key, true)) {
                    p026bb.n.f(value, "value");
                    if (!value.isEmpty()) {
                        for (String str : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            p026bb.n.f(str, "header");
                            arrayList.addAll(e(uVar, str));
                        }
                    }
                }
            }
            if (arrayList == null) {
                return AbstractC1199u.l();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            p026bb.n.f(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
            return listUnmodifiableList;
        } catch (IOException e10) {
            Rc.j jVarG = Rc.j.f15613a.g();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Loading cookies failed for ");
            u uVarP = uVar.p("/...");
            p026bb.n.d(uVarP);
            sb2.append(uVarP);
            jVarG.k(sb2.toString(), 5, e10);
            return AbstractC1199u.l();
        }
    }

    @Override // Hc.n
    public void c(u uVar, List list) {
        p026bb.n.g(uVar, "url");
        p026bb.n.g(list, "cookies");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Ic.b.a((m) it.next(), true));
        }
        try {
            this.f7137c.put(uVar.r(), O.f(Ma.v.a("Set-Cookie", arrayList)));
        } catch (IOException e10) {
            Rc.j jVarG = Rc.j.f15613a.g();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Saving cookies failed for ");
            u uVarP = uVar.p("/...");
            p026bb.n.d(uVarP);
            sb2.append(uVarP);
            jVarG.k(sb2.toString(), 5, e10);
        }
    }
}
