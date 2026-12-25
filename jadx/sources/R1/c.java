package R1;

import D1.AbstractC0735q;
import D1.C0739v;
import D1.H;
import D1.I;
import E2.r;
import G1.AbstractC0879a;
import G1.M;
import M1.K1;
import O2.C1206b;
import O2.C1209e;
import O2.C1212h;
import O2.C1214j;
import O2.K;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p023b8.AbstractC1937u;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f14050f = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r.a f14052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f14055e;

    public c() {
        this(0, true);
    }

    private static void f(int i10, List list) {
        if (p066e8.f.k(f14050f, i10) == -1 || list.contains(Integer.valueOf(i10))) {
            return;
        }
        list.add(Integer.valueOf(i10));
    }

    private InterfaceC2472p h(int i10, C0739v c0739v, List list, M m10) {
        if (i10 == 0) {
            return new C1206b();
        }
        if (i10 == 1) {
            return new C1209e();
        }
        if (i10 == 2) {
            return new C1212h();
        }
        if (i10 == 7) {
            return new A2.f(0, 0L);
        }
        if (i10 == 8) {
            return i(this.f14052b, this.f14053c, m10, c0739v, list, this.f14054d);
        }
        if (i10 == 11) {
            return j(this.f14051a, this.f14055e, c0739v, list, m10, this.f14052b, this.f14053c);
        }
        if (i10 != 13) {
            return null;
        }
        return new k(c0739v.f3346d, m10, this.f14052b, this.f14053c);
    }

    private static B2.h i(r.a aVar, boolean z10, M m10, C0739v c0739v, List list, int i10) {
        int i11 = m(c0739v) ? 4 : 0;
        if (!z10) {
            aVar = r.a.f4536a;
            i11 |= 32;
        }
        r.a aVar2 = aVar;
        int iJ = i11 | B2.h.j(i10);
        if (list == null) {
            list = AbstractC1937u.F();
        }
        return new B2.h(aVar2, iJ, m10, null, list, null);
    }

    private static K j(int i10, boolean z10, C0739v c0739v, List list, M m10, r.a aVar, boolean z11) {
        int i11;
        int i12 = i10 | 16;
        if (list != null) {
            i12 = i10 | 48;
        } else {
            list = z10 ? Collections.singletonList(new C0739v.b().y0("application/cea-608").P()) : Collections.EMPTY_LIST;
        }
        String str = c0739v.f3353k;
        if (!TextUtils.isEmpty(str)) {
            if (!I.b(str, "audio/mp4a-latm")) {
                i12 |= 2;
            }
            if (!I.b(str, "video/avc")) {
                i12 |= 4;
            }
        }
        if (z11) {
            i11 = 0;
        } else {
            aVar = r.a.f4536a;
            i11 = 1;
        }
        return new K(2, i11, aVar, m10, new C1214j(i12, list), 112800);
    }

    private static boolean m(C0739v c0739v) {
        H h10 = c0739v.f3354l;
        if (h10 == null) {
            return false;
        }
        for (int i10 = 0; i10 < h10.e(); i10++) {
            H.a aVarD = h10.d(i10);
            if (aVarD instanceof h) {
                return !((h) aVarD).f14059c.isEmpty();
            }
        }
        return false;
    }

    private static boolean o(InterfaceC2472p interfaceC2472p, InterfaceC2473q interfaceC2473q) {
        try {
            return interfaceC2472p.g(interfaceC2473q);
        } catch (EOFException unused) {
            return false;
        } finally {
            interfaceC2473q.d();
        }
    }

    @Override // R1.e
    public C0739v d(C0739v c0739v) {
        String str;
        if (!this.f14053c || !this.f14052b.b(c0739v)) {
            return c0739v;
        }
        C0739v.b bVarY = c0739v.b().y0("application/x-media3-cues").Y(this.f14052b.d(c0739v));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c0739v.f3357o);
        if (c0739v.f3353k != null) {
            str = " " + c0739v.f3353k;
        } else {
            str = "";
        }
        sb2.append(str);
        return bVarY.U(sb2.toString()).C0(Long.MAX_VALUE).P();
    }

    @Override // R1.e
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a e(Uri uri, C0739v c0739v, List list, M m10, Map map, InterfaceC2473q interfaceC2473q, K1 k10) {
        int iA = AbstractC0735q.a(c0739v.f3357o);
        int iB = AbstractC0735q.b(map);
        int iC = AbstractC0735q.c(uri);
        int[] iArr = f14050f;
        ArrayList arrayList = new ArrayList(iArr.length);
        f(iA, arrayList);
        f(iB, arrayList);
        f(iC, arrayList);
        for (int i10 : iArr) {
            f(i10, arrayList);
        }
        interfaceC2473q.d();
        InterfaceC2472p interfaceC2472p = null;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            int iIntValue = ((Integer) arrayList.get(i11)).intValue();
            InterfaceC2472p interfaceC2472p2 = (InterfaceC2472p) AbstractC0879a.e(h(iIntValue, c0739v, list, m10));
            if (o(interfaceC2472p2, interfaceC2473q)) {
                return new a(interfaceC2472p2, c0739v, m10, this.f14052b, this.f14053c);
            }
            if (interfaceC2472p == null && (iIntValue == iA || iIntValue == iB || iIntValue == iC || iIntValue == 11)) {
                interfaceC2472p = interfaceC2472p2;
            }
        }
        return new a((InterfaceC2472p) AbstractC0879a.e(interfaceC2472p), c0739v, m10, this.f14052b, this.f14053c);
    }

    @Override // R1.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public c b(boolean z10) {
        this.f14053c = z10;
        return this;
    }

    @Override // R1.e
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public c c(int i10) {
        this.f14054d = i10;
        return this;
    }

    @Override // R1.e
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public c a(r.a aVar) {
        this.f14052b = aVar;
        return this;
    }

    public c(int i10, boolean z10) {
        this.f14051a = i10;
        this.f14055e = z10;
        this.f14052b = new E2.g();
    }
}
