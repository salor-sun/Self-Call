package p219p7;

import android.content.Context;
import android.util.SparseIntArray;
import p177m7.j;
import p191n7.a;

/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f41188a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f41189b;

    public D(j jVar) {
        AbstractC2807n.f(jVar);
        this.f41189b = jVar;
    }

    public final int a(Context context, int i10) {
        return this.f41188a.get(i10, -1);
    }

    public final int b(Context context, a.f fVar) {
        AbstractC2807n.f(context);
        AbstractC2807n.f(fVar);
        int iF = 0;
        if (!fVar.h()) {
            return 0;
        }
        int iM = fVar.m();
        int iA = a(context, iM);
        if (iA != -1) {
            return iA;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.f41188a.size()) {
                iF = -1;
                break;
            }
            int iKeyAt = this.f41188a.keyAt(i10);
            if (iKeyAt > iM && this.f41188a.get(iKeyAt) == 0) {
                break;
            }
            i10++;
        }
        if (iF == -1) {
            iF = this.f41189b.f(context, iM);
        }
        this.f41188a.put(iM, iF);
        return iF;
    }

    public final void c() {
        this.f41188a.clear();
    }
}
