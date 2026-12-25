package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class P2 implements Iterator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f31556q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f31557r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Iterator f31558s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final /* synthetic */ S2 f31559t;

    /* synthetic */ P2(S2 s10, R2 r10) {
        Objects.requireNonNull(s10);
        this.f31559t = s10;
        this.f31556q = -1;
    }

    private final Iterator a() {
        if (this.f31558s == null) {
            this.f31558s = this.f31559t.f31571s.entrySet().iterator();
        }
        return this.f31558s;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f31556q + 1;
        S2 s10 = this.f31559t;
        if (i10 >= s10.f31570r) {
            return !s10.f31571s.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f31557r = true;
        int i10 = this.f31556q + 1;
        this.f31556q = i10;
        S2 s10 = this.f31559t;
        return i10 < s10.f31570r ? (O2) s10.f31569q[i10] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f31557r) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f31557r = false;
        S2 s10 = this.f31559t;
        s10.q();
        int i10 = this.f31556q;
        if (i10 >= s10.f31570r) {
            a().remove();
        } else {
            this.f31556q = i10 - 1;
            s10.o(i10);
        }
    }
}
