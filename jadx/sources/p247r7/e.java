package p247r7;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p177m7.C2663c;
import p205o7.InterfaceC2721d;
import p205o7.InterfaceC2728k;
import p219p7.AbstractC2800g;
import p219p7.C2797d;
import p219p7.C2812t;
import p303v7.d;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC2800g {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final C2812t f42472I;

    public e(Context context, Looper looper, C2797d c2797d, C2812t c2812t, InterfaceC2721d interfaceC2721d, InterfaceC2728k interfaceC2728k) {
        super(context, looper, 270, c2797d, interfaceC2721d, interfaceC2728k);
        this.f42472I = c2812t;
    }

    @Override // p219p7.AbstractC2796c
    protected final String C() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // p219p7.AbstractC2796c
    protected final String D() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // p219p7.AbstractC2796c
    protected final boolean G() {
        return true;
    }

    @Override // p219p7.AbstractC2796c, n7.a.f
    public final int m() {
        return 203400000;
    }

    @Override // p219p7.AbstractC2796c
    protected final /* synthetic */ IInterface q(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(iBinder);
    }

    @Override // p219p7.AbstractC2796c
    public final C2663c[] t() {
        return d.f44614b;
    }

    @Override // p219p7.AbstractC2796c
    protected final Bundle y() {
        return this.f42472I.b();
    }
}
