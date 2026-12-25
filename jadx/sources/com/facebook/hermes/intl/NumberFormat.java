package com.facebook.hermes.intl;

import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NumberFormat {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static String[] f28514v = {"acre", "bit", "byte", "celsius", "centimeter", "day", "degree", "fahrenheit", "fluid-ounce", "foot", "gallon", "gigabit", "gigabyte", "gram", "hectare", "hour", "inch", "kilobit", "kilobyte", "kilogram", "kilometer", "liter", "megabit", "megabyte", "meter", "mile", "mile-scandinavian", "milliliter", "millimeter", "millisecond", "minute", "month", "ounce", "percent", "petabyte", "pound", "second", "stone", "terabit", "terabyte", "week", "yard", "year"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c.h f28515a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c.i f28520f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c.f f28527m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f28530p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c.b f28533s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28516b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c.EnumC0388c f28517c = c.EnumC0388c.SYMBOL;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c.d f28518d = c.d.STANDARD;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f28519e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f28521g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f28522h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f28523i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f28524j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f28525k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f28526l = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c.g f28528n = c.g.AUTO;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f28531q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c.e f28532r = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Y4.b f28534t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Y4.b f28535u = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f28529o = new j();

    public NumberFormat(List<String> list, Map<String, Object> map) throws Y4.f {
        a(list, map);
        this.f28529o.e(this.f28534t, this.f28530p ? "" : this.f28531q, this.f28515a, this.f28518d, this.f28532r, this.f28533s).d(this.f28516b, this.f28517c).h(this.f28521g).g(this.f28522h).f(this.f28527m, this.f28525k, this.f28526l).i(this.f28527m, this.f28523i, this.f28524j).k(this.f28528n).j(this.f28519e, this.f28520f);
    }

    private void a(List list, Map map) throws Y4.f {
        Object objP;
        Object objP2;
        Object objQ = Y4.d.q();
        g.a aVar = g.a.STRING;
        Y4.d.c(objQ, "localeMatcher", g.c(map, "localeMatcher", aVar, Y4.a.f18866a, "best fit"));
        Object objC = g.c(map, "numberingSystem", aVar, Y4.d.d(), Y4.d.d());
        if (!Y4.d.n(objC) && !b(Y4.d.h(objC))) {
            throw new Y4.f("Invalid numbering system !");
        }
        Y4.d.c(objQ, "nu", objC);
        HashMap mapA = f.a(list, objQ, Collections.singletonList("nu"));
        Y4.b bVar = (Y4.b) Y4.d.g(mapA).get("locale");
        this.f28534t = bVar;
        this.f28535u = bVar.d();
        Object objA = Y4.d.a(mapA, "nu");
        if (Y4.d.j(objA)) {
            this.f28530p = true;
            this.f28531q = this.f28529o.c(this.f28534t);
        } else {
            this.f28530p = false;
            this.f28531q = Y4.d.h(objA);
        }
        h(map);
        if (this.f28515a == c.h.CURRENCY) {
            double dN = j.n(this.f28516b);
            objP = Y4.d.p(dN);
            objP2 = Y4.d.p(dN);
        } else {
            objP = Y4.d.p(0.0d);
            objP2 = this.f28515a == c.h.PERCENT ? Y4.d.p(0.0d) : Y4.d.p(3.0d);
        }
        this.f28532r = (c.e) g.d(c.e.class, Y4.d.h(g.c(map, "notation", aVar, new String[]{"standard", "scientific", "engineering", "compact"}, "standard")));
        g(map, objP, objP2);
        Object objC2 = g.c(map, "compactDisplay", aVar, new String[]{"short", "long"}, "short");
        if (this.f28532r == c.e.COMPACT) {
            this.f28533s = (c.b) g.d(c.b.class, Y4.d.h(objC2));
        }
        this.f28521g = Y4.d.e(g.c(map, "useGrouping", g.a.BOOLEAN, Y4.d.d(), Y4.d.o(true)));
        this.f28528n = (c.g) g.d(c.g.class, Y4.d.h(g.c(map, "signDisplay", aVar, new String[]{"auto", "never", "always", "exceptZero"}, "auto")));
    }

    private boolean b(String str) {
        return Y4.c.e(str, 0, str.length() - 1);
    }

    private boolean c(String str) {
        return Arrays.binarySearch(f28514v, str) >= 0;
    }

    private boolean d(String str) {
        return f(str).matches("^[A-Z][A-Z][A-Z]$");
    }

    private boolean e(String str) {
        if (c(str)) {
            return true;
        }
        int iIndexOf = str.indexOf("-per-");
        return iIndexOf >= 0 && str.indexOf("-per-", iIndexOf + 1) < 0 && c(str.substring(0, iIndexOf)) && c(str.substring(iIndexOf + 5));
    }

    private String f(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 'a' || cCharAt > 'z') {
                sb2.append(cCharAt);
            } else {
                sb2.append((char) (cCharAt - ' '));
            }
        }
        return sb2.toString();
    }

    private void g(Map map, Object obj, Object obj2) throws Y4.f {
        Object objB = g.b(map, "minimumIntegerDigits", Y4.d.p(1.0d), Y4.d.p(21.0d), Y4.d.p(1.0d));
        Object objA = Y4.d.a(map, "minimumFractionDigits");
        Object objA2 = Y4.d.a(map, "maximumFractionDigits");
        Object objA3 = Y4.d.a(map, "minimumSignificantDigits");
        Object objA4 = Y4.d.a(map, "maximumSignificantDigits");
        this.f28522h = (int) Math.floor(Y4.d.f(objB));
        if (!Y4.d.n(objA3) || !Y4.d.n(objA4)) {
            this.f28527m = c.f.SIGNIFICANT_DIGITS;
            Object objA5 = g.a("minimumSignificantDigits", objA3, Y4.d.p(1.0d), Y4.d.p(21.0d), Y4.d.p(1.0d));
            Object objA6 = g.a("maximumSignificantDigits", objA4, objA5, Y4.d.p(21.0d), Y4.d.p(21.0d));
            this.f28525k = (int) Math.floor(Y4.d.f(objA5));
            this.f28526l = (int) Math.floor(Y4.d.f(objA6));
            return;
        }
        if (Y4.d.n(objA) && Y4.d.n(objA2)) {
            c.e eVar = this.f28532r;
            if (eVar == c.e.COMPACT) {
                this.f28527m = c.f.COMPACT_ROUNDING;
                return;
            }
            if (eVar == c.e.ENGINEERING) {
                this.f28527m = c.f.FRACTION_DIGITS;
                this.f28524j = 5;
                return;
            } else {
                this.f28527m = c.f.FRACTION_DIGITS;
                this.f28523i = (int) Math.floor(Y4.d.f(obj));
                this.f28524j = (int) Math.floor(Y4.d.f(obj2));
                return;
            }
        }
        this.f28527m = c.f.FRACTION_DIGITS;
        Object objA7 = g.a("minimumFractionDigits", objA, Y4.d.p(0.0d), Y4.d.p(20.0d), Y4.d.d());
        Object objA8 = g.a("maximumFractionDigits", objA2, Y4.d.p(0.0d), Y4.d.p(20.0d), Y4.d.d());
        if (Y4.d.n(objA7)) {
            objA7 = Y4.d.p(Math.min(Y4.d.f(obj), Y4.d.f(objA8)));
        } else if (Y4.d.n(objA8)) {
            objA8 = Y4.d.p(Math.max(Y4.d.f(obj2), Y4.d.f(objA7)));
        } else if (Y4.d.f(objA7) > Y4.d.f(objA8)) {
            throw new Y4.f("minimumFractionDigits is greater than maximumFractionDigits");
        }
        this.f28523i = (int) Math.floor(Y4.d.f(objA7));
        this.f28524j = (int) Math.floor(Y4.d.f(objA8));
    }

    private void h(Map map) throws Y4.f {
        g.a aVar = g.a.STRING;
        this.f28515a = (c.h) g.d(c.h.class, Y4.d.h(g.c(map, "style", aVar, new String[]{"decimal", "percent", "currency", "unit"}, "decimal")));
        Object objC = g.c(map, "currency", aVar, Y4.d.d(), Y4.d.d());
        if (Y4.d.n(objC)) {
            if (this.f28515a == c.h.CURRENCY) {
                throw new Y4.f("Expected currency style !");
            }
        } else if (!d(Y4.d.h(objC))) {
            throw new Y4.f("Malformed currency code !");
        }
        Object objC2 = g.c(map, "currencyDisplay", aVar, new String[]{"symbol", "narrowSymbol", "code", "name"}, "symbol");
        Object objC3 = g.c(map, "currencySign", aVar, new String[]{"accounting", "standard"}, "standard");
        Object objC4 = g.c(map, "unit", aVar, Y4.d.d(), Y4.d.d());
        if (Y4.d.n(objC4)) {
            if (this.f28515a == c.h.UNIT) {
                throw new Y4.f("Expected unit !");
            }
        } else if (!e(Y4.d.h(objC4))) {
            throw new Y4.f("Malformed unit identifier !");
        }
        Object objC5 = g.c(map, "unitDisplay", aVar, new String[]{"long", "short", "narrow"}, "short");
        c.h hVar = this.f28515a;
        if (hVar == c.h.CURRENCY) {
            this.f28516b = f(Y4.d.h(objC));
            this.f28517c = (c.EnumC0388c) g.d(c.EnumC0388c.class, Y4.d.h(objC2));
            this.f28518d = (c.d) g.d(c.d.class, Y4.d.h(objC3));
        } else if (hVar == c.h.UNIT) {
            this.f28519e = Y4.d.h(objC4);
            this.f28520f = (c.i) g.d(c.i.class, Y4.d.h(objC5));
        }
    }

    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        String strH = Y4.d.h(g.c(map, "localeMatcher", g.a.STRING, Y4.a.f18866a, "best fit"));
        String[] strArr = new String[list.size()];
        return strH.equals("best fit") ? Arrays.asList(e.d((String[]) list.toArray(strArr))) : Arrays.asList(e.h((String[]) list.toArray(strArr)));
    }

    public String format(double d10) {
        return this.f28529o.b(d10);
    }

    public List<Map<String, String>> formatToParts(double d10) {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator attributedCharacterIteratorA = this.f28529o.a(d10);
        StringBuilder sb2 = new StringBuilder();
        for (char cFirst = attributedCharacterIteratorA.first(); cFirst != 65535; cFirst = attributedCharacterIteratorA.next()) {
            sb2.append(cFirst);
            if (attributedCharacterIteratorA.getIndex() + 1 == attributedCharacterIteratorA.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = attributedCharacterIteratorA.getAttributes().keySet().iterator();
                String strL = it.hasNext() ? this.f28529o.l(it.next(), d10) : "literal";
                String string = sb2.toString();
                sb2.setLength(0);
                HashMap map = new HashMap();
                map.put("type", strL);
                map.put("value", string);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f28535u.g());
        linkedHashMap.put("numberingSystem", this.f28531q);
        linkedHashMap.put("style", this.f28515a.toString());
        c.h hVar = this.f28515a;
        if (hVar == c.h.CURRENCY) {
            linkedHashMap.put("currency", this.f28516b);
            linkedHashMap.put("currencyDisplay", this.f28517c.toString());
            linkedHashMap.put("currencySign", this.f28518d.toString());
        } else if (hVar == c.h.UNIT) {
            linkedHashMap.put("unit", this.f28519e);
            linkedHashMap.put("unitDisplay", this.f28520f.toString());
        }
        int i10 = this.f28522h;
        if (i10 != -1) {
            linkedHashMap.put("minimumIntegerDigits", Integer.valueOf(i10));
        }
        c.f fVar = this.f28527m;
        if (fVar == c.f.SIGNIFICANT_DIGITS) {
            int i11 = this.f28526l;
            if (i11 != -1) {
                linkedHashMap.put("maximumSignificantDigits", Integer.valueOf(i11));
            }
            int i12 = this.f28525k;
            if (i12 != -1) {
                linkedHashMap.put("minimumSignificantDigits", Integer.valueOf(i12));
            }
        } else if (fVar == c.f.FRACTION_DIGITS) {
            int i13 = this.f28523i;
            if (i13 != -1) {
                linkedHashMap.put("minimumFractionDigits", Integer.valueOf(i13));
            }
            int i14 = this.f28524j;
            if (i14 != -1) {
                linkedHashMap.put("maximumFractionDigits", Integer.valueOf(i14));
            }
        }
        linkedHashMap.put("useGrouping", Boolean.valueOf(this.f28521g));
        linkedHashMap.put("notation", this.f28532r.toString());
        if (this.f28532r == c.e.COMPACT) {
            linkedHashMap.put("compactDisplay", this.f28533s.toString());
        }
        linkedHashMap.put("signDisplay", this.f28528n.toString());
        return linkedHashMap;
    }
}
