package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.C1765p0;
import androidx.core.view.D0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class a extends C1765p0.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f32057q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f32058r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f32059s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int[] f32060t;

    public a(View view) {
        super(0);
        this.f32060t = new int[2];
        this.f32057q = view;
    }

    @Override // androidx.core.view.C1765p0.b
    public void onEnd(C1765p0 c1765p0) {
        this.f32057q.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.C1765p0.b
    public void onPrepare(C1765p0 c1765p0) {
        this.f32057q.getLocationOnScreen(this.f32060t);
        this.f32058r = this.f32060t[1];
    }

    @Override // androidx.core.view.C1765p0.b
    public D0 onProgress(D0 d10, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1765p0 c1765p0 = (C1765p0) it.next();
            if ((c1765p0.d() & D0.n.c()) != 0) {
                this.f32057q.setTranslationY(C7.a.c(this.f32059s, 0, c1765p0.c()));
                break;
            }
        }
        return d10;
    }

    @Override // androidx.core.view.C1765p0.b
    public C1765p0.a onStart(C1765p0 c1765p0, C1765p0.a aVar) {
        this.f32057q.getLocationOnScreen(this.f32060t);
        int i10 = this.f32058r - this.f32060t[1];
        this.f32059s = i10;
        this.f32057q.setTranslationY(i10);
        return aVar;
    }
}
