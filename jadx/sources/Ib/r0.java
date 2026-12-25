package Ib;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f7726a;

    public r0(Map map) {
        p026bb.n.g(map, "map");
        this.f7726a = map;
    }

    public final r0 a() {
        Map map = this.f7726a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(Na.O.e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), C0936h.c((C0936h) entry.getValue(), null, null, false, true, 7, null));
        }
        return new r0(linkedHashMap);
    }

    public final Map b() {
        return this.f7726a;
    }
}
