package U1;

import G1.AbstractC0899v;
import G1.Y;
import android.content.Context;
import android.os.Build;

/* JADX INFO: renamed from: U1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1500j implements InterfaceC1507q.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f17305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p009a8.q f17306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p009a8.q f17307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17309f;

    public C1500j() {
        this.f17308e = 0;
        this.f17309f = false;
        this.f17305b = null;
        this.f17306c = null;
        this.f17307d = null;
    }

    private boolean c() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return true;
        }
        Context context = this.f17305b;
        return context != null && i10 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // U1.InterfaceC1507q.b
    public InterfaceC1507q b(InterfaceC1507q.a aVar) {
        p009a8.q qVar;
        int i10 = this.f17308e;
        if (i10 != 1 && (i10 != 0 || !c())) {
            return new P.b().b(aVar);
        }
        int iK = D1.I.k(aVar.f17317c.f3357o);
        AbstractC0899v.g("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + Y.x0(iK));
        p009a8.q qVar2 = this.f17306c;
        C1493c.b bVar = (qVar2 == null || (qVar = this.f17307d) == null) ? new C1493c.b(iK) : new C1493c.b(qVar2, qVar);
        bVar.f(this.f17309f);
        return bVar.b(aVar);
    }

    public C1500j(Context context) {
        this(context, null, null);
    }

    public C1500j(Context context, p009a8.q qVar, p009a8.q qVar2) {
        this.f17305b = context;
        this.f17308e = 0;
        this.f17309f = false;
        this.f17306c = qVar;
        this.f17307d = qVar2;
    }
}
