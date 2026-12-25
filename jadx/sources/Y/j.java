package Y;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;
import p225q.L;

/* JADX INFO: loaded from: classes.dex */
public interface j extends h {

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f18786r = new a();

        a() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    static /* synthetic */ boolean d(j jVar, KeyEvent keyEvent, p012ab.a aVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w");
        }
        if ((i10 & 2) != 0) {
            aVar = a.f18786r;
        }
        return jVar.c(keyEvent, aVar);
    }

    boolean a(androidx.compose.ui.focus.b bVar, Z.g gVar);

    void b();

    boolean c(KeyEvent keyEvent, p012ab.a aVar);

    boolean e(p142k0.b bVar, p012ab.a aVar);

    boolean f(KeyEvent keyEvent);

    androidx.compose.ui.focus.k g();

    void h(androidx.compose.ui.focus.k kVar);

    void i();

    androidx.compose.ui.e j();

    void k(d dVar);

    boolean l();

    boolean m(boolean z10, boolean z11, boolean z12, int i10);

    n n();

    Z.g o();

    void p(androidx.compose.ui.focus.k kVar);

    void q();

    boolean r(p086g0.c cVar, p012ab.a aVar);

    Boolean s(int i10, Z.g gVar, Function1 function1);

    L t();
}
