package p219p7;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;
import p177m7.C2661a;
import p317w7.p;

/* JADX INFO: loaded from: classes2.dex */
final class P extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC2796c f41209b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(AbstractC2796c abstractC2796c, Looper looper) {
        super(looper);
        Objects.requireNonNull(abstractC2796c);
        this.f41209b = abstractC2796c;
    }

    private static final void a(Message message) {
        Q q10 = (Q) message.obj;
        if (q10 != null) {
            q10.c();
        }
    }

    private static final boolean b(Message message) {
        int i10 = message.what;
        return i10 == 2 || i10 == 1 || i10 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        AbstractC2796c abstractC2796c = this.f41209b;
        if (abstractC2796c.f41240C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || ((i10 == 4 && !abstractC2796c.r()) || message.what == 5)) && !abstractC2796c.c()) {
            a(message);
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            abstractC2796c.d0(new C2661a(message.arg2));
            if (abstractC2796c.W() && !abstractC2796c.e0()) {
                abstractC2796c.T(3, null);
                return;
            }
            C2661a c2661aC0 = abstractC2796c.c0() != null ? abstractC2796c.c0() : new C2661a(8);
            abstractC2796c.f41256p.c(c2661aC0);
            abstractC2796c.J(c2661aC0);
            return;
        }
        if (i11 == 5) {
            C2661a c2661aC1 = abstractC2796c.c0() != null ? abstractC2796c.c0() : new C2661a(8);
            abstractC2796c.f41256p.c(c2661aC1);
            abstractC2796c.J(c2661aC1);
            return;
        }
        if (i11 == 3) {
            Object obj = message.obj;
            C2661a c2661a = new C2661a(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            abstractC2796c.f41256p.c(c2661a);
            abstractC2796c.J(c2661a);
            return;
        }
        if (i11 == 6) {
            abstractC2796c.T(5, null);
            if (abstractC2796c.a0() != null) {
                abstractC2796c.a0().x(message.arg2);
            }
            abstractC2796c.K(message.arg2);
            abstractC2796c.U(5, 1, null);
            return;
        }
        if (i11 == 2 && !abstractC2796c.p0()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((Q) message.obj).b();
            return;
        }
        int i12 = message.what;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 34);
        sb2.append("Don't know how to handle message: ");
        sb2.append(i12);
        Log.wtf("GmsClient", sb2.toString(), new Exception());
    }
}
