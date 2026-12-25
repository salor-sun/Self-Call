package Y1;

import B2.u;
import D1.C0739v;
import D1.Q;
import G1.AbstractC0879a;
import G1.O;
import G1.Y;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class a implements W1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0274a f18798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b[] f18799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f18801h;

    /* JADX INFO: renamed from: Y1.a$a, reason: collision with other inner class name */
    public static class C0274a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f18802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f18803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final u[] f18804c;

        public C0274a(UUID uuid, byte[] bArr, u[] uVarArr) {
            this.f18802a = uuid;
            this.f18803b = bArr;
            this.f18804c = uVarArr;
        }
    }

    public a(int i10, int i11, long j10, long j11, long j12, int i12, boolean z10, C0274a c0274a, b[] bVarArr) {
        this(i10, i11, j11 == 0 ? -9223372036854775807L : Y.l1(j11, 1000000L, j10), j12 != 0 ? Y.l1(j12, 1000000L, j10) : -9223372036854775807L, i12, z10, c0274a, bVarArr);
    }

    @Override // W1.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            Q q10 = (Q) arrayList.get(i10);
            b bVar2 = this.f18799f[q10.f2977r];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.b((C0739v[]) arrayList3.toArray(new C0739v[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f18814j[q10.f2978s]);
            i10++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.b((C0739v[]) arrayList3.toArray(new C0739v[0])));
        }
        return new a(this.f18794a, this.f18795b, this.f18800g, this.f18801h, this.f18796c, this.f18797d, this.f18798e, (b[]) arrayList2.toArray(new b[0]));
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f18805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f18806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f18807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f18808d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f18809e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f18810f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f18811g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f18812h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f18813i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final C0739v[] f18814j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f18815k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f18816l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f18817m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final List f18818n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final long[] f18819o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final long f18820p;

        public b(String str, String str2, int i10, String str3, long j10, String str4, int i11, int i12, int i13, int i14, String str5, C0739v[] c0739vArr, List list, long j11) {
            this(str, str2, i10, str3, j10, str4, i11, i12, i13, i14, str5, c0739vArr, list, Y.m1(list, 1000000L, j10), Y.l1(j11, 1000000L, j10));
        }

        public Uri a(int i10, int i11) {
            AbstractC0879a.g(this.f18814j != null);
            AbstractC0879a.g(this.f18818n != null);
            AbstractC0879a.g(i11 < this.f18818n.size());
            String string = Integer.toString(this.f18814j[i10].f3352j);
            String string2 = ((Long) this.f18818n.get(i11)).toString();
            return O.g(this.f18816l, this.f18817m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        }

        public b b(C0739v[] c0739vArr) {
            return new b(this.f18816l, this.f18817m, this.f18805a, this.f18806b, this.f18807c, this.f18808d, this.f18809e, this.f18810f, this.f18811g, this.f18812h, this.f18813i, c0739vArr, this.f18818n, this.f18819o, this.f18820p);
        }

        public long c(int i10) {
            if (i10 == this.f18815k - 1) {
                return this.f18820p;
            }
            long[] jArr = this.f18819o;
            return jArr[i10 + 1] - jArr[i10];
        }

        public int d(long j10) {
            return Y.k(this.f18819o, j10, true, true);
        }

        public long e(int i10) {
            return this.f18819o[i10];
        }

        private b(String str, String str2, int i10, String str3, long j10, String str4, int i11, int i12, int i13, int i14, String str5, C0739v[] c0739vArr, List list, long[] jArr, long j11) {
            this.f18816l = str;
            this.f18817m = str2;
            this.f18805a = i10;
            this.f18806b = str3;
            this.f18807c = j10;
            this.f18808d = str4;
            this.f18809e = i11;
            this.f18810f = i12;
            this.f18811g = i13;
            this.f18812h = i14;
            this.f18813i = str5;
            this.f18814j = c0739vArr;
            this.f18818n = list;
            this.f18819o = jArr;
            this.f18820p = j11;
            this.f18815k = list.size();
        }
    }

    private a(int i10, int i11, long j10, long j11, int i12, boolean z10, C0274a c0274a, b[] bVarArr) {
        this.f18794a = i10;
        this.f18795b = i11;
        this.f18800g = j10;
        this.f18801h = j11;
        this.f18796c = i12;
        this.f18797d = z10;
        this.f18798e = c0274a;
        this.f18799f = bVarArr;
    }
}
