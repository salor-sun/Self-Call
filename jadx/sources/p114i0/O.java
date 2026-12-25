package p114i0;

import Ma.InterfaceC1153e;
import Na.AbstractC1199u;
import Qa.e;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.functions.Function2;
import p026bb.InterfaceC1951i;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C2521q f37411a = new C2521q(AbstractC1199u.l());

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a implements PointerInputEventHandler, InterfaceC1951i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function2 f37412a;

        a(Function2 function2) {
            this.f37412a = function2;
        }

        @Override // p026bb.InterfaceC1951i
        public final InterfaceC1153e b() {
            return this.f37412a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof PointerInputEventHandler) && (obj instanceof InterfaceC1951i)) {
                return n.c(b(), ((InterfaceC1951i) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final /* synthetic */ Object invoke(J j10, e eVar) {
            return this.f37412a.w(j10, eVar);
        }
    }

    public static final Q a(PointerInputEventHandler pointerInputEventHandler) {
        return new S(null, null, null, pointerInputEventHandler);
    }
}
