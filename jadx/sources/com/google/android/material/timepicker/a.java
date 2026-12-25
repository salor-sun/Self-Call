package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.C1734a;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
abstract class a extends C1734a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B.a f33053d;

    public a(Context context, int i10) {
        this.f33053d = new B.a(16, context.getString(i10));
    }

    @Override // androidx.core.view.C1734a
    public void g(View view, B b10) {
        super.g(view, b10);
        b10.b(this.f33053d);
    }
}
