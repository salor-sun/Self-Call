package p025ba;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements j, e, i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final JavaScriptTypedArray f27305q;

    public f(JavaScriptTypedArray javaScriptTypedArray) {
        n.g(javaScriptTypedArray, "rawArray");
        this.f27305q = javaScriptTypedArray;
    }

    @Override // p025ba.i
    public JavaScriptTypedArray a() {
        return this.f27305q;
    }

    @Override // p025ba.j
    public int b() {
        return this.f27305q.b();
    }

    @Override // p025ba.j
    public int getLength() {
        return this.f27305q.getLength();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return e.a.a(this);
    }

    @Override // p025ba.j
    public int n() {
        return this.f27305q.n();
    }

    @Override // p025ba.e
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Short get(int i10) {
        if (i10 < 0 || i10 >= getLength()) {
            throw new IndexOutOfBoundsException();
        }
        return Short.valueOf(p(i10 * 2));
    }

    public short p(int i10) {
        return this.f27305q.read2Byte(i10);
    }

    @Override // p025ba.j
    public ByteBuffer toDirectBuffer() {
        return this.f27305q.toDirectBuffer();
    }

    @Override // p025ba.j
    public void write(byte[] bArr, int i10, int i11) {
        n.g(bArr, "buffer");
        this.f27305q.write(bArr, i10, i11);
    }
}
