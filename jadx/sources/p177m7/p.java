package p177m7;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.util.a;
import java.util.Arrays;
import p219p7.AbstractC2807n;
import p317w7.e;
import p317w7.i;
import p317w7.m;
import p317w7.s;

/* JADX INFO: loaded from: classes2.dex */
public class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p f39380b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f39381a;

    public p(Context context) {
        this.f39381a = context.getApplicationContext();
    }

    public static p a(Context context) {
        AbstractC2807n.f(context);
        synchronized (p.class) {
            try {
                if (f39380b == null) {
                    F.a(context);
                    f39380b = new p(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f39380b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final boolean b(PackageInfo packageInfo, boolean z10) {
        i iVarP;
        if (packageInfo == null) {
            return false;
        }
        if (z10 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        try {
            i iVar = z10 ? E.f39348c : E.f39347b;
            int i10 = a.f31307b;
            int i11 = Build.VERSION.SDK_INT;
            if (i11 < 28) {
                Signature[] signatureArr = packageInfo.signatures;
                byte[] byteArray = null;
                if (signatureArr != null && signatureArr.length == 1) {
                    byteArray = signatureArr[0].toByteArray();
                }
                iVarP = byteArray != null ? i.q(byteArray) : i.p();
            } else {
                s.a(i11 >= 28);
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    iVarP = i.p();
                } else {
                    int i12 = i.f44967s;
                    e eVar = new e();
                    for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                        eVar.b(signature.toByteArray());
                    }
                    iVarP = eVar.c();
                }
            }
            if (iVarP.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            i iVarN = iVarP.n();
            int size = iVarN.size();
            int i13 = 0;
            while (i13 < size) {
                byte[] bArr = (byte[]) iVarN.get(i13);
                m mVarY = iVar.listIterator(0);
                do {
                    int i14 = i13 + 1;
                    if (!mVarY.hasNext()) {
                        i13 = i14;
                    }
                } while (!Arrays.equals(bArr, (byte[]) mVarY.next()));
                return true;
            }
            return false;
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            return (z10 ? c(packageInfo, E.f39346a) : c(packageInfo, E.f39346a[0])) != null;
        }
    }

    private static B c(PackageInfo packageInfo, B... bArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            C c10 = new C(packageInfo.signatures[0].toByteArray());
            for (int i10 = 0; i10 < bArr.length; i10++) {
                if (bArr[i10].equals(c10)) {
                    return bArr[i10];
                }
            }
        }
        return null;
    }
}
