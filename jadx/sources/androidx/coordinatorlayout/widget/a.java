package androidx.coordinatorlayout.widget;

import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p073f1.e;
import p225q.f0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f23323a = new Pools$SimplePool(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0 f23324b = new f0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f23325c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet f23326d = new HashSet();

    private void e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f23324b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    private ArrayList f() {
        ArrayList arrayList = (ArrayList) this.f23323a.b();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    private void l(ArrayList arrayList) {
        arrayList.clear();
        this.f23323a.a(arrayList);
    }

    public void a(Object obj, Object obj2) {
        if (!this.f23324b.containsKey(obj) || !this.f23324b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListF = (ArrayList) this.f23324b.get(obj);
        if (arrayListF == null) {
            arrayListF = f();
            this.f23324b.put(obj, arrayListF);
        }
        arrayListF.add(obj2);
    }

    public void b(Object obj) {
        if (this.f23324b.containsKey(obj)) {
            return;
        }
        this.f23324b.put(obj, null);
    }

    public void c() {
        int size = this.f23324b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f23324b.l(i10);
            if (arrayList != null) {
                l(arrayList);
            }
        }
        this.f23324b.clear();
    }

    public boolean d(Object obj) {
        return this.f23324b.containsKey(obj);
    }

    public List g(Object obj) {
        ArrayList arrayListH = h(obj);
        if (arrayListH == null) {
            return null;
        }
        return new ArrayList(arrayListH);
    }

    ArrayList h(Object obj) {
        return (ArrayList) this.f23324b.get(obj);
    }

    public List i(Object obj) {
        int size = this.f23324b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList2 = (ArrayList) this.f23324b.l(i10);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f23324b.g(i10));
            }
        }
        return arrayList;
    }

    public ArrayList j() {
        this.f23325c.clear();
        this.f23326d.clear();
        int size = this.f23324b.size();
        for (int i10 = 0; i10 < size; i10++) {
            e(this.f23324b.g(i10), this.f23325c, this.f23326d);
        }
        return this.f23325c;
    }

    public boolean k(Object obj) {
        int size = this.f23324b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f23324b.l(i10);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
