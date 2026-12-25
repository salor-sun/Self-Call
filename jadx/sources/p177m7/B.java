package p177m7;

import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p219p7.AbstractC2807n;
import p219p7.h0;
import p219p7.i0;
import p289u7.a;
import p289u7.b;

/* JADX INFO: loaded from: classes2.dex */
abstract class B extends h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39342b;

    protected B(byte[] bArr) {
        AbstractC2807n.a(bArr.length == 25);
        this.f39342b = Arrays.hashCode(bArr);
    }

    protected static byte[] z(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // p219p7.i0
    public final a U1() {
        return b.z(x());
    }

    @Override // p219p7.i0
    public final int e() {
        return this.f39342b;
    }

    public final boolean equals(Object obj) {
        a aVarU1;
        if (!(obj instanceof i0)) {
            return false;
        }
        try {
            i0 i0Var = (i0) obj;
            if (i0Var.e() == this.f39342b && (aVarU1 = i0Var.U1()) != null) {
                return Arrays.equals(x(), (byte[]) b.x(aVarU1));
            }
            return false;
        } catch (RemoteException e10) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            return false;
        }
    }

    public final int hashCode() {
        return this.f39342b;
    }

    abstract byte[] x();
}
