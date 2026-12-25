package p205o7;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Z extends Fragment implements InterfaceC2725h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final WeakHashMap f40585r = new WeakHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b0 f40586q = new b0();

    public static Z a(Activity activity) {
        Z z10;
        WeakHashMap weakHashMap = f40585r;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (z10 = (Z) weakReference.get()) != null) {
            return z10;
        }
        try {
            Z z11 = (Z) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (z11 == null || z11.isRemoving()) {
                z11 = new Z();
                activity.getFragmentManager().beginTransaction().add(z11, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(z11));
            return z11;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e10);
        }
    }

    @Override // p205o7.InterfaceC2725h
    public final AbstractC2724g d(String str, Class cls) {
        return this.f40586q.a(str, cls);
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f40586q.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f40586q.f(i10, i11, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f40586q.c(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f40586q.i();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f40586q.e();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f40586q.g(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f40586q.d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f40586q.h();
    }

    @Override // p205o7.InterfaceC2725h
    public final Activity p() {
        return getActivity();
    }

    @Override // p205o7.InterfaceC2725h
    public final void t(String str, AbstractC2724g abstractC2724g) {
        this.f40586q.b(str, abstractC2724g);
    }
}
