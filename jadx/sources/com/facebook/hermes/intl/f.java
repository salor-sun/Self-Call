package com.facebook.hermes.intl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static HashMap a(List list, Object obj, List list2) {
        HashMap map = new HashMap();
        e.a aVarF = Y4.d.h(Y4.d.a(obj, "localeMatcher")).equals("lookup") ? e.f((String[]) list.toArray(new String[list.size()])) : e.c((String[]) list.toArray(new String[list.size()]));
        HashSet<String> hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object objB = Y4.d.b();
            Object obj2 = objB;
            if (!aVarF.f28673b.isEmpty()) {
                obj2 = objB;
                if (aVarF.f28673b.containsKey(str)) {
                    String str2 = (String) aVarF.f28673b.get(str);
                    boolean zIsEmpty = str2.isEmpty();
                    Object objR = str2;
                    if (zIsEmpty) {
                        objR = Y4.d.r("true");
                    }
                    hashSet.add(str);
                    obj2 = objR;
                }
            }
            Object obj3 = obj2;
            if (Y4.d.g(obj).containsKey(str)) {
                Object objA = Y4.d.a(obj, str);
                boolean zM = Y4.d.m(objA);
                Object objO = objA;
                if (zM) {
                    boolean zIsEmpty2 = Y4.d.h(objA).isEmpty();
                    objO = objA;
                    if (zIsEmpty2) {
                        objO = Y4.d.o(true);
                    }
                }
                obj3 = obj2;
                if (!Y4.d.n(objO)) {
                    boolean zEquals = objO.equals(obj2);
                    obj3 = obj2;
                    if (!zEquals) {
                        hashSet.remove(str);
                        obj3 = objO;
                    }
                }
            }
            boolean zJ = Y4.d.j(obj3);
            Object objF = obj3;
            if (!zJ) {
                objF = Y4.j.f(str, obj3);
            }
            if (!Y4.d.m(objF) || Y4.j.c(str, Y4.d.h(objF), aVarF.f28672a)) {
                map.put(str, objF);
            } else {
                map.put(str, Y4.d.b());
            }
        }
        for (String str3 : hashSet) {
            ArrayList arrayList = new ArrayList();
            String strH = Y4.d.h(Y4.j.f(str3, Y4.d.r((String) aVarF.f28673b.get(str3))));
            if (!Y4.d.m(strH) || Y4.j.c(str3, Y4.d.h(strH), aVarF.f28672a)) {
                arrayList.add(strH);
                aVarF.f28672a.f(str3, arrayList);
            }
        }
        map.put("locale", aVarF.f28672a);
        return map;
    }
}
