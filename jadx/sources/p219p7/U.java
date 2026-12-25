package p219p7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;
import p177m7.C2661a;

/* JADX INFO: loaded from: classes2.dex */
public final class U extends J {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f41217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ AbstractC2796c f41218h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(AbstractC2796c abstractC2796c, int i10, IBinder iBinder, Bundle bundle) {
        super(abstractC2796c, i10, bundle);
        Objects.requireNonNull(abstractC2796c);
        this.f41218h = abstractC2796c;
        this.f41217g = iBinder;
    }

    @Override // p219p7.J
    protected final boolean e() {
        try {
            IBinder iBinder = this.f41217g;
            AbstractC2807n.f(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC2796c abstractC2796c = this.f41218h;
            if (!abstractC2796c.C().equals(interfaceDescriptor)) {
                String strC = abstractC2796c.C();
                StringBuilder sb2 = new StringBuilder(String.valueOf(strC).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb2.append("service descriptor mismatch: ");
                sb2.append(strC);
                sb2.append(" vs. ");
                sb2.append(interfaceDescriptor);
                Log.w("GmsClient", sb2.toString());
                return false;
            }
            IInterface iInterfaceQ = abstractC2796c.q(this.f41217g);
            if (iInterfaceQ == null || !(abstractC2796c.U(2, 4, iInterfaceQ) || abstractC2796c.U(3, 4, iInterfaceQ))) {
                return false;
            }
            abstractC2796c.d0(null);
            AbstractC2796c.a aVarA0 = abstractC2796c.a0();
            Bundle bundleV = abstractC2796c.v();
            if (aVarA0 == null) {
                return true;
            }
            abstractC2796c.a0().t(bundleV);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // p219p7.J
    protected final void f(C2661a c2661a) {
        AbstractC2796c abstractC2796c = this.f41218h;
        if (abstractC2796c.b0() != null) {
            abstractC2796c.b0().z(c2661a);
        }
        abstractC2796c.J(c2661a);
    }
}
