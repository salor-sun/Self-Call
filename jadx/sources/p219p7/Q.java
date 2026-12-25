package p219p7;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f41210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f41211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC2796c f41212c;

    public Q(AbstractC2796c abstractC2796c, Object obj) {
        Objects.requireNonNull(abstractC2796c);
        this.f41212c = abstractC2796c;
        this.f41210a = obj;
        this.f41211b = false;
    }

    protected abstract void a(Object obj);

    public final void b() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f41210a;
                if (this.f41211b) {
                    String string = toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 47);
                    sb2.append("Callback proxy ");
                    sb2.append(string);
                    sb2.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb2.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f41211b = true;
        }
        c();
    }

    public final void c() {
        d();
        AbstractC2796c abstractC2796c = this.f41212c;
        synchronized (abstractC2796c.Z()) {
            abstractC2796c.Z().remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.f41210a = null;
        }
    }
}
