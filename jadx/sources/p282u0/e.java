package p282u0;

import Ma.D;
import android.os.CancellationSignal;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.p;
import p336xc.AbstractC3149k;
import p336xc.InterfaceC3173w0;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    static final class a extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ CancellationSignal f43386r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CancellationSignal cancellationSignal) {
            super(1);
            this.f43386r = cancellationSignal;
        }

        public final void a(Throwable th) {
            if (th != null) {
                this.f43386r.cancel();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Throwable) obj);
            return D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3173w0 c(N n10, CancellationSignal cancellationSignal, Function2 function2) {
        final InterfaceC3173w0 interfaceC3173w0D = AbstractC3149k.d(n10, null, null, function2, 3, null);
        interfaceC3173w0D.S(new a(cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: u0.d
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                e.d(interfaceC3173w0D);
            }
        });
        return interfaceC3173w0D;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(InterfaceC3173w0 interfaceC3173w0) {
        InterfaceC3173w0.a.a(interfaceC3173w0, null, 1, null);
    }
}
