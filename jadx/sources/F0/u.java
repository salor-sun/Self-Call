package F0;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import java.util.WeakHashMap;
import p338y0.AbstractC3216i;
import p338y0.C3206d;
import p338y0.U0;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakHashMap f4987a = new WeakHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakHashMap f4988b = new WeakHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap f4989c = new WeakHashMap();

    public final ClickableSpan a(C3206d.C0618d c0618d) {
        WeakHashMap weakHashMap = this.f4989c;
        Object lVar = weakHashMap.get(c0618d);
        if (lVar == null) {
            lVar = new l((AbstractC3216i) c0618d.g());
            weakHashMap.put(c0618d, lVar);
        }
        return (ClickableSpan) lVar;
    }

    public final URLSpan b(C3206d.C0618d c0618d) {
        WeakHashMap weakHashMap = this.f4988b;
        Object uRLSpan = weakHashMap.get(c0618d);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(((AbstractC3216i.b) c0618d.g()).c());
            weakHashMap.put(c0618d, uRLSpan);
        }
        return (URLSpan) uRLSpan;
    }

    public final URLSpan c(U0 u10) {
        WeakHashMap weakHashMap = this.f4987a;
        Object uRLSpan = weakHashMap.get(u10);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(u10.a());
            weakHashMap.put(u10, uRLSpan);
        }
        return (URLSpan) uRLSpan;
    }
}
