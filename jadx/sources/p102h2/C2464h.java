package p102h2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import p066e8.f;
import p066e8.h;

/* JADX INFO: renamed from: h2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2464h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f36985a = new LinkedHashMap();

    public void a(C2463g c2463g) {
        long[] jArr = c2463g.f36983e;
        if (jArr.length <= 0 || this.f36985a.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        this.f36985a.put(Long.valueOf(c2463g.f36983e[0]), c2463g);
    }

    public C2463g b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (C2463g c2463g : this.f36985a.values()) {
            arrayList.add(c2463g.f36980b);
            arrayList2.add(c2463g.f36981c);
            arrayList3.add(c2463g.f36982d);
            arrayList4.add(c2463g.f36983e);
        }
        return new C2463g(f.f((int[][]) arrayList.toArray(new int[arrayList.size()][])), h.b((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), h.b((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), h.b((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public int c() {
        return this.f36985a.size();
    }
}
