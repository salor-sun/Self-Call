package Qb;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13837a;

        static {
            int[] iArr = new int[k.values().length];
            try {
                iArr[k.BEGINNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k.AFTER_DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13837a = iArr;
        }
    }

    public static final Object a(c cVar, Map map) {
        Object next;
        n.g(cVar, "<this>");
        n.g(map, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            c cVar2 = (c) entry.getKey();
            if (n.c(cVar, cVar2) || b(cVar, cVar2)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return null;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int length = g((c) ((Map.Entry) next).getKey(), cVar).a().length();
                do {
                    Object next2 = it.next();
                    int length2 = g((c) ((Map.Entry) next2).getKey(), cVar).a().length();
                    if (length > length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return entry2.getValue();
        }
        return null;
    }

    public static final boolean b(c cVar, c cVar2) {
        n.g(cVar, "<this>");
        n.g(cVar2, "packageName");
        return n.c(f(cVar), cVar2);
    }

    public static final boolean c(c cVar, c cVar2) {
        n.g(cVar, "<this>");
        n.g(cVar2, "packageName");
        if (n.c(cVar, cVar2) || cVar2.c()) {
            return true;
        }
        return d(cVar.a(), cVar2.a());
    }

    private static final boolean d(String str, String str2) {
        return q.N(str, str2, false, 2, null) && str.charAt(str2.length()) == '.';
    }

    public static final boolean e(String str) {
        if (str == null) {
            return false;
        }
        k kVar = k.BEGINNING;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            int i11 = a.f13837a[kVar.ordinal()];
            if (i11 == 1 || i11 == 2) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    return false;
                }
                kVar = k.MIDDLE;
            } else {
                if (i11 != 3) {
                    throw new Ma.n();
                }
                if (cCharAt == '.') {
                    kVar = k.AFTER_DOT;
                } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                    return false;
                }
            }
        }
        return kVar != k.AFTER_DOT;
    }

    public static final c f(c cVar) {
        n.g(cVar, "<this>");
        if (cVar.c()) {
            return null;
        }
        return cVar.d();
    }

    public static final c g(c cVar, c cVar2) {
        n.g(cVar, "<this>");
        n.g(cVar2, "prefix");
        if (!c(cVar, cVar2) || cVar2.c()) {
            return cVar;
        }
        if (n.c(cVar, cVar2)) {
            return c.f13827d;
        }
        String strSubstring = cVar.a().substring(cVar2.a().length() + 1);
        n.f(strSubstring, "substring(...)");
        return new c(strSubstring);
    }
}
