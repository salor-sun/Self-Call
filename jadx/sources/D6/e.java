package D6;

import com.facebook.soloader.E;

/* JADX INFO: loaded from: classes2.dex */
public class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h[] f3612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3613b = 0;

    public e(h... hVarArr) {
        this.f3612a = hVarArr;
    }

    @Override // D6.h
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, E[] eArr) {
        int i10;
        h[] hVarArr;
        do {
            i10 = this.f3613b;
            hVarArr = this.f3612a;
            if (i10 >= hVarArr.length) {
                return false;
            }
            this.f3613b = i10 + 1;
        } while (!hVarArr[i10].a(unsatisfiedLinkError, eArr));
        return true;
    }
}
