package p205o7;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p225q.C2856a;
import p317w7.p;

/* JADX INFO: loaded from: classes2.dex */
final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f40594a = Collections.synchronizedMap(new C2856a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40595b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f40596c;

    b0() {
    }

    final AbstractC2724g a(String str, Class cls) {
        return (AbstractC2724g) cls.cast(this.f40594a.get(str));
    }

    final void b(String str, AbstractC2724g abstractC2724g) {
        Map map = this.f40594a;
        if (map.containsKey(str)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 59);
            sb2.append("LifecycleCallback with tag ");
            sb2.append(str);
            sb2.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb2.toString());
        }
        map.put(str, abstractC2724g);
        if (this.f40595b > 0) {
            new p(Looper.getMainLooper()).post(new a0(this, abstractC2724g, str));
        }
    }

    final void c(Bundle bundle) {
        this.f40595b = 1;
        this.f40596c = bundle;
        for (Map.Entry entry : this.f40594a.entrySet()) {
            ((AbstractC2724g) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    final void d() {
        this.f40595b = 2;
        Iterator it = this.f40594a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2724g) it.next()).j();
        }
    }

    final void e() {
        this.f40595b = 3;
        Iterator it = this.f40594a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2724g) it.next()).h();
        }
    }

    final void f(int i10, int i11, Intent intent) {
        Iterator it = this.f40594a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2724g) it.next()).e(i10, i11, intent);
        }
    }

    final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f40594a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((AbstractC2724g) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    final void h() {
        this.f40595b = 4;
        Iterator it = this.f40594a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2724g) it.next()).k();
        }
    }

    final void i() {
        this.f40595b = 5;
        Iterator it = this.f40594a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2724g) it.next()).g();
        }
    }

    final void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Iterator it = this.f40594a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2724g) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    final /* synthetic */ int k() {
        return this.f40595b;
    }

    final /* synthetic */ Bundle l() {
        return this.f40596c;
    }
}
