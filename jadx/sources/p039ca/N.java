package p039ca;

import Ma.D;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import Z9.b;
import Z9.c;
import Za.a;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.io.File;
import java.lang.annotation.Annotation;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import p026bb.E;
import p026bb.n;
import p125ib.g;
import p125ib.j;
import p125ib.m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class N {
    public static final void a(WritableArray writableArray, Object obj) {
        n.g(writableArray, "<this>");
        if (obj == null || (obj instanceof D)) {
            writableArray.pushNull();
            return;
        }
        if (obj instanceof ReadableArray) {
            writableArray.pushArray((ReadableArray) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            writableArray.pushMap((ReadableMap) obj);
            return;
        }
        if (obj instanceof String) {
            writableArray.pushString((String) obj);
            return;
        }
        if (obj instanceof Integer) {
            writableArray.pushInt(((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableArray.pushLong(((Number) obj).longValue());
            return;
        }
        if (obj instanceof Number) {
            writableArray.pushDouble(((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof Boolean) {
            writableArray.pushBoolean(((Boolean) obj).booleanValue());
            return;
        }
        throw new IllegalArgumentException("Could not put '" + obj.getClass() + "' to WritableArray");
    }

    public static final void b(WritableMap writableMap, String str, Object obj) {
        n.g(writableMap, "<this>");
        n.g(str, "key");
        if (obj == null || (obj instanceof D)) {
            writableMap.putNull(str);
            return;
        }
        if (obj instanceof ReadableArray) {
            writableMap.putArray(str, (ReadableArray) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            writableMap.putMap(str, (ReadableMap) obj);
            return;
        }
        if (obj instanceof String) {
            writableMap.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            writableMap.putInt(str, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableMap.putLong(str, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Number) {
            writableMap.putDouble(str, ((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof Boolean) {
            writableMap.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        throw new IllegalArgumentException("Could not put '" + obj.getClass() + "' to WritableMap");
    }

    public static final WritableArray c(Collection collection, M.a aVar) {
        n.g(collection, "<this>");
        n.g(aVar, "containerProvider");
        WritableArray writableArrayA = aVar.a();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            a(writableArrayA, M.f27847a.c(it.next(), aVar));
        }
        return writableArrayA;
    }

    public static final WritableArray d(Pair pair, M.a aVar) {
        n.g(pair, "<this>");
        n.g(aVar, "containerProvider");
        WritableArray writableArrayA = aVar.a();
        M m10 = M.f27847a;
        Object objC = m10.c(pair.c(), aVar);
        Object objC2 = m10.c(pair.d(), aVar);
        a(writableArrayA, objC);
        a(writableArrayA, objC2);
        return writableArrayA;
    }

    public static final WritableArray e(double[] dArr, M.a aVar) {
        n.g(dArr, "<this>");
        n.g(aVar, "containerProvider");
        WritableArray writableArrayA = aVar.a();
        for (double d10 : dArr) {
            writableArrayA.pushDouble(d10);
        }
        return writableArrayA;
    }

    public static final WritableArray f(float[] fArr, M.a aVar) {
        n.g(fArr, "<this>");
        n.g(aVar, "containerProvider");
        WritableArray writableArrayA = aVar.a();
        for (float f10 : fArr) {
            writableArrayA.pushDouble(f10);
        }
        return writableArrayA;
    }

    public static final WritableArray g(int[] iArr, M.a aVar) {
        n.g(iArr, "<this>");
        n.g(aVar, "containerProvider");
        WritableArray writableArrayA = aVar.a();
        for (int i10 : iArr) {
            writableArrayA.pushInt(i10);
        }
        return writableArrayA;
    }

    public static final WritableArray h(long[] jArr, M.a aVar) {
        n.g(jArr, "<this>");
        n.g(aVar, "containerProvider");
        WritableArray writableArrayA = aVar.a();
        for (long j10 : jArr) {
            writableArrayA.pushLong(j10);
        }
        return writableArrayA;
    }

    public static final WritableArray i(Object[] objArr, M.a aVar) {
        n.g(objArr, "<this>");
        n.g(aVar, "containerProvider");
        WritableArray writableArrayA = aVar.a();
        for (Object obj : objArr) {
            a(writableArrayA, M.f27847a.c(obj, aVar));
        }
        return writableArrayA;
    }

    public static final WritableArray j(boolean[] zArr, M.a aVar) {
        n.g(zArr, "<this>");
        n.g(aVar, "containerProvider");
        WritableArray writableArrayA = aVar.a();
        for (boolean z10 : zArr) {
            writableArrayA.pushBoolean(z10);
        }
        return writableArrayA;
    }

    public static final WritableMap k(c cVar, M.a aVar) {
        Object next;
        n.g(cVar, "<this>");
        n.g(aVar, "containerProvider");
        WritableMap writableMapB = aVar.b();
        Collection<m> collectionC = p139jb.c.c(a.e(cVar.getClass()));
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collectionC, 10));
        for (m mVar : collectionC) {
            Iterator it = mVar.getAnnotations().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((Annotation) next) instanceof b));
            b bVar = (b) next;
            if (bVar != null) {
                String strKey = bVar.key();
                String name = n.c(strKey, "") ? null : strKey;
                if (name == null) {
                    name = mVar.getName();
                }
                p153kb.a.b(mVar, true);
                b(writableMapB, name, M.f27847a.c(mVar.get(cVar), aVar));
            }
            arrayList.add(D.f10906a);
        }
        return writableMapB;
    }

    public static final WritableMap l(Bundle bundle, M.a aVar) {
        n.g(bundle, "<this>");
        n.g(aVar, "containerProvider");
        WritableMap writableMapB = aVar.b();
        for (String str : bundle.keySet()) {
            Object objC = M.f27847a.c(bundle.get(str), aVar);
            n.d(str);
            b(writableMapB, str, objC);
        }
        return writableMapB;
    }

    public static final WritableMap m(Map map, M.a aVar) {
        n.g(map, "<this>");
        n.g(aVar, "containerProvider");
        WritableMap writableMapB = aVar.b();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            b(writableMapB, String.valueOf(key), M.f27847a.c(entry.getValue(), aVar));
        }
        return writableMapB;
    }

    public static final Object n(Enum r10) {
        n.g(r10, "<this>");
        g gVarD = p139jb.c.d(E.b(r10.getClass()));
        if (gVarD == null) {
            throw new IllegalArgumentException("Cannot convert enum without the primary constructor to js value");
        }
        if (gVarD.b().isEmpty()) {
            return r10.name();
        }
        if (gVarD.b().size() != 1) {
            throw new IllegalStateException("Enum '" + r10.getClass() + "' cannot be used as return type (incompatible with JS)");
        }
        String name = ((j) AbstractC1199u.j0(gVarD.b())).getName();
        n.d(name);
        for (Object obj : p139jb.c.b(E.b(r10.getClass()))) {
            if (n.c(((m) obj).getName(), name)) {
                n.e(obj, "null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Enum<*>, *>");
                return ((m) obj).get(r10);
            }
        }
        obj = null;
        n.e(obj, "null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Enum<*>, *>");
        return ((m) obj).get(r10);
    }

    public static final String o(Uri uri) {
        n.g(uri, "<this>");
        String string = uri.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public static final String p(File file) {
        n.g(file, "<this>");
        String absolutePath = file.getAbsolutePath();
        n.f(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static final String q(URI uri) {
        n.g(uri, "<this>");
        String string = uri.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public static final String r(URL url) {
        n.g(url, "<this>");
        String string = url.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public static final Collection s(Collection collection) {
        n.g(collection, "<this>");
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(M.b(M.f27847a, it.next(), null, true, 2, null));
        }
        return arrayList;
    }

    public static final Map t(Bundle bundle) {
        n.g(bundle, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            linkedHashMap.put(str, M.b(M.f27847a, bundle.get(str), null, true, 2, null));
        }
        return linkedHashMap;
    }

    public static final Map u(Map map) {
        n.g(map, "<this>");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(v.a(String.valueOf(entry.getKey()), M.b(M.f27847a, entry.getValue(), null, true, 2, null)));
        }
        return O.r(arrayList);
    }
}
