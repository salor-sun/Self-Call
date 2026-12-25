package p291u9;

import Ma.r;
import Na.N;
import Na.X;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p026bb.n;
import p111hb.f;
import p294uc.i;
import p294uc.l;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f43627a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f43628b = X.g("token", "apikey", "secret", "jws", "receipt", "dataandroid", "signatureandroid", "userid", "password", "bearer");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f43629c = X.g("auth", "authorization", "authheader");

    private g() {
    }

    private final Object e(Object obj) {
        if (obj == null || obj == JSONObject.NULL) {
            return null;
        }
        if (obj instanceof String) {
            return f((String) obj);
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            n.f(itKeys, "keys(...)");
            i iVarG = l.g(itKeys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : iVarG) {
                linkedHashMap.put(obj2, jSONObject.opt((String) obj2));
            }
            return g(linkedHashMap);
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            f fVarQ = p111hb.g.q(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator it = fVarQ.iterator();
            while (it.hasNext()) {
                Object objE = f43627a.e(jSONArray.opt(((N) it).nextInt()));
                if (objE != null) {
                    arrayList.add(objE);
                }
            }
            return arrayList;
        }
        if (obj instanceof Map) {
            return g((Map) obj);
        }
        if (obj instanceof List) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((Iterable) obj).iterator();
            while (it2.hasNext()) {
                Object objE2 = f43627a.e(it2.next());
                if (objE2 != null) {
                    arrayList2.add(objE2);
                }
            }
            return arrayList2;
        }
        if (!(obj instanceof Object[])) {
            return obj;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : (Object[]) obj) {
            Object objE3 = f43627a.e(obj3);
            if (objE3 != null) {
                arrayList3.add(objE3);
            }
        }
        return arrayList3;
    }

    private final Object f(String str) {
        Object objB;
        Object objE;
        Object jSONObject;
        String string = q.f1(str).toString();
        try {
            Ma.q.a aVar = Ma.q.f10928r;
            Character chK1 = q.k1(string);
            if (chK1 != null && chK1.charValue() == '{') {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = (chK1 != null && chK1.charValue() == '[') ? new JSONArray(string) : null;
            }
            objB = Ma.q.b(jSONObject);
        } catch (Throwable th) {
            Ma.q.a aVar2 = Ma.q.f10928r;
            objB = Ma.q.b(r.a(th));
        }
        Object obj = Ma.q.f(objB) ? null : objB;
        return (obj == null || (objE = e(obj)) == null) ? str : objE;
    }

    private final Map g(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String str = key instanceof String ? (String) key : null;
            if (str != null) {
                if (h(str)) {
                    linkedHashMap.put(str, "hidden");
                } else {
                    linkedHashMap.put(str, e(value));
                }
            }
        }
        return linkedHashMap;
    }

    private static final boolean h(String str) throws IOException {
        Locale locale = Locale.ROOT;
        n.f(locale, "ROOT");
        String lowerCase = str.toLowerCase(locale);
        n.f(lowerCase, "toLowerCase(...)");
        StringBuilder sb2 = new StringBuilder();
        int length = lowerCase.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = lowerCase.charAt(i10);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        Set set = f43628b;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (q.T(string, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
        }
        return f43629c.contains(string);
    }

    public final void a(String str) {
        n.g(str, "message");
        if (Log.isLoggable("ExpoIap", 3)) {
            Log.d("ExpoIap", str);
        }
    }

    public final void b(String str, Throwable th) {
        n.g(str, "name");
        n.g(th, "error");
        Log.e("ExpoIap", str + " failed: " + th.getLocalizedMessage(), th);
    }

    public final void c(String str, Object obj) {
        n.g(str, "name");
        a(str + " payload: " + i(obj));
    }

    public final void d(String str, Object obj) {
        n.g(str, "name");
        a(str + " result: " + i(obj));
    }

    public final String i(Object obj) {
        Object objE = e(obj);
        if (objE == null) {
            return "null";
        }
        if (objE instanceof String) {
            return (String) objE;
        }
        if ((objE instanceof Number) || (objE instanceof Boolean)) {
            return objE.toString();
        }
        if (objE instanceof Map) {
            String string = new JSONObject((Map) objE).toString();
            n.f(string, "toString(...)");
            return string;
        }
        if (!(objE instanceof List)) {
            return objE.toString();
        }
        String string2 = new JSONArray((Collection) objE).toString();
        n.f(string2, "toString(...)");
        return string2;
    }

    public final void j(String str) {
        n.g(str, "message");
        Log.w("ExpoIap", str);
    }
}
