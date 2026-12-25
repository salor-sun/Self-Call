package p290u8;

import Ma.D;
import Na.AbstractC1199u;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f43545a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f43546b = new Object();

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            f fVar = f.f43542a;
            return Pa.a.d(Long.valueOf(fVar.g((JSONObject) obj)), Long.valueOf(fVar.g((JSONObject) obj2)));
        }
    }

    private i() {
    }

    private final SharedPreferences f(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("selfcall-call-engine", 0);
        n.f(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    private final JSONArray i(Context context, String str) {
        JSONArray jSONArray;
        synchronized (f43546b) {
            try {
                String string = f43545a.f(context).getString(str, null);
                if (string == null) {
                    string = "[]";
                }
                jSONArray = new JSONArray(string);
            } catch (Throwable th) {
                Log.w("CallEngine", "corrupt " + str + " list dropped: " + th);
                jSONArray = new JSONArray();
            }
        }
        return jSONArray;
    }

    private final JSONArray o(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put((JSONObject) it.next());
        }
        return jSONArray;
    }

    private final List p(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(jSONObjectOptJSONObject);
            }
        }
        return arrayList;
    }

    private final void q(Context context, String str, JSONArray jSONArray) {
        f(context).edit().putString(str, jSONArray.toString()).commit();
    }

    public final void a(Context context, JSONObject jSONObject) {
        n.g(context, "context");
        n.g(jSONObject, "call");
        synchronized (f43546b) {
            try {
                String strOptString = jSONObject.optString("id");
                List listK = f43545a.k(context);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listK) {
                    if (!n.c(((JSONObject) obj).optString("id"), strOptString)) {
                        arrayList.add(obj);
                    }
                }
                List listW0 = AbstractC1199u.W0(arrayList);
                listW0.add(jSONObject);
                if (listW0.size() > 1) {
                    AbstractC1199u.A(listW0, new a());
                }
                i iVar = f43545a;
                iVar.q(context, "scheduled", iVar.o(listW0));
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Context context, JSONObject jSONObject) {
        n.g(context, "context");
        n.g(jSONObject, "call");
        synchronized (f43546b) {
            i iVar = f43545a;
            List listP = iVar.p(iVar.i(context, "fired"));
            try {
                jSONObject.put("firedAt", System.currentTimeMillis());
            } catch (Throwable unused) {
            }
            listP.add(jSONObject);
            i iVar2 = f43545a;
            iVar2.q(context, "fired", iVar2.o(listP));
            D d10 = D.f10906a;
        }
    }

    public final void c(Context context) {
        n.g(context, "context");
        synchronized (f43546b) {
            f43545a.q(context, "scheduled", new JSONArray());
            D d10 = D.f10906a;
        }
    }

    public final List d(Context context) {
        ArrayList arrayList;
        n.g(context, "context");
        synchronized (f43546b) {
            try {
                i iVar = f43545a;
                List listP = iVar.p(iVar.i(context, "fired"));
                if (!listP.isEmpty()) {
                    iVar.q(context, "fired", new JSONArray());
                }
                arrayList = new ArrayList(AbstractC1199u.w(listP, 10));
                Iterator it = listP.iterator();
                while (it.hasNext()) {
                    String string = ((JSONObject) it.next()).toString();
                    n.f(string, "toString(...)");
                    arrayList.add(string);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final boolean e(Context context) {
        n.g(context, "context");
        return f(context).getBoolean("paused", false);
    }

    public final JSONObject g(Context context) {
        n.g(context, "context");
        synchronized (f43546b) {
            JSONObject jSONObject = null;
            String string = f43545a.f(context).getString("prepared", null);
            if (string == null) {
                return null;
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (Throwable th) {
                Log.w("CallEngine", "corrupt prepared call dropped: " + th);
            }
            return jSONObject;
        }
    }

    public final String h(Context context) {
        n.g(context, "context");
        JSONObject jSONObjectG = g(context);
        if (jSONObjectG != null) {
            return jSONObjectG.toString();
        }
        return null;
    }

    public final JSONObject j(Context context, String str) {
        Object next;
        n.g(context, "context");
        n.g(str, "id");
        synchronized (f43546b) {
            try {
                List listK = f43545a.k(context);
                Iterator it = listK.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!n.c(((JSONObject) next).optString("id"), str));
                JSONObject jSONObject = (JSONObject) next;
                if (jSONObject == null) {
                    return null;
                }
                i iVar = f43545a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : listK) {
                    if (((JSONObject) obj) != jSONObject) {
                        arrayList.add(obj);
                    }
                }
                iVar.q(context, "scheduled", iVar.o(arrayList));
                return jSONObject;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List k(Context context) {
        n.g(context, "context");
        return p(i(context, "scheduled"));
    }

    public final List l(Context context) {
        n.g(context, "context");
        List listK = k(context);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listK, 10));
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            arrayList.add(((JSONObject) it.next()).toString());
        }
        return arrayList;
    }

    public final void m(Context context, boolean z10) {
        n.g(context, "context");
        f(context).edit().putBoolean("paused", z10).commit();
    }

    public final boolean n(Context context, String str) {
        boolean zCommit;
        n.g(context, "context");
        synchronized (f43546b) {
            try {
                SharedPreferences.Editor editorEdit = f43545a.f(context).edit();
                if (str == null || q.i0(str)) {
                    editorEdit.remove("prepared");
                } else {
                    editorEdit.putString("prepared", str);
                }
                zCommit = editorEdit.commit();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zCommit;
    }
}
