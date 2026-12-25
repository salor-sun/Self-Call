package com.facebook.react;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.t0;

/* JADX INFO: renamed from: com.facebook.react.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2146y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f30999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Z f31000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f31002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.facebook.react.devsupport.U f31003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f31004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC2147z f31005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private O5.a f31006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f31007i;

    public C2146y(Activity activity, InterfaceC2147z interfaceC2147z, String str, Bundle bundle) {
        p026bb.n.g(activity, "activity");
        this.f31007i = Q5.i.b();
        this.f30999a = activity;
        this.f31001c = str;
        this.f31002d = bundle;
        this.f31003e = new com.facebook.react.devsupport.U();
        this.f31005g = interfaceC2147z;
    }

    private final M5.e d() {
        O o10;
        I iC;
        if (Q5.i.a()) {
            InterfaceC2147z interfaceC2147z = this.f31005g;
            if ((interfaceC2147z != null ? interfaceC2147z.getDevSupportManager() : null) != null) {
                InterfaceC2147z interfaceC2147z2 = this.f31005g;
                if (interfaceC2147z2 != null) {
                    return interfaceC2147z2.getDevSupportManager();
                }
                return null;
            }
        }
        O o11 = this.f31004f;
        if (o11 != null && o11.g()) {
            O o12 = this.f31004f;
            if ((o12 != null ? o12.c() : null) != null && (o10 = this.f31004f) != null && (iC = o10.c()) != null) {
                return iC.E();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(C2146y c2146y) {
        O o10;
        I iC;
        O o11 = c2146y.f31004f;
        if (o11 == null || !o11.g()) {
            return;
        }
        O o12 = c2146y.f31004f;
        if ((o12 != null ? o12.c() : null) == null || (o10 = c2146y.f31004f) == null || (iC = o10.c()) == null) {
            return;
        }
        iC.k0();
    }

    protected Z b() {
        Z z10 = new Z(this.f30999a);
        z10.setIsFabric(this.f31007i);
        return z10;
    }

    public final ReactContext c() {
        if (!Q5.i.a()) {
            return e().D();
        }
        InterfaceC2147z interfaceC2147z = this.f31005g;
        if (interfaceC2147z == null || interfaceC2147z == null) {
            return null;
        }
        return interfaceC2147z.i();
    }

    public final I e() {
        O o10 = this.f31004f;
        if (o10 == null) {
            throw new IllegalStateException("Cannot get ReactInstanceManager without a ReactNativeHost.");
        }
        I iC = o10.c();
        p026bb.n.f(iC, "getReactInstanceManager(...)");
        return iC;
    }

    public final Z f() {
        if (!Q5.i.a()) {
            return this.f31000b;
        }
        O5.a aVar = this.f31006h;
        if (aVar != null) {
            return (Z) (aVar != null ? aVar.a() : null);
        }
        return null;
    }

    public final void g(String str) {
        p026bb.n.g(str, "appKey");
        if (Q5.i.a()) {
            InterfaceC2147z interfaceC2147z = this.f31005g;
            if (this.f31006h == null && interfaceC2147z != null) {
                this.f31006h = interfaceC2147z.f(this.f30999a, str, this.f31002d);
            }
            O5.a aVar = this.f31006h;
            if (aVar != null) {
                aVar.start();
                return;
            }
            return;
        }
        if (this.f31000b != null) {
            throw new IllegalStateException("Cannot loadApp while app is already running.");
        }
        Z zB = b();
        this.f31000b = zB;
        O o10 = this.f31004f;
        if (o10 == null || zB == null) {
            return;
        }
        zB.u(o10 != null ? o10.c() : null, str, this.f31002d);
    }

    public final void h(int i10, int i11, Intent intent, boolean z10) {
        O o10;
        I iC;
        InterfaceC2147z interfaceC2147z;
        if (Q5.i.a() && (interfaceC2147z = this.f31005g) != null && z10) {
            if (interfaceC2147z != null) {
                interfaceC2147z.onActivityResult(this.f30999a, i10, i11, intent);
                return;
            }
            return;
        }
        O o11 = this.f31004f;
        if (o11 == null || !o11.g() || !z10 || (o10 = this.f31004f) == null || (iC = o10.c()) == null) {
            return;
        }
        iC.V(this.f30999a, i10, i11, intent);
    }

    public final boolean i() {
        I iC;
        InterfaceC2147z interfaceC2147z;
        if (Q5.i.a() && (interfaceC2147z = this.f31005g) != null) {
            if (interfaceC2147z != null) {
                interfaceC2147z.e();
            }
            return true;
        }
        O o10 = this.f31004f;
        if (o10 == null || !o10.g()) {
            return false;
        }
        O o11 = this.f31004f;
        if (o11 != null && (iC = o11.c()) != null) {
            iC.W();
        }
        return true;
    }

    public final void j(Configuration configuration) {
        InterfaceC2147z interfaceC2147z;
        if (Q5.i.a() && (interfaceC2147z = this.f31005g) != null) {
            if (interfaceC2147z != null) {
                Activity activity = this.f30999a;
                if (activity == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                interfaceC2147z.h(activity);
                return;
            }
            return;
        }
        O o10 = this.f31004f;
        if (o10 == null || !o10.g()) {
            return;
        }
        I iE = e();
        Activity activity2 = this.f30999a;
        if (activity2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        iE.X(activity2, configuration);
    }

    public final void k() {
        O o10;
        I iC;
        InterfaceC2147z interfaceC2147z;
        x();
        if (Q5.i.a() && (interfaceC2147z = this.f31005g) != null) {
            if (interfaceC2147z != null) {
                interfaceC2147z.l(this.f30999a);
                return;
            }
            return;
        }
        O o11 = this.f31004f;
        if (o11 == null || !o11.g() || (o10 = this.f31004f) == null || (iC = o10.c()) == null) {
            return;
        }
        iC.Z(this.f30999a);
    }

    public final void l() {
        O o10;
        I iC;
        InterfaceC2147z interfaceC2147z;
        if (Q5.i.a() && (interfaceC2147z = this.f31005g) != null) {
            if (interfaceC2147z != null) {
                interfaceC2147z.j(this.f30999a);
                return;
            }
            return;
        }
        O o11 = this.f31004f;
        if (o11 == null || !o11.g() || (o10 = this.f31004f) == null || (iC = o10.c()) == null) {
            return;
        }
        iC.b0(this.f30999a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m() {
        O o10;
        I iC;
        InterfaceC2147z interfaceC2147z;
        if (!(this.f30999a instanceof Z5.a)) {
            throw new ClassCastException("Host Activity `" + this.f30999a.getClass().getSimpleName() + "` does not implement DefaultHardwareBackBtnHandler");
        }
        if (Q5.i.a() && (interfaceC2147z = this.f31005g) != null) {
            if (interfaceC2147z != null) {
                Activity activity = this.f30999a;
                p026bb.n.e(activity, "null cannot be cast to non-null type com.facebook.react.modules.core.DefaultHardwareBackBtnHandler");
                interfaceC2147z.k(activity, (Z5.a) activity);
                return;
            }
            return;
        }
        O o11 = this.f31004f;
        if (o11 == null || !o11.g() || (o10 = this.f31004f) == null || (iC = o10.c()) == null) {
            return;
        }
        Activity activity2 = this.f30999a;
        p026bb.n.e(activity2, "null cannot be cast to non-null type com.facebook.react.modules.core.DefaultHardwareBackBtnHandler");
        iC.d0(activity2, (Z5.a) activity2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public final boolean n(int i10, KeyEvent keyEvent) {
        O o10;
        O o11;
        p026bb.n.g(keyEvent, "event");
        if (i10 != 90) {
            return false;
        }
        if (Q5.i.a()) {
            InterfaceC2147z interfaceC2147z = this.f31005g;
            if ((interfaceC2147z != null ? interfaceC2147z.getDevSupportManager() : null) == null) {
                o10 = this.f31004f;
                return o10 != null ? false : false;
            }
        } else {
            o10 = this.f31004f;
            if (o10 != null || !o10.g() || (o11 = this.f31004f) == null || !o11.f()) {
                return false;
            }
        }
        keyEvent.startTracking();
        return true;
    }

    public final boolean o(int i10) {
        O o10;
        I iC;
        InterfaceC2147z interfaceC2147z;
        if (i10 != 90) {
            return false;
        }
        if (Q5.i.a() && (interfaceC2147z = this.f31005g) != null) {
            M5.e eVarG = interfaceC2147z != null ? interfaceC2147z.getDevSupportManager() : null;
            if (eVarG == null || (eVarG instanceof t0)) {
                return false;
            }
            eVarG.B();
            return true;
        }
        O o11 = this.f31004f;
        if (o11 == null || !o11.g() || (o10 = this.f31004f) == null || !o10.f()) {
            return false;
        }
        O o12 = this.f31004f;
        if (o12 != null && (iC = o12.c()) != null) {
            iC.s0();
        }
        return true;
    }

    public final boolean p(Intent intent) {
        I iC;
        InterfaceC2147z interfaceC2147z;
        p026bb.n.g(intent, "intent");
        if (Q5.i.a() && (interfaceC2147z = this.f31005g) != null) {
            if (interfaceC2147z != null) {
                interfaceC2147z.onNewIntent(intent);
            }
            return true;
        }
        O o10 = this.f31004f;
        if (o10 == null || !o10.g()) {
            return false;
        }
        O o11 = this.f31004f;
        if (o11 != null && (iC = o11.c()) != null) {
            iC.f0(intent);
        }
        return true;
    }

    public final void q() {
        O o10;
        I iC;
        InterfaceC2147z interfaceC2147z;
        if (Q5.i.a() && (interfaceC2147z = this.f31005g) != null) {
            if (interfaceC2147z != null) {
                interfaceC2147z.n(this.f30999a);
                return;
            }
            return;
        }
        O o11 = this.f31004f;
        if (o11 == null || !o11.g() || (o10 = this.f31004f) == null || (iC = o10.c()) == null) {
            return;
        }
        iC.g0(this.f30999a);
    }

    public final void r(boolean z10) {
        O o10;
        I iC;
        InterfaceC2147z interfaceC2147z;
        if (Q5.i.a() && (interfaceC2147z = this.f31005g) != null) {
            if (interfaceC2147z != null) {
                interfaceC2147z.onWindowFocusChange(z10);
                return;
            }
            return;
        }
        O o11 = this.f31004f;
        if (o11 == null || !o11.g() || (o10 = this.f31004f) == null || (iC = o10.c()) == null) {
            return;
        }
        iC.h0(z10);
    }

    public final void s() {
        M5.e eVarD = d();
        if (eVarD == null) {
            return;
        }
        if (!(eVarD instanceof t0)) {
            eVarD.x();
            return;
        }
        if (!Q5.i.a()) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.x
                @Override // java.lang.Runnable
                public final void run() {
                    C2146y.t(this.f30998q);
                }
            });
            return;
        }
        InterfaceC2147z interfaceC2147z = this.f31005g;
        if (interfaceC2147z != null) {
            interfaceC2147z.d("ReactDelegate.reload()");
        }
    }

    public final void u(Z z10) {
        this.f31000b = z10;
    }

    public final void v(O5.a aVar) {
        this.f31006h = aVar;
    }

    public final boolean w(int i10, KeyEvent keyEvent) {
        M5.e eVarD = d();
        if (eVarD != null && !(eVarD instanceof t0)) {
            if (i10 == 82) {
                eVarD.B();
                return true;
            }
            com.facebook.react.devsupport.U u10 = this.f31003e;
            if (p026bb.n.c(u10 != null ? Boolean.valueOf(u10.b(i10, this.f30999a.getCurrentFocus())) : null, Boolean.TRUE)) {
                eVarD.x();
                return true;
            }
        }
        return false;
    }

    public final void x() {
        if (Q5.i.a()) {
            O5.a aVar = this.f31006h;
            if (aVar != null) {
                aVar.stop();
            }
            this.f31006h = null;
            return;
        }
        Z z10 = this.f31000b;
        if (z10 != null) {
            if (z10 != null) {
                z10.v();
            }
            this.f31000b = null;
        }
    }

    public C2146y(Activity activity, O o10, String str, Bundle bundle, boolean z10) {
        p026bb.n.g(activity, "activity");
        Q5.i.b();
        this.f31007i = z10;
        this.f30999a = activity;
        this.f31001c = str;
        this.f31002d = bundle;
        this.f31003e = new com.facebook.react.devsupport.U();
        this.f31004f = o10;
    }
}
