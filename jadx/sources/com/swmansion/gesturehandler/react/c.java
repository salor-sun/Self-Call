package com.swmansion.gesturehandler.react;

import A8.AbstractC0627d;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C2121q0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends p218p6.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f33353l = new a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final p073f1.f f33354m = new p073f1.f(7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private B8.b f33355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short f33356j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f33357k;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ c c(a aVar, AbstractC0627d abstractC0627d, B8.b bVar, boolean z10, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            return aVar.b(abstractC0627d, bVar, z10);
        }

        public final WritableMap a(B8.b bVar) {
            p026bb.n.g(bVar, "dataBuilder");
            WritableMap writableMapCreateMap = Arguments.createMap();
            p026bb.n.f(writableMapCreateMap, "createMap(...)");
            bVar.a(writableMapCreateMap);
            return writableMapCreateMap;
        }

        public final c b(AbstractC0627d abstractC0627d, B8.b bVar, boolean z10) {
            p026bb.n.g(abstractC0627d, "handler");
            p026bb.n.g(bVar, "dataBuilder");
            c cVar = (c) c.f33354m.b();
            if (cVar == null) {
                cVar = new c(null);
            }
            cVar.A(abstractC0627d, bVar, z10);
            return cVar;
        }

        private a() {
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(AbstractC0627d abstractC0627d, B8.b bVar, boolean z10) {
        View viewW = abstractC0627d.W();
        p026bb.n.d(viewW);
        super.q(C2121q0.f(viewW), viewW.getId());
        this.f33355i = bVar;
        this.f33357k = z10;
        this.f33356j = abstractC0627d.I();
    }

    @Override // p218p6.d
    public String b() {
        return this.f33357k ? "topGestureHandlerEvent" : "onGestureHandlerEvent";
    }

    @Override // p218p6.d
    public boolean c() {
        return true;
    }

    @Override // p218p6.d
    public short i() {
        return this.f33356j;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        a aVar = f33353l;
        B8.b bVar = this.f33355i;
        p026bb.n.d(bVar);
        return aVar.a(bVar);
    }

    @Override // p218p6.d
    public void x() {
        this.f33355i = null;
        f33354m.a(this);
    }

    private c() {
    }
}
