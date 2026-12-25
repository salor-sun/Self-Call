package Cc;

import p336xc.R0;

/* JADX INFO: loaded from: classes2.dex */
final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qa.i f2613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f2614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final R0[] f2615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2616d;

    public O(Qa.i iVar, int i10) {
        this.f2613a = iVar;
        this.f2614b = new Object[i10];
        this.f2615c = new R0[i10];
    }

    public final void a(R0 r10, Object obj) {
        Object[] objArr = this.f2614b;
        int i10 = this.f2616d;
        objArr[i10] = obj;
        R0[] r0Arr = this.f2615c;
        this.f2616d = i10 + 1;
        p026bb.n.e(r10, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        r0Arr[i10] = r10;
    }

    public final void b(Qa.i iVar) {
        int length = this.f2615c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            R0 r10 = this.f2615c[length];
            p026bb.n.d(r10);
            r10.G0(iVar, this.f2614b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
