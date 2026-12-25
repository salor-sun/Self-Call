package K9;

import Na.AbstractC1199u;
import android.app.Activity;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements p081f9.b, p067e9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f8278a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p024b9.b f8279b;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(Activity activity) {
        activity.getWindow().addFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(Activity activity) {
        activity.getWindow().clearFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
    }

    private final Activity k() throws p053d9.d {
        p024b9.b bVar = this.f8279b;
        if (bVar == null) {
            n.t("moduleRegistry");
            bVar = null;
        }
        p067e9.a aVar = (p067e9.a) bVar.b(p067e9.a.class);
        if (aVar == null) {
            throw new p053d9.d();
        }
        if (aVar.a() == null) {
            throw new p053d9.d();
        }
        Activity activityA = aVar.a();
        n.d(activityA);
        return activityA;
    }

    @Override // p081f9.b
    public boolean a() {
        return !this.f8278a.isEmpty();
    }

    @Override // p081f9.b
    public void b(String str, Runnable runnable) throws p053d9.d {
        n.g(str, "tag");
        n.g(runnable, "done");
        final Activity activityK = k();
        if (!a()) {
            activityK.runOnUiThread(new Runnable() { // from class: K9.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.i(activityK);
                }
            });
        }
        this.f8278a.add(str);
        runnable.run();
    }

    @Override // p067e9.k
    public void c(p024b9.b bVar) {
        n.g(bVar, "moduleRegistry");
        this.f8279b = bVar;
    }

    @Override // p067e9.d
    public List e() {
        return AbstractC1199u.e(p081f9.b.class);
    }

    @Override // p081f9.b
    public void f(String str, Runnable runnable) throws p053d9.d {
        n.g(str, "tag");
        n.g(runnable, "done");
        final Activity activityK = k();
        if (this.f8278a.size() == 1 && this.f8278a.contains(str)) {
            activityK.runOnUiThread(new Runnable() { // from class: K9.b
                @Override // java.lang.Runnable
                public final void run() {
                    d.j(activityK);
                }
            });
        }
        this.f8278a.remove(str);
        runnable.run();
    }
}
