package p025ba;

import Ma.y;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements j, e, i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final JavaScriptTypedArray f27311q;

    public m(JavaScriptTypedArray javaScriptTypedArray) {
        n.g(javaScriptTypedArray, "rawArray");
        this.f27311q = javaScriptTypedArray;
    }

    @Override // p025ba.i
    public JavaScriptTypedArray a() {
        return this.f27311q;
    }

    @Override // p025ba.j
    public int b() {
        return this.f27311q.b();
    }

    @Override // p025ba.e
    public /* bridge */ /* synthetic */ Object get(int i10) {
        return y.a(o(i10));
    }

    @Override // p025ba.j
    public int getLength() {
        return this.f27311q.getLength();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return e.a.a(this);
    }

    @Override // p025ba.j
    public int n() {
        return this.f27311q.n();
    }

    public int o(int i10) {
        if (i10 < 0 || i10 >= getLength()) {
            throw new IndexOutOfBoundsException();
        }
        return y.f(p(i10 * 4));
    }

    public int p(int i10) {
        return this.f27311q.read4Byte(i10);
    }

    @Override // p025ba.j
    public ByteBuffer toDirectBuffer() {
        return this.f27311q.toDirectBuffer();
    }

    @Override // p025ba.j
    public void write(byte[] bArr, int i10, int i11) {
        n.g(bArr, "buffer");
        this.f27311q.write(bArr, i10, i11);
    }
}
