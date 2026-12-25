package p336xc;

import Cc.AbstractC0714l;
import Cc.C0710h;
import Cc.C0713k;
import Qa.b;
import Qa.e;
import Qa.f;
import Qa.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J extends Qa.a implements f {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f45302r = new a(null);

    public static final class a extends b {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final J d(i.b bVar) {
            if (bVar instanceof J) {
                return (J) bVar;
            }
            return null;
        }

        private a() {
            super(f.f13808c, new Function1() { // from class: xc.I
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return J.a.d((i.b) obj);
                }
            });
        }
    }

    public J() {
        super(f.f13808c);
    }

    public static /* synthetic */ J Y0(J j10, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return j10.X0(i10, str);
    }

    @Override // Qa.f
    public final void Q0(e eVar) {
        n.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C0710h) eVar).r();
    }

    @Override // Qa.f
    public final e T(e eVar) {
        return new C0710h(this, eVar);
    }

    public abstract void V0(i iVar, Runnable runnable);

    public boolean W0(i iVar) {
        return true;
    }

    public J X0(int i10, String str) {
        AbstractC0714l.a(i10);
        return new C0713k(this, i10, str);
    }

    @Override // Qa.a, Qa.i.b, Qa.i
    public i.b m(i.c cVar) {
        return f.a.a(this, cVar);
    }

    @Override // Qa.a, Qa.i
    public i p0(i.c cVar) {
        return f.a.b(this, cVar);
    }

    public String toString() {
        return S.a(this) + '@' + S.b(this);
    }
}
