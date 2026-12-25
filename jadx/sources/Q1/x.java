package Q1;

import G1.Y;
import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Build;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    private static final class a {
        public static boolean a(Throwable th) {
            return th instanceof MediaDrmResetException;
        }
    }

    public static byte[] a(I1.f fVar, String str, byte[] bArr, Map map) throws N {
        I1.A a10 = new I1.A(fVar);
        I1.n nVarA = new I1.n.b().j(str).e(map).d(2).c(bArr).b(1).a();
        int i10 = 0;
        I1.n nVarA2 = nVarA;
        while (true) {
            try {
                I1.l lVar = new I1.l(a10, nVarA2);
                try {
                    try {
                        byte[] bArrB = p037c8.a.b(lVar);
                        Y.p(lVar);
                        return bArrB;
                    } catch (I1.w e10) {
                        String strC = c(e10, i10);
                        if (strC == null) {
                            throw e10;
                        }
                        i10++;
                        nVarA2 = nVarA2.a().j(strC).a();
                        Y.p(lVar);
                    }
                } catch (Throwable th) {
                    Y.p(lVar);
                    throw th;
                }
            } catch (Exception e11) {
                throw new N(nVarA, a10.q(), a10.h(), a10.p(), e11);
            }
        }
    }

    public static int b(Throwable th, int i10) {
        if (th instanceof MediaDrm.MediaDrmStateException) {
            return Y.e0(Y.f0(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        }
        if (a.a(th)) {
            return 6006;
        }
        if ((th instanceof NotProvisionedException) || d(th)) {
            return 6002;
        }
        if (th instanceof DeniedByServerException) {
            return 6007;
        }
        if (th instanceof O) {
            return 6001;
        }
        if (th instanceof C1252h.e) {
            return 6003;
        }
        if (th instanceof L) {
            return 6008;
        }
        if (i10 == 1) {
            return 6006;
        }
        if (i10 == 2) {
            return 6004;
        }
        if (i10 == 3) {
            return 6002;
        }
        throw new IllegalArgumentException();
    }

    private static String c(I1.w wVar, int i10) {
        Map map;
        List list;
        int i11 = wVar.f7476t;
        if ((i11 != 307 && i11 != 308) || i10 >= 5 || (map = wVar.f7478v) == null || (list = (List) map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    public static boolean d(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean e(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
