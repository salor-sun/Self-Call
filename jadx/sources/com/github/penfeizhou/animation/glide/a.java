package com.github.penfeizhou.animation.glide;

import D3.h;
import F3.v;
import G3.d;
import M3.f;
import R3.e;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f31242a;

    a(d dVar) {
        this.f31242a = dVar;
    }

    @Override // R3.e
    public v a(v vVar, h hVar) {
        try {
            return f.d(((com.github.penfeizhou.animation.decode.b) vVar.get()).v(0), this.f31242a);
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
