package com.facebook.hermes.intl;

import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class DateTimeFormat {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f28495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f28496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f28497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f28498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f28499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b.g f28500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b.e f28501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b.m f28502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b.d f28503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b.n f28504m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b.i f28505n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b.c f28506o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b.f f28507p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b.h f28508q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b.j f28509r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private b.l f28510s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b.EnumC0387b f28511t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b.k f28512u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Y4.b f28493b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Y4.b f28494c = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f28513v = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f28492a = new i();

    public DateTimeFormat(List<String> list, Map<String, Object> map) throws Y4.f {
        c(list, map);
        this.f28492a.h(this.f28493b, this.f28495d ? "" : this.f28496e, this.f28497f ? "" : this.f28498g, this.f28501j, this.f28502k, this.f28503l, this.f28504m, this.f28505n, this.f28506o, this.f28507p, this.f28508q, this.f28509r, this.f28510s, this.f28500i, this.f28513v, this.f28511t, this.f28512u, this.f28499h);
    }

    private Object a() {
        return this.f28492a.g(this.f28493b);
    }

    private Object b(Object obj, String str, String str2) throws Y4.f {
        if (!Y4.d.l(obj)) {
            throw new Y4.f("Invalid options object !");
        }
        boolean z10 = true;
        if (str.equals("date") || str.equals("any")) {
            String[] strArr = {"weekday", "year", "month", "day"};
            for (int i10 = 0; i10 < 4; i10++) {
                if (!Y4.d.n(Y4.d.a(obj, strArr[i10]))) {
                    z10 = false;
                }
            }
        }
        if (str.equals("time") || str.equals("any")) {
            String[] strArr2 = {"hour", "minute", "second"};
            for (int i11 = 0; i11 < 3; i11++) {
                if (!Y4.d.n(Y4.d.a(obj, strArr2[i11]))) {
                    z10 = false;
                }
            }
        }
        if (!Y4.d.n(Y4.d.a(obj, "dateStyle")) || !Y4.d.n(Y4.d.a(obj, "timeStyle"))) {
            z10 = false;
        }
        if (z10 && (str2.equals("date") || str2.equals("all"))) {
            String[] strArr3 = {"year", "month", "day"};
            for (int i12 = 0; i12 < 3; i12++) {
                Y4.d.c(obj, strArr3[i12], "numeric");
            }
        }
        if (z10 && (str2.equals("time") || str2.equals("all"))) {
            String[] strArr4 = {"hour", "minute", "second"};
            for (int i13 = 0; i13 < 3; i13++) {
                Y4.d.c(obj, strArr4[i13], "numeric");
            }
        }
        return obj;
    }

    private void c(List list, Map map) throws Y4.f {
        List listAsList = Arrays.asList("ca", "nu", "hc");
        Object objB = b(map, "any", "date");
        Object objQ = Y4.d.q();
        g.a aVar = g.a.STRING;
        Y4.d.c(objQ, "localeMatcher", g.c(objB, "localeMatcher", aVar, Y4.a.f18866a, "best fit"));
        Object objC = g.c(objB, "calendar", aVar, Y4.d.d(), Y4.d.d());
        if (!Y4.d.n(objC) && !d(Y4.d.h(objC))) {
            throw new Y4.f("Invalid calendar option !");
        }
        Y4.d.c(objQ, "ca", objC);
        Object objC2 = g.c(objB, "numberingSystem", aVar, Y4.d.d(), Y4.d.d());
        if (!Y4.d.n(objC2) && !d(Y4.d.h(objC2))) {
            throw new Y4.f("Invalid numbering system !");
        }
        Y4.d.c(objQ, "nu", objC2);
        Object objC3 = g.c(objB, "hour12", g.a.BOOLEAN, Y4.d.d(), Y4.d.d());
        Object objC4 = g.c(objB, "hourCycle", aVar, new String[]{"h11", "h12", "h23", "h24"}, Y4.d.d());
        if (!Y4.d.n(objC3)) {
            objC4 = Y4.d.b();
        }
        Y4.d.c(objQ, "hc", objC4);
        HashMap mapA = f.a(list, objQ, listAsList);
        Y4.b bVar = (Y4.b) Y4.d.g(mapA).get("locale");
        this.f28493b = bVar;
        this.f28494c = bVar.d();
        Object objA = Y4.d.a(mapA, "ca");
        if (Y4.d.j(objA)) {
            this.f28495d = true;
            this.f28496e = this.f28492a.d(this.f28493b);
        } else {
            this.f28495d = false;
            this.f28496e = Y4.d.h(objA);
        }
        Object objA2 = Y4.d.a(mapA, "nu");
        if (Y4.d.j(objA2)) {
            this.f28497f = true;
            this.f28498g = this.f28492a.c(this.f28493b);
        } else {
            this.f28497f = false;
            this.f28498g = Y4.d.h(objA2);
        }
        Object objA3 = Y4.d.a(mapA, "hc");
        Object objA4 = Y4.d.a(objB, "timeZone");
        this.f28513v = Y4.d.n(objA4) ? a() : e(objA4.toString());
        this.f28501j = (b.e) g.d(b.e.class, Y4.d.h(g.c(objB, "formatMatcher", aVar, new String[]{"basic", "best fit"}, "best fit")));
        this.f28502k = (b.m) g.d(b.m.class, g.c(objB, "weekday", aVar, new String[]{"long", "short", "narrow"}, Y4.d.d()));
        this.f28503l = (b.d) g.d(b.d.class, g.c(objB, "era", aVar, new String[]{"long", "short", "narrow"}, Y4.d.d()));
        this.f28504m = (b.n) g.d(b.n.class, g.c(objB, "year", aVar, new String[]{"numeric", "2-digit"}, Y4.d.d()));
        this.f28505n = (b.i) g.d(b.i.class, g.c(objB, "month", aVar, new String[]{"numeric", "2-digit", "long", "short", "narrow"}, Y4.d.d()));
        this.f28506o = (b.c) g.d(b.c.class, g.c(objB, "day", aVar, new String[]{"numeric", "2-digit"}, Y4.d.d()));
        Object objC5 = g.c(objB, "hour", aVar, new String[]{"numeric", "2-digit"}, Y4.d.d());
        this.f28507p = (b.f) g.d(b.f.class, objC5);
        this.f28508q = (b.h) g.d(b.h.class, g.c(objB, "minute", aVar, new String[]{"numeric", "2-digit"}, Y4.d.d()));
        this.f28509r = (b.j) g.d(b.j.class, g.c(objB, "second", aVar, new String[]{"numeric", "2-digit"}, Y4.d.d()));
        this.f28510s = (b.l) g.d(b.l.class, g.c(objB, "timeZoneName", aVar, new String[]{"long", "longOffset", "longGeneric", "short", "shortOffset", "shortGeneric"}, Y4.d.d()));
        this.f28511t = (b.EnumC0387b) g.d(b.EnumC0387b.class, g.c(objB, "dateStyle", aVar, new String[]{"full", "long", "medium", "short"}, Y4.d.d()));
        Object objC6 = g.c(objB, "timeStyle", aVar, new String[]{"full", "long", "medium", "short"}, Y4.d.d());
        this.f28512u = (b.k) g.d(b.k.class, objC6);
        if (Y4.d.n(objC5) && Y4.d.n(objC6)) {
            this.f28500i = b.g.UNDEFINED;
        } else {
            b.g gVarE = this.f28492a.e(this.f28493b);
            b.g gVar = Y4.d.j(objA3) ? gVarE : (b.g) g.d(b.g.class, objA3);
            if (!Y4.d.n(objC3)) {
                if (Y4.d.e(objC3)) {
                    gVar = b.g.H11;
                    if (gVarE != gVar && gVarE != b.g.H23) {
                        gVar = b.g.H12;
                    }
                } else {
                    gVar = (gVarE == b.g.H11 || gVarE == b.g.H23) ? b.g.H23 : b.g.H24;
                }
            }
            this.f28500i = gVar;
        }
        this.f28499h = objC3;
    }

    private boolean d(String str) {
        return Y4.c.e(str, 0, str.length() - 1);
    }

    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        String strH = Y4.d.h(g.c(map, "localeMatcher", g.a.STRING, Y4.a.f18866a, "best fit"));
        String[] strArr = new String[list.size()];
        return strH.equals("best fit") ? Arrays.asList(e.d((String[]) list.toArray(strArr))) : Arrays.asList(e.h((String[]) list.toArray(strArr)));
    }

    public String e(String str) throws Y4.f {
        for (String str2 : TimeZone.getAvailableIDs()) {
            if (f(str2).equals(f(str))) {
                return str2;
            }
        }
        throw new Y4.f("Invalid timezone name!");
    }

    public String f(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 'A' || cCharAt > 'Z') {
                sb2.append(cCharAt);
            } else {
                sb2.append((char) (cCharAt + ' '));
            }
        }
        return sb2.toString();
    }

    public String format(double d10) {
        return this.f28492a.b(d10);
    }

    public List<Map<String, String>> formatToParts(double d10) {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator attributedCharacterIteratorA = this.f28492a.a(d10);
        StringBuilder sb2 = new StringBuilder();
        for (char cFirst = attributedCharacterIteratorA.first(); cFirst != 65535; cFirst = attributedCharacterIteratorA.next()) {
            sb2.append(cFirst);
            if (attributedCharacterIteratorA.getIndex() + 1 == attributedCharacterIteratorA.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = attributedCharacterIteratorA.getAttributes().keySet().iterator();
                String strF = it.hasNext() ? this.f28492a.f(it.next(), sb2.toString()) : "literal";
                String string = sb2.toString();
                sb2.setLength(0);
                HashMap map = new HashMap();
                map.put("type", strF);
                map.put("value", string);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f28494c.g());
        linkedHashMap.put("numberingSystem", this.f28498g);
        linkedHashMap.put("calendar", this.f28496e);
        linkedHashMap.put("timeZone", this.f28513v);
        b.g gVar = this.f28500i;
        if (gVar != b.g.UNDEFINED) {
            linkedHashMap.put("hourCycle", gVar.toString());
            b.g gVar2 = this.f28500i;
            if (gVar2 == b.g.H11 || gVar2 == b.g.H12) {
                linkedHashMap.put("hour12", Boolean.TRUE);
            } else {
                linkedHashMap.put("hour12", Boolean.FALSE);
            }
        }
        b.m mVar = this.f28502k;
        if (mVar != b.m.UNDEFINED) {
            linkedHashMap.put("weekday", mVar.toString());
        }
        b.d dVar = this.f28503l;
        if (dVar != b.d.UNDEFINED) {
            linkedHashMap.put("era", dVar.toString());
        }
        b.n nVar = this.f28504m;
        if (nVar != b.n.UNDEFINED) {
            linkedHashMap.put("year", nVar.toString());
        }
        b.i iVar = this.f28505n;
        if (iVar != b.i.UNDEFINED) {
            linkedHashMap.put("month", iVar.toString());
        }
        b.c cVar = this.f28506o;
        if (cVar != b.c.UNDEFINED) {
            linkedHashMap.put("day", cVar.toString());
        }
        b.f fVar = this.f28507p;
        if (fVar != b.f.UNDEFINED) {
            linkedHashMap.put("hour", fVar.toString());
        }
        b.h hVar = this.f28508q;
        if (hVar != b.h.UNDEFINED) {
            linkedHashMap.put("minute", hVar.toString());
        }
        b.j jVar = this.f28509r;
        if (jVar != b.j.UNDEFINED) {
            linkedHashMap.put("second", jVar.toString());
        }
        b.l lVar = this.f28510s;
        if (lVar != b.l.UNDEFINED) {
            linkedHashMap.put("timeZoneName", lVar.toString());
        }
        b.EnumC0387b enumC0387b = this.f28511t;
        if (enumC0387b != b.EnumC0387b.UNDEFINED) {
            linkedHashMap.put("dateStyle", enumC0387b.toString());
        }
        b.k kVar = this.f28512u;
        if (kVar != b.k.UNDEFINED) {
            linkedHashMap.put("timeStyle", kVar.toString());
        }
        return linkedHashMap;
    }
}
