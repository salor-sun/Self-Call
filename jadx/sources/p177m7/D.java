package p177m7;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
abstract class D extends B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final WeakReference f39344d = new WeakReference(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeakReference f39345c;

    D(byte[] bArr) {
        super(bArr);
        this.f39345c = f39344d;
    }

    protected abstract byte[] o2();

    @Override // p177m7.B
    final byte[] x() {
        byte[] bArrO2;
        synchronized (this) {
            try {
                bArrO2 = (byte[]) this.f39345c.get();
                if (bArrO2 == null) {
                    bArrO2 = o2();
                    this.f39345c = new WeakReference(bArrO2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrO2;
    }
}
