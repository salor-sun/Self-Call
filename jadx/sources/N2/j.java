package N2;

import G1.AbstractC0879a;
import G1.Y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class j implements E2.j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f11441q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long[] f11442r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long[] f11443s;

    public j(List list) {
        this.f11441q = Collections.unmodifiableList(new ArrayList(list));
        this.f11442r = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = (d) list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f11442r;
            jArr[i11] = dVar.f11412b;
            jArr[i11 + 1] = dVar.f11413c;
        }
        long[] jArr2 = this.f11442r;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f11443s = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // E2.j
    public int a(long j10) {
        int iG = Y.g(this.f11443s, j10, false, false);
        if (iG < this.f11443s.length) {
            return iG;
        }
        return -1;
    }

    @Override // E2.j
    public List f(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f11441q.size(); i10++) {
            long[] jArr = this.f11442r;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                d dVar = (d) this.f11441q.get(i10);
                F1.a aVar = dVar.f11411a;
                if (aVar.f5015e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: N2.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((d) obj).f11412b, ((d) obj2).f11412b);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            arrayList.add(((d) arrayList2.get(i12)).f11411a.a().h((-1) - i12, 1).a());
        }
        return arrayList;
    }

    @Override // E2.j
    public long g(int i10) {
        AbstractC0879a.a(i10 >= 0);
        AbstractC0879a.a(i10 < this.f11443s.length);
        return this.f11443s[i10];
    }

    @Override // E2.j
    public int h() {
        return this.f11443s.length;
    }
}
