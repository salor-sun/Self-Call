package com.facebook.imagepipeline.memory;

import java.util.LinkedList;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
class h extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LinkedList f28719f;

    public h(int i10, int i11, int i12) {
        super(i10, i11, i12, false);
        this.f28719f = new LinkedList();
    }

    @Override // com.facebook.imagepipeline.memory.b
    void a(Object obj) {
        p188n4.f fVar = (p188n4.f) this.f28719f.poll();
        if (fVar == null) {
            fVar = new p188n4.f();
        }
        fVar.c(obj);
        this.f28708c.add(fVar);
    }

    @Override // com.facebook.imagepipeline.memory.b
    public Object g() {
        p188n4.f fVar = (p188n4.f) this.f28708c.poll();
        k.g(fVar);
        Object objB = fVar.b();
        fVar.a();
        this.f28719f.add(fVar);
        return objB;
    }
}
