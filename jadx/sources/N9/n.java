package N9;

import Na.AbstractC1199u;
import Na.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f11639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f11640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f11641c;

    public n(Context context) {
        p026bb.n.g(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("expo.modules.kotlin.PersistentDataManager", 0);
        p026bb.n.f(sharedPreferences, "getSharedPreferences(...)");
        this.f11639a = sharedPreferences;
        this.f11640b = new Bundle();
        this.f11641c = Ma.j.b(new p012ab.a() { // from class: N9.m
            @Override // p012ab.a
            public final Object invoke() {
                return n.o(this.f11638q);
            }
        });
    }

    private final Bundle g() {
        return (Bundle) this.f11641c.getValue();
    }

    private final Bundle j() {
        String string;
        Bundle bundleD;
        Bundle bundle = new Bundle();
        if (this.f11639a.getLong("expire", 0L) > new Date().getTime() && (string = this.f11639a.getString("bundle", null)) != null && (bundleD = o.d(string)) != null) {
            bundle = bundleD;
        }
        this.f11639a.edit().clear().apply();
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle o(n nVar) {
        return nVar.j();
    }

    public final n b(String str, Bundle bundle) {
        p026bb.n.g(str, "key");
        p026bb.n.g(bundle, "value");
        this.f11640b.putBundle(str, bundle);
        return this;
    }

    public final n c(String str, Serializable serializable) {
        p026bb.n.g(str, "key");
        p026bb.n.g(serializable, "value");
        this.f11640b.putSerializable(str, serializable);
        return this;
    }

    public final n d(String str, ArrayList arrayList) {
        p026bb.n.g(str, "key");
        p026bb.n.g(arrayList, "value");
        this.f11640b.putStringArrayList(str, arrayList);
        return this;
    }

    public final n e(String str, Map map) {
        p026bb.n.g(str, "key");
        p026bb.n.g(map, "value");
        Bundle bundle = this.f11640b;
        Pair[] pairArr = (Pair[]) O.x(map).toArray(new Pair[0]);
        bundle.putBundle(str, p016b1.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        return this;
    }

    public final n f(String str, Map map) {
        p026bb.n.g(str, "key");
        p026bb.n.g(map, "value");
        Bundle bundle = this.f11640b;
        Pair[] pairArr = (Pair[]) O.x(map).toArray(new Pair[0]);
        bundle.putBundle(str, p016b1.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        return this;
    }

    public final void h() {
        SharedPreferences.Editor editorEdit = this.f11639a.edit();
        editorEdit.putString("bundle", o.c(this.f11640b));
        editorEdit.putLong("expire", new Date().getTime() + 300000);
        editorEdit.commit();
    }

    public final Bundle i(String str) {
        p026bb.n.g(str, "key");
        return g().getBundle(str);
    }

    public final Serializable k(String str) {
        p026bb.n.g(str, "key");
        Bundle bundleG = g();
        return Build.VERSION.SDK_INT >= 33 ? bundleG.getSerializable(str, Serializable.class) : bundleG.getSerializable(str);
    }

    public final ArrayList l(String str) {
        p026bb.n.g(str, "key");
        return g().getStringArrayList(str);
    }

    public final Map m(String str) {
        p026bb.n.g(str, "key");
        Bundle bundle = g().getBundle(str);
        if (bundle == null) {
            return null;
        }
        Set<String> setKeySet = bundle.keySet();
        p026bb.n.d(setKeySet);
        Set<String> set = setKeySet;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(O.e(AbstractC1199u.w(set, 10)), 16));
        for (Object obj : set) {
            linkedHashMap.put(obj, Integer.valueOf(bundle.getInt((String) obj)));
        }
        return linkedHashMap;
    }

    public final Map n(String str) {
        p026bb.n.g(str, "key");
        Bundle bundle = g().getBundle(str);
        if (bundle == null) {
            return null;
        }
        Set<String> setKeySet = bundle.keySet();
        p026bb.n.f(setKeySet, "keySet(...)");
        Set<String> set = setKeySet;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(O.e(AbstractC1199u.w(set, 10)), 16));
        for (Object obj : set) {
            String str2 = (String) obj;
            Serializable serializable = Build.VERSION.SDK_INT >= 33 ? bundle.getSerializable(str2, Serializable.class) : bundle.getSerializable(str2);
            if (serializable == null) {
                throw new IllegalStateException("For a key '" + str2 + "' there should be a serializable class available");
            }
            linkedHashMap.put(obj, serializable);
        }
        return linkedHashMap;
    }
}
