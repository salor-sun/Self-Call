package p159l3;

import Na.AbstractC1199u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p061e3.n;

/* JADX INFO: loaded from: classes.dex */
public final class i implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f38745c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f38746a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38747b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f38748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f38749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f38750c;

        public b(WeakReference weakReference, Map map, long j10) {
            this.f38748a = weakReference;
            this.f38749b = map;
            this.f38750c = j10;
        }

        public final Map a() {
            return this.f38749b;
        }

        public final WeakReference b() {
            return this.f38748a;
        }

        public final long c() {
            return this.f38750c;
        }
    }

    private final void d() {
        int i10 = this.f38747b;
        this.f38747b = i10 + 1;
        if (i10 >= 10) {
            a();
        }
    }

    public final void a() {
        WeakReference weakReferenceB;
        this.f38747b = 0;
        Iterator it = this.f38746a.values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                b bVar = (b) AbstractC1199u.l0(arrayList);
                if (((bVar == null || (weakReferenceB = bVar.b()) == null) ? null : (n) weakReferenceB.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    int i12 = i11 - i10;
                    if (((b) arrayList.get(i12)).b().get() == null) {
                        arrayList.remove(i12);
                        i10++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @Override // p159l3.k
    public d.c b(d.b bVar) {
        ArrayList arrayList = (ArrayList) this.f38746a.get(bVar);
        d.c cVar = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar2 = (b) arrayList.get(i10);
            n nVar = (n) bVar2.b().get();
            d.c cVar2 = nVar != null ? new d.c(nVar, bVar2.a()) : null;
            if (cVar2 != null) {
                cVar = cVar2;
                break;
            }
        }
        d();
        return cVar;
    }

    @Override // p159l3.k
    public boolean c(d.b bVar) {
        return this.f38746a.remove(bVar) != null;
    }

    @Override // p159l3.k
    public void clear() {
        this.f38747b = 0;
        this.f38746a.clear();
    }

    @Override // p159l3.k
    public void e(d.b bVar, n nVar, Map map, long j10) {
        LinkedHashMap linkedHashMap = this.f38746a;
        Object arrayList = linkedHashMap.get(bVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(bVar, arrayList);
        }
        ArrayList arrayList2 = (ArrayList) arrayList;
        b bVar2 = new b(new WeakReference(nVar), map, j10);
        if (arrayList2.isEmpty()) {
            arrayList2.add(bVar2);
        } else {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                b bVar3 = (b) arrayList2.get(i10);
                if (j10 >= bVar3.c()) {
                    if (bVar3.b().get() == nVar) {
                        arrayList2.set(i10, bVar2);
                        break;
                    } else {
                        arrayList2.add(i10, bVar2);
                        break;
                    }
                }
            }
        }
        d();
    }
}
