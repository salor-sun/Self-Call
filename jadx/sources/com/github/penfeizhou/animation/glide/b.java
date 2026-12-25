package com.github.penfeizhou.animation.glide;

import D3.h;
import F3.v;
import O3.j;
import P6.g;
import R3.e;
import U6.l;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
class b implements e {

    class a extends j {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ H6.a f31243r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Drawable drawable, H6.a aVar) {
            super(drawable);
            this.f31243r = aVar;
        }

        @Override // F3.v
        public int a() {
            return this.f31243r.e();
        }

        @Override // F3.v
        public Class b() {
            return Drawable.class;
        }

        @Override // O3.j, F3.r
        public void initialize() {
            super.initialize();
        }

        @Override // F3.v
        public void recycle() {
            this.f31243r.stop();
        }
    }

    /* JADX INFO: renamed from: com.github.penfeizhou.animation.glide.b$b, reason: collision with other inner class name */
    class C0420b extends j {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ T6.a f31245r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0420b(Drawable drawable, T6.a aVar) {
            super(drawable);
            this.f31245r = aVar;
        }

        @Override // F3.v
        public int a() {
            return this.f31245r.e();
        }

        @Override // F3.v
        public Class b() {
            return Drawable.class;
        }

        @Override // O3.j, F3.r
        public void initialize() {
            super.initialize();
        }

        @Override // F3.v
        public void recycle() {
            this.f31245r.stop();
        }
    }

    class c extends j {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ O6.a f31247r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Drawable drawable, O6.a aVar) {
            super(drawable);
            this.f31247r = aVar;
        }

        @Override // F3.v
        public int a() {
            return this.f31247r.e();
        }

        @Override // F3.v
        public Class b() {
            return Drawable.class;
        }

        @Override // O3.j, F3.r
        public void initialize() {
            super.initialize();
        }

        @Override // F3.v
        public void recycle() {
            this.f31247r.stop();
        }
    }

    class d extends j {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ K6.a f31249r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Drawable drawable, K6.a aVar) {
            super(drawable);
            this.f31249r = aVar;
        }

        @Override // F3.v
        public int a() {
            return this.f31249r.e();
        }

        @Override // F3.v
        public Class b() {
            return Drawable.class;
        }

        @Override // O3.j, F3.r
        public void initialize() {
            super.initialize();
        }

        @Override // F3.v
        public void recycle() {
            this.f31249r.stop();
        }
    }

    b() {
    }

    @Override // R3.e
    public v a(v vVar, h hVar) {
        com.github.penfeizhou.animation.decode.b bVar = (com.github.penfeizhou.animation.decode.b) vVar.get();
        boolean zBooleanValue = ((Boolean) hVar.c(R6.a.f15454d)).booleanValue();
        if (bVar instanceof I6.b) {
            H6.a aVar = new H6.a((I6.b) bVar);
            aVar.l(false);
            aVar.m(zBooleanValue);
            return new a(aVar, aVar);
        }
        if (bVar instanceof l) {
            T6.a aVar2 = new T6.a((l) bVar);
            aVar2.l(false);
            aVar2.m(zBooleanValue);
            return new C0420b(aVar2, aVar2);
        }
        if (bVar instanceof g) {
            O6.a aVar3 = new O6.a((g) bVar);
            aVar3.l(false);
            aVar3.m(zBooleanValue);
            return new c(aVar3, aVar3);
        }
        if (!(bVar instanceof L6.a)) {
            return null;
        }
        K6.a aVar4 = new K6.a((L6.a) bVar);
        aVar4.l(false);
        aVar4.m(zBooleanValue);
        return new d(aVar4, aVar4);
    }
}
