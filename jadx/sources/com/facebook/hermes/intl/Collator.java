package com.facebook.hermes.intl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Collator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a.d f28483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.c f28484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28485c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f28487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a.b f28488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Y4.b f28489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Y4.b f28490h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f28486d = "default";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f28491i = new h();

    public Collator(List<String> list, Map<String, Object> map) throws Y4.f {
        a(list, map);
        this.f28491i.c(this.f28489g).f(this.f28487e).e(this.f28488f).g(this.f28484b).d(this.f28485c);
    }

    private void a(List list, Map map) throws Y4.f {
        g.a aVar = g.a.STRING;
        this.f28483a = (a.d) g.d(a.d.class, Y4.d.h(g.c(map, "usage", aVar, Y4.a.f18870e, "sort")));
        Object objQ = Y4.d.q();
        Y4.d.c(objQ, "localeMatcher", g.c(map, "localeMatcher", aVar, Y4.a.f18866a, "best fit"));
        Object objC = g.c(map, "numeric", g.a.BOOLEAN, Y4.d.d(), Y4.d.d());
        if (!Y4.d.n(objC)) {
            objC = Y4.d.r(String.valueOf(Y4.d.e(objC)));
        }
        Y4.d.c(objQ, "kn", objC);
        Y4.d.c(objQ, "kf", g.c(map, "caseFirst", aVar, Y4.a.f18869d, Y4.d.d()));
        HashMap mapA = f.a(list, objQ, Arrays.asList("co", "kf", "kn"));
        Y4.b bVar = (Y4.b) Y4.d.g(mapA).get("locale");
        this.f28489g = bVar;
        this.f28490h = bVar.d();
        Object objA = Y4.d.a(mapA, "co");
        if (Y4.d.j(objA)) {
            objA = Y4.d.r("default");
        }
        this.f28486d = Y4.d.h(objA);
        Object objA2 = Y4.d.a(mapA, "kn");
        if (Y4.d.j(objA2)) {
            this.f28487e = false;
        } else {
            this.f28487e = Boolean.parseBoolean(Y4.d.h(objA2));
        }
        Object objA3 = Y4.d.a(mapA, "kf");
        if (Y4.d.j(objA3)) {
            objA3 = Y4.d.r("false");
        }
        this.f28488f = (a.b) g.d(a.b.class, Y4.d.h(objA3));
        if (this.f28483a == a.d.SEARCH) {
            ArrayList arrayListB = this.f28489g.b("collation");
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                arrayList.add(Y4.j.e((String) it.next()));
            }
            arrayList.add(Y4.j.e("search"));
            this.f28489g.f("co", arrayList);
        }
        Object objC2 = g.c(map, "sensitivity", g.a.STRING, Y4.a.f18868c, Y4.d.d());
        if (!Y4.d.n(objC2)) {
            this.f28484b = (a.c) g.d(a.c.class, Y4.d.h(objC2));
        } else if (this.f28483a == a.d.SORT) {
            this.f28484b = a.c.VARIANT;
        } else {
            this.f28484b = a.c.LOCALE;
        }
        this.f28485c = Y4.d.e(g.c(map, "ignorePunctuation", g.a.BOOLEAN, Y4.d.d(), Boolean.FALSE));
    }

    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        return Y4.d.h(g.c(map, "localeMatcher", g.a.STRING, Y4.a.f18866a, "best fit")).equals("best fit") ? Arrays.asList(e.d((String[]) list.toArray(new String[list.size()]))) : Arrays.asList(e.h((String[]) list.toArray(new String[list.size()])));
    }

    public double compare(String str, String str2) {
        return this.f28491i.a(str, str2);
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f28490h.g().replace("-kn-true", "-kn"));
        linkedHashMap.put("usage", this.f28483a.toString());
        a.c cVar = this.f28484b;
        if (cVar == a.c.LOCALE) {
            linkedHashMap.put("sensitivity", this.f28491i.b().toString());
        } else {
            linkedHashMap.put("sensitivity", cVar.toString());
        }
        linkedHashMap.put("ignorePunctuation", Boolean.valueOf(this.f28485c));
        linkedHashMap.put("collation", this.f28486d);
        linkedHashMap.put("numeric", Boolean.valueOf(this.f28487e));
        linkedHashMap.put("caseFirst", this.f28488f.toString());
        return linkedHashMap;
    }
}
