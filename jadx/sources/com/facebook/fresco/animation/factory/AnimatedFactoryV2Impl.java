package com.facebook.fresco.animation.factory;

import android.content.Context;
import android.graphics.Rect;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.util.concurrent.ExecutorService;
import p091g5.d;
import p104h4.g;
import p104h4.i;
import p105h5.n;
import p132j4.o;
import p133j5.InterfaceC2578p;
import p203o5.e;
import p203o5.k;
import p203o5.p;

/* JADX INFO: loaded from: classes.dex */
public class AnimatedFactoryV2Impl implements p034c5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f28467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2578p f28468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f28469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f28470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p034c5.d f28471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p049d5.b f28472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p063e5.a f28473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p189n5.a f28474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f28475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f28476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f28477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f28478l;

    class a implements p175m5.c {
        a() {
        }

        @Override // p175m5.c
        public e a(k kVar, int i10, p pVar, p119i5.d dVar) {
            return AnimatedFactoryV2Impl.this.n().a(kVar, dVar, dVar.f37644i);
        }
    }

    class b implements p049d5.b {
        b() {
        }

        @Override // p049d5.b
        public p020b5.a a(p020b5.e eVar, Rect rect) {
            return new p049d5.a(AnimatedFactoryV2Impl.this.m(), eVar, rect, AnimatedFactoryV2Impl.this.f28470d);
        }
    }

    class c implements p049d5.b {
        c() {
        }

        @Override // p049d5.b
        public p020b5.a a(p020b5.e eVar, Rect rect) {
            return new p049d5.a(AnimatedFactoryV2Impl.this.m(), eVar, rect, AnimatedFactoryV2Impl.this.f28470d);
        }
    }

    public AnimatedFactoryV2Impl(d dVar, InterfaceC2578p interfaceC2578p, n nVar, boolean z10, boolean z11, int i10, int i11, g gVar) {
        this.f28467a = dVar;
        this.f28468b = interfaceC2578p;
        this.f28469c = nVar;
        this.f28476j = i10;
        this.f28477k = z11;
        this.f28470d = z10;
        this.f28475i = gVar;
        this.f28478l = i11;
    }

    public static /* synthetic */ Integer e() {
        return 2;
    }

    public static /* synthetic */ Integer f() {
        return 3;
    }

    private p034c5.d j() {
        return new p034c5.e(new c(), this.f28467a, this.f28477k);
    }

    private S4.d k() {
        p132j4.n nVar = new p132j4.n() { // from class: S4.b
            @Override // p132j4.n
            public final Object get() {
                return AnimatedFactoryV2Impl.e();
            }
        };
        ExecutorService dVar = this.f28475i;
        if (dVar == null) {
            dVar = new p104h4.d(this.f28468b.d());
        }
        p132j4.n nVar2 = new p132j4.n() { // from class: S4.c
            @Override // p132j4.n
            public final Object get() {
                return AnimatedFactoryV2Impl.f();
            }
        };
        p132j4.n nVar3 = o.f38034b;
        return new S4.d(l(), i.z(), dVar, RealtimeSinceBootClock.get(), this.f28467a, this.f28469c, nVar, nVar2, nVar3, o.a(Boolean.valueOf(this.f28477k)), o.a(Boolean.valueOf(this.f28470d)), o.a(Integer.valueOf(this.f28476j)), o.a(Integer.valueOf(this.f28478l)));
    }

    private p049d5.b l() {
        if (this.f28472f == null) {
            this.f28472f = new b();
        }
        return this.f28472f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p063e5.a m() {
        if (this.f28473g == null) {
            this.f28473g = new p063e5.a();
        }
        return this.f28473g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p034c5.d n() {
        if (this.f28471e == null) {
            this.f28471e = j();
        }
        return this.f28471e;
    }

    @Override // p034c5.a
    public p189n5.a a(Context context) {
        if (this.f28474h == null) {
            this.f28474h = k();
        }
        return this.f28474h;
    }

    @Override // p034c5.a
    public p175m5.c b() {
        return new p175m5.c() { // from class: S4.a
            @Override // p175m5.c
            public final e a(k kVar, int i10, p pVar, p119i5.d dVar) {
                return this.f16177a.n().b(kVar, dVar, dVar.f37644i);
            }
        };
    }

    @Override // p034c5.a
    public p175m5.c c() {
        return new a();
    }
}
