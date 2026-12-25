package com.swmansion.gesturehandler.react;

import A8.AbstractC0627d;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C2121q0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends p218p6.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f33383l = new a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final p073f1.f f33384m = new p073f1.f(7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private B8.b f33385i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f33386j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f33387k;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WritableMap a(B8.b bVar, int i10, int i11) {
            p026bb.n.g(bVar, "dataBuilder");
            WritableMap writableMapCreateMap = Arguments.createMap();
            p026bb.n.f(writableMapCreateMap, "createMap(...)");
            bVar.a(writableMapCreateMap);
            writableMapCreateMap.putInt("state", i10);
            writableMapCreateMap.putInt("oldState", i11);
            return writableMapCreateMap;
        }

        public final m b(AbstractC0627d abstractC0627d, int i10, int i11, B8.b bVar) {
            p026bb.n.g(abstractC0627d, "handler");
            p026bb.n.g(bVar, "dataBuilder");
            m mVar = (m) m.f33384m.b();
            if (mVar == null) {
                mVar = new m(null);
            }
            mVar.A(abstractC0627d, i10, i11, bVar);
            return mVar;
        }

        private a() {
        }
    }

    public /* synthetic */ m(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(AbstractC0627d abstractC0627d, int i10, int i11, B8.b bVar) {
        View viewW = abstractC0627d.W();
        p026bb.n.d(viewW);
        super.q(C2121q0.f(viewW), viewW.getId());
        this.f33385i = bVar;
        this.f33386j = i10;
        this.f33387k = i11;
    }

    @Override // p218p6.d
    public String b() {
        return "onGestureHandlerStateChange";
    }

    @Override // p218p6.d
    public boolean c() {
        return false;
    }

    @Override // p218p6.d
    public short i() {
        return (short) 0;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        a aVar = f33383l;
        B8.b bVar = this.f33385i;
        p026bb.n.d(bVar);
        return aVar.a(bVar, this.f33386j, this.f33387k);
    }

    @Override // p218p6.d
    public void x() {
        this.f33385i = null;
        this.f33386j = 0;
        this.f33387k = 0;
        f33384m.a(this);
    }

    private m() {
    }
}
