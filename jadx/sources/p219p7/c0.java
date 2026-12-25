package p219p7;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class c0 implements Handler.Callback {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ d0 f41268q;

    /* synthetic */ c0(d0 d0Var, byte[] bArr) {
        Objects.requireNonNull(d0Var);
        this.f41268q = d0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            d0 d0Var = this.f41268q;
            synchronized (d0Var.f()) {
                try {
                    a0 a0Var = (a0) message.obj;
                    b0 b0Var = (b0) d0Var.f().get(a0Var);
                    if (b0Var != null && b0Var.g()) {
                        if (b0Var.d()) {
                            b0Var.a("GmsClientSupervisor");
                        }
                        d0Var.f().remove(a0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        d0 d0Var2 = this.f41268q;
        synchronized (d0Var2.f()) {
            try {
                a0 a0Var2 = (a0) message.obj;
                b0 b0Var2 = (b0) d0Var2.f().get(a0Var2);
                if (b0Var2 != null && b0Var2.e() == 3) {
                    String strValueOf = String.valueOf(a0Var2);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47);
                    sb2.append("Timeout waiting for ServiceConnection callback ");
                    sb2.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb2.toString(), new Exception());
                    ComponentName componentNameI = b0Var2.i();
                    if (componentNameI == null) {
                        componentNameI = a0Var2.c();
                    }
                    if (componentNameI == null) {
                        String strB = a0Var2.b();
                        AbstractC2807n.f(strB);
                        componentNameI = new ComponentName(strB, "unknown");
                    }
                    b0Var2.onServiceDisconnected(componentNameI);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
