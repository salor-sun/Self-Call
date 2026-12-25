package p193n9;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f39890a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39892c;

    public final void a(byte[] bArr) {
        n.g(bArr, "data");
        this.f39892c = true;
        this.f39890a.add(bArr);
    }

    public final byte[] b() {
        Iterator it = this.f39890a.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        Iterator it2 = this.f39890a.iterator();
        while (it2.hasNext()) {
            byteBufferAllocate.put((byte[]) it2.next());
        }
        this.f39890a.clear();
        this.f39892c = true;
        this.f39891b = true;
        byte[] bArrArray = byteBufferAllocate.array();
        n.f(bArrArray, "array(...)");
        return bArrArray;
    }

    public final boolean c() {
        return this.f39892c;
    }
}
