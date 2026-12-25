package p025ba;

import Ma.x;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements j, e, i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final JavaScriptTypedArray f27313q;

    public o(JavaScriptTypedArray javaScriptTypedArray) {
        n.g(javaScriptTypedArray, "rawArray");
        this.f27313q = javaScriptTypedArray;
    }

    @Override // p025ba.i
    public JavaScriptTypedArray a() {
        return this.f27313q;
    }

    @Override // p025ba.j
    public int b() {
        return this.f27313q.b();
    }

    @Override // p025ba.e
    public /* bridge */ /* synthetic */ Object get(int i10) {
        return x.a(o(i10));
    }

    @Override // p025ba.j
    public int getLength() {
        return this.f27313q.getLength();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return e.a.a(this);
    }

    @Override // p025ba.j
    public int n() {
        return this.f27313q.n();
    }

    public byte o(int i10) {
        if (i10 < 0 || i10 >= getLength()) {
            throw new IndexOutOfBoundsException();
        }
        return x.f(p(i10));
    }

    public byte p(int i10) {
        return this.f27313q.readByte(i10);
    }

    @Override // p025ba.j
    public ByteBuffer toDirectBuffer() {
        return this.f27313q.toDirectBuffer();
    }

    @Override // p025ba.j
    public void write(byte[] bArr, int i10, int i11) {
        n.g(bArr, "buffer");
        this.f27313q.write(bArr, i10, i11);
    }
}
