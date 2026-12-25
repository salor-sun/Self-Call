package Hc;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: Hc.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0924h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f6926b;

    public C0924h(String str, Map map) {
        String lowerCase;
        p026bb.n.g(str, "scheme");
        p026bb.n.g(map, "authParams");
        this.f6925a = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str2 != null) {
                Locale locale = Locale.US;
                p026bb.n.f(locale, "US");
                lowerCase = str2.toLowerCase(locale);
                p026bb.n.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, str3);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        p026bb.n.f(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f6926b = mapUnmodifiableMap;
    }

    public final Charset a() {
        String str = (String) this.f6926b.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                p026bb.n.f(charsetForName, "forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        p026bb.n.f(charset, "ISO_8859_1");
        return charset;
    }

    public final String b() {
        return (String) this.f6926b.get("realm");
    }

    public final String c() {
        return this.f6925a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0924h)) {
            return false;
        }
        C0924h c0924h = (C0924h) obj;
        return p026bb.n.c(c0924h.f6925a, this.f6925a) && p026bb.n.c(c0924h.f6926b, this.f6926b);
    }

    public int hashCode() {
        return ((899 + this.f6925a.hashCode()) * 31) + this.f6926b.hashCode();
    }

    public String toString() {
        return this.f6925a + " authParams=" + this.f6926b;
    }
}
