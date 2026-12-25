package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class W extends L {
    public W() {
        super(4);
    }

    public final W b(Object obj) {
        obj.getClass();
        int length = this.f31536a.length;
        int iA = M.a(length, this.f31537b + 1);
        if (iA > length || this.f31538c) {
            this.f31536a = Arrays.copyOf(this.f31536a, iA);
            this.f31538c = false;
        }
        Object[] objArr = this.f31536a;
        int i10 = this.f31537b;
        this.f31537b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }

    public final X c() {
        int i10 = this.f31537b;
        if (i10 == 0) {
            return C2198h0.f31692y;
        }
        if (i10 == 1) {
            Object obj = this.f31536a[0];
            Objects.requireNonNull(obj);
            return new C2209j0(obj);
        }
        X xY = X.y(i10, this.f31536a);
        this.f31537b = xY.size();
        this.f31538c = true;
        return xY;
    }
}
