package p003a2;

import G1.AbstractC0899v;
import Z1.b0;
import p102h2.C2470n;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f19807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0[] f19808b;

    public c(int[] iArr, b0[] b0VarArr) {
        this.f19807a = iArr;
        this.f19808b = b0VarArr;
    }

    public int[] a() {
        int[] iArr = new int[this.f19808b.length];
        int i10 = 0;
        while (true) {
            b0[] b0VarArr = this.f19808b;
            if (i10 >= b0VarArr.length) {
                return iArr;
            }
            iArr[i10] = b0VarArr[i10].J();
            i10++;
        }
    }

    public void b(long j10) {
        for (b0 b0Var : this.f19808b) {
            b0Var.c0(j10);
        }
    }

    @Override // a2.f.b
    public O f(int i10, int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = this.f19807a;
            if (i12 >= iArr.length) {
                AbstractC0899v.d("BaseMediaChunkOutput", "Unmatched track of type: " + i11);
                return new C2470n();
            }
            if (i11 == iArr[i12]) {
                return this.f19808b[i12];
            }
            i12++;
        }
    }
}
