package com.swmansion.gesturehandler.react;

import A8.AbstractC0627d;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C2121q0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends p218p6.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f33388k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final p073f1.f f33389l = new p073f1.f(7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WritableMap f33390i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short f33391j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WritableMap a(AbstractC0627d abstractC0627d) {
            p026bb.n.g(abstractC0627d, "handler");
            WritableMap writableMapCreateMap = Arguments.createMap();
            p026bb.n.f(writableMapCreateMap, "createMap(...)");
            writableMapCreateMap.putInt("handlerTag", abstractC0627d.T());
            writableMapCreateMap.putInt("state", abstractC0627d.S());
            writableMapCreateMap.putInt("numberOfTouches", abstractC0627d.V());
            writableMapCreateMap.putInt("eventType", abstractC0627d.U());
            writableMapCreateMap.putInt("pointerType", abstractC0627d.Q());
            WritableArray writableArrayT = abstractC0627d.t();
            if (writableArrayT != null) {
                writableMapCreateMap.putArray("changedTouches", writableArrayT);
            }
            WritableArray writableArrayS = abstractC0627d.s();
            if (writableArrayS != null) {
                writableMapCreateMap.putArray("allTouches", writableArrayS);
            }
            if (abstractC0627d.a0() && abstractC0627d.S() == 4) {
                writableMapCreateMap.putInt("state", 2);
            }
            return writableMapCreateMap;
        }

        public final n b(AbstractC0627d abstractC0627d) {
            p026bb.n.g(abstractC0627d, "handler");
            n nVar = (n) n.f33389l.b();
            if (nVar == null) {
                nVar = new n(null);
            }
            nVar.A(abstractC0627d);
            return nVar;
        }

        private a() {
        }
    }

    public /* synthetic */ n(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(AbstractC0627d abstractC0627d) {
        View viewW = abstractC0627d.W();
        p026bb.n.d(viewW);
        super.q(C2121q0.f(viewW), viewW.getId());
        this.f33390i = f33388k.a(abstractC0627d);
        this.f33391j = abstractC0627d.I();
    }

    @Override // p218p6.d
    public String b() {
        return "onGestureHandlerEvent";
    }

    @Override // p218p6.d
    public boolean c() {
        return true;
    }

    @Override // p218p6.d
    public short i() {
        return this.f33391j;
    }

    @Override // p218p6.d
    protected WritableMap l() {
        return this.f33390i;
    }

    @Override // p218p6.d
    public void x() {
        this.f33390i = null;
        f33389l.a(this);
    }

    private n() {
    }
}
