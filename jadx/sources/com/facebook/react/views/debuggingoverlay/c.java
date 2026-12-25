package com.facebook.react.views.debuggingoverlay;

import android.graphics.RectF;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f30364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30365c;

    public c(int i10, RectF rectF, int i11) {
        n.g(rectF, "rectangle");
        this.f30363a = i10;
        this.f30364b = rectF;
        this.f30365c = i11;
    }

    public final int a() {
        return this.f30365c;
    }

    public final int b() {
        return this.f30363a;
    }

    public final RectF c() {
        return this.f30364b;
    }
}
