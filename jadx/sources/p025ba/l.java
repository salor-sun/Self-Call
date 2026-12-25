package p025ba;

import Ma.B;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements j, e, i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final JavaScriptTypedArray f27310q;

    public l(JavaScriptTypedArray javaScriptTypedArray) {
        n.g(javaScriptTypedArray, "rawArray");
        this.f27310q = javaScriptTypedArray;
    }

    @Override // p025ba.i
    public JavaScriptTypedArray a() {
        return this.f27310q;
    }

    @Override // p025ba.j
    public int b() {
        return this.f27310q.b();
    }

    @Override // p025ba.e
    public /* bridge */ /* synthetic */ Object get(int i10) {
        return B.a(o(i10));
    }

    @Override // p025ba.j
    public int getLength() {
        return this.f27310q.getLength();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return e.a.a(this);
    }

    @Override // p025ba.j
    public int n() {
        return this.f27310q.n();
    }

    public short o(int i10) {
        if (i10 < 0 || i10 >= getLength()) {
            throw new IndexOutOfBoundsException();
        }
        return B.f(p(i10 * 2));
    }

    public short p(int i10) {
        return this.f27310q.read2Byte(i10);
    }

    @Override // p025ba.j
    public ByteBuffer toDirectBuffer() {
        return this.f27310q.toDirectBuffer();
    }

    @Override // p025ba.j
    public void write(byte[] bArr, int i10, int i11) {
        n.g(bArr, "buffer");
        this.f27310q.write(bArr, i10, i11);
    }
}
