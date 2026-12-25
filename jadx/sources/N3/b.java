package N3;

import F3.v;
import Z3.k;

/* JADX INFO: loaded from: classes.dex */
public class b implements v {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte[] f11445q;

    public b(byte[] bArr) {
        this.f11445q = (byte[]) k.d(bArr);
    }

    @Override // F3.v
    public int a() {
        return this.f11445q.length;
    }

    @Override // F3.v
    public Class b() {
        return byte[].class;
    }

    @Override // F3.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f11445q;
    }

    @Override // F3.v
    public void recycle() {
    }
}
