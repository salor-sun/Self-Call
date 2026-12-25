package P1;

import D1.Q;
import G1.Y;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c implements W1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f12652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f12653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f12654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f12655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f12656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f12657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f12658l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f12659m;

    public c(long j10, long j11, long j12, boolean z10, long j13, long j14, long j15, long j16, h hVar, o oVar, l lVar, Uri uri, List list) {
        this.f12647a = j10;
        this.f12648b = j11;
        this.f12649c = j12;
        this.f12650d = z10;
        this.f12651e = j13;
        this.f12652f = j14;
        this.f12653g = j15;
        this.f12654h = j16;
        this.f12658l = hVar;
        this.f12655i = oVar;
        this.f12657k = uri;
        this.f12656j = lVar;
        this.f12659m = list == null ? Collections.EMPTY_LIST : list;
    }

    private static ArrayList c(List list, LinkedList linkedList) {
        Q q10 = (Q) linkedList.poll();
        int i10 = q10.f2976q;
        ArrayList arrayList = new ArrayList();
        do {
            int i11 = q10.f2977r;
            a aVar = (a) list.get(i11);
            List list2 = aVar.f12639c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add((j) list2.get(q10.f2978s));
                q10 = (Q) linkedList.poll();
                if (q10.f2976q != i10) {
                    break;
                }
            } while (q10.f2977r == i11);
            arrayList.add(new a(aVar.f12637a, aVar.f12638b, arrayList2, aVar.f12640d, aVar.f12641e, aVar.f12642f));
        } while (q10.f2976q == i10);
        linkedList.addFirst(q10);
        return arrayList;
    }

    @Override // W1.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c a(List list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new Q(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j10 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= e()) {
                break;
            }
            if (((Q) linkedList.peek()).f2976q != i10) {
                long jF = f(i10);
                if (jF != -9223372036854775807L) {
                    j10 += jF;
                }
            } else {
                g gVarD = d(i10);
                arrayList.add(new g(gVarD.f12683a, gVarD.f12684b - j10, c(gVarD.f12685c, linkedList), gVarD.f12686d));
            }
            i10++;
        }
        long j11 = this.f12648b;
        return new c(this.f12647a, j11 != -9223372036854775807L ? j11 - j10 : -9223372036854775807L, this.f12649c, this.f12650d, this.f12651e, this.f12652f, this.f12653g, this.f12654h, this.f12658l, this.f12655i, this.f12656j, this.f12657k, arrayList);
    }

    public final g d(int i10) {
        return (g) this.f12659m.get(i10);
    }

    public final int e() {
        return this.f12659m.size();
    }

    public final long f(int i10) {
        long j10;
        long j11;
        if (i10 == this.f12659m.size() - 1) {
            j10 = this.f12648b;
            if (j10 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j11 = ((g) this.f12659m.get(i10)).f12684b;
        } else {
            j10 = ((g) this.f12659m.get(i10 + 1)).f12684b;
            j11 = ((g) this.f12659m.get(i10)).f12684b;
        }
        return j10 - j11;
    }

    public final long g(int i10) {
        return Y.U0(f(i10));
    }
}
