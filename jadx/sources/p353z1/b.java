package p353z1;

import Ac.t;
import Ma.v;
import Na.O;
import W2.f;
import W2.j;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p016b1.c;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f45864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f45865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f45866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f45867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f.b f45868e;

    public b(Map map) {
        n.g(map, "initialState");
        this.f45864a = O.w(map);
        this.f45865b = new LinkedHashMap();
        this.f45866c = new LinkedHashMap();
        this.f45867d = new LinkedHashMap();
        this.f45868e = new f.b() { // from class: z1.a
            @Override // W2.f.b
            public final Bundle a() {
                return b.c(this.f45863a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle c(b bVar) {
        Pair[] pairArr;
        for (Map.Entry entry : O.t(bVar.f45867d).entrySet()) {
            bVar.d((String) entry.getKey(), ((t) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : O.t(bVar.f45865b).entrySet()) {
            bVar.d((String) entry2.getKey(), ((f.b) entry2.getValue()).a());
        }
        Map map = bVar.f45864a;
        if (map.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry3 : map.entrySet()) {
                arrayList.add(v.a((String) entry3.getKey(), entry3.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        j.a(bundleA);
        return bundleA;
    }

    public final f.b b() {
        return this.f45868e;
    }

    public final void d(String str, Object obj) {
        n.g(str, "key");
        this.f45864a.put(str, obj);
        t tVar = (t) this.f45866c.get(str);
        if (tVar != null) {
            tVar.setValue(obj);
        }
        t tVar2 = (t) this.f45867d.get(str);
        if (tVar2 != null) {
            tVar2.setValue(obj);
        }
    }

    public /* synthetic */ b(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? O.i() : map);
    }
}
