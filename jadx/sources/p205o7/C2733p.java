package p205o7;

import A7.g;
import android.support.v4.media.session.b;
import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: o7.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2733p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f40634a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f40635b = Collections.synchronizedMap(new WeakHashMap());

    private final void f(boolean z10, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f40634a) {
            map = new HashMap(this.f40634a);
        }
        synchronized (this.f40635b) {
            map2 = new HashMap(this.f40635b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z10 || ((Boolean) entry.getValue()).booleanValue()) {
                b.a(entry.getKey());
                throw null;
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z10 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((g) entry2.getKey()).c(new p191n7.b(status));
            }
        }
    }

    final void b(g gVar, boolean z10) {
        this.f40635b.put(gVar, Boolean.valueOf(z10));
        gVar.a().a(new C2732o(this, gVar));
    }

    final void c(int i10, String str) {
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (str != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(str);
        }
        f(true, new Status(20, sb2.toString()));
    }

    public final void d() {
        f(false, C2722e.f40604F);
    }

    final boolean e() {
        return (this.f40634a.isEmpty() && this.f40635b.isEmpty()) ? false : true;
    }
}
