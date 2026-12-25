package J3;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0116b f7789a;

    /* JADX INFO: renamed from: J3.b$b, reason: collision with other inner class name */
    public interface InterfaceC0116b {
        Class a();

        Object b(byte[] bArr);
    }

    public b(InterfaceC0116b interfaceC0116b) {
        this.f7789a = interfaceC0116b;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(byte[] bArr, int i10, int i11, D3.h hVar) {
        return new n.a(new Y3.c(bArr), new c(bArr, this.f7789a));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(byte[] bArr) {
        return true;
    }

    public static class a implements o {

        /* JADX INFO: renamed from: J3.b$a$a, reason: collision with other inner class name */
        class C0115a implements InterfaceC0116b {
            C0115a() {
            }

            @Override // J3.b.InterfaceC0116b
            public Class a() {
                return ByteBuffer.class;
            }

            @Override // J3.b.InterfaceC0116b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // J3.o
        public n c(r rVar) {
            return new b(new C0115a());
        }

        @Override // J3.o
        public void e() {
        }
    }

    private static class c implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final byte[] f7791q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final InterfaceC0116b f7792r;

        c(byte[] bArr, InterfaceC0116b interfaceC0116b) {
            this.f7791q = bArr;
            this.f7792r = interfaceC0116b;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f7792r.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public D3.a d() {
            return D3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            aVar.e(this.f7792r.b(this.f7791q));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    public static class d implements o {

        class a implements InterfaceC0116b {
            a() {
            }

            @Override // J3.b.InterfaceC0116b
            public Class a() {
                return InputStream.class;
            }

            @Override // J3.b.InterfaceC0116b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // J3.o
        public n c(r rVar) {
            return new b(new a());
        }

        @Override // J3.o
        public void e() {
        }
    }
}
