package G1;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1938v;

/* JADX INFO: renamed from: G1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0886h {
    public static HashMap a(Bundle bundle) {
        HashMap map = new HashMap();
        if (bundle != Bundle.EMPTY) {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (string != null) {
                    map.put(str, string);
                }
            }
        }
        return map;
    }

    public static AbstractC1938v b(Bundle bundle) {
        return bundle == Bundle.EMPTY ? AbstractC1938v.l() : AbstractC1938v.c(a(bundle));
    }

    public static void c(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) Y.l(AbstractC0886h.class.getClassLoader()));
        }
    }

    public static AbstractC1937u d(p009a8.e eVar, List list) {
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarS.a(eVar.apply((Bundle) AbstractC0879a.e((Bundle) list.get(i10))));
        }
        return aVarS.k();
    }

    public static Bundle e(Bundle bundle, String str, Bundle bundle2) {
        Bundle bundle3 = bundle.getBundle(str);
        return bundle3 != null ? bundle3 : bundle2;
    }

    public static ArrayList f(Bundle bundle, String str, ArrayList arrayList) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str);
        return integerArrayList != null ? integerArrayList : arrayList;
    }

    public static Bundle g(Map map) {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return bundle;
    }

    public static ArrayList h(Collection collection, p009a8.e eVar) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) eVar.apply(it.next()));
        }
        return arrayList;
    }

    public static AbstractC1937u i(List list, p009a8.e eVar) {
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarS.a((Bundle) eVar.apply(list.get(i10)));
        }
        return aVarS.k();
    }

    public static SparseArray j(SparseArray sparseArray, p009a8.e eVar) {
        SparseArray sparseArray2 = new SparseArray(sparseArray.size());
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            sparseArray2.put(sparseArray.keyAt(i10), (Bundle) eVar.apply(sparseArray.valueAt(i10)));
        }
        return sparseArray2;
    }
}
