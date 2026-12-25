package p205o7;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.i;
import androidx.fragment.app.j;
import androidx.fragment.app.q;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends i implements InterfaceC2725h {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final WeakHashMap f40602u0 = new WeakHashMap();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final b0 f40603t0 = new b0();

    public static c0 W1(j jVar) {
        c0 c0Var;
        q qVarH0 = jVar.h0();
        WeakHashMap weakHashMap = f40602u0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(jVar);
        if (weakReference != null && (c0Var = (c0) weakReference.get()) != null) {
            return c0Var;
        }
        try {
            c0 c0Var2 = (c0) qVarH0.h0("SLifecycleFragmentImpl");
            if (c0Var2 == null || c0Var2.u0()) {
                c0Var2 = new c0();
                qVarH0.m().e(c0Var2, "SLifecycleFragmentImpl").h();
            }
            weakHashMap.put(jVar, new WeakReference(c0Var2));
            return c0Var2;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
        }
    }

    @Override // androidx.fragment.app.i
    public final void E0(Bundle bundle) {
        super.E0(bundle);
        this.f40603t0.c(bundle);
    }

    @Override // androidx.fragment.app.i
    public final void J0() {
        super.J0();
        this.f40603t0.i();
    }

    @Override // androidx.fragment.app.i
    public final void Z0() {
        super.Z0();
        this.f40603t0.e();
    }

    @Override // androidx.fragment.app.i
    public final void a1(Bundle bundle) {
        super.a1(bundle);
        this.f40603t0.g(bundle);
    }

    @Override // androidx.fragment.app.i
    public final void b1() {
        super.b1();
        this.f40603t0.d();
    }

    @Override // androidx.fragment.app.i
    public final void c1() {
        super.c1();
        this.f40603t0.h();
    }

    @Override // p205o7.InterfaceC2725h
    public final AbstractC2724g d(String str, Class cls) {
        return this.f40603t0.a(str, cls);
    }

    @Override // p205o7.InterfaceC2725h
    public final Activity p() {
        return B();
    }

    @Override // p205o7.InterfaceC2725h
    public final void t(String str, AbstractC2724g abstractC2724g) {
        this.f40603t0.b(str, abstractC2724g);
    }

    @Override // androidx.fragment.app.i
    public final void x(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.x(str, fileDescriptor, printWriter, strArr);
        this.f40603t0.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.fragment.app.i
    public final void z0(int i10, int i11, Intent intent) {
        super.z0(i10, i11, intent);
        this.f40603t0.f(i10, i11, intent);
    }
}
