package p110ha;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p125ib.k;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f37314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f37315b;

    public c(View view, Function1 function1) {
        n.g(view, "view");
        this.f37314a = function1;
        this.f37315b = new WeakReference(view);
    }

    public final b a(View view, k kVar) {
        n.g(view, "thisRef");
        n.g(kVar, "property");
        View view2 = (View) this.f37315b.get();
        if (view2 != null) {
            return new a(kVar.getName(), view2, this.f37314a);
        }
        throw new IllegalStateException("Can't send the '" + kVar.getName() + "' event from the view that is deallocated");
    }
}
