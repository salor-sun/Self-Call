package Q1;

import M1.K1;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface A {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f13489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f13490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13491c;

        public a(byte[] bArr, String str, int i10) {
            this.f13489a = bArr;
            this.f13490b = str;
            this.f13491c = i10;
        }

        public byte[] a() {
            return this.f13489a;
        }

        public String b() {
            return this.f13490b;
        }
    }

    public interface b {
        void a(A a10, byte[] bArr, int i10, int i11, byte[] bArr2);
    }

    public interface c {
        A a(UUID uuid);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f13492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f13493b;

        public d(byte[] bArr, String str) {
            this.f13492a = bArr;
            this.f13493b = str;
        }

        public byte[] a() {
            return this.f13492a;
        }

        public String b() {
            return this.f13493b;
        }
    }

    void a();

    Map b(byte[] bArr);

    d c();

    byte[] d();

    void e(byte[] bArr, byte[] bArr2);

    void g(byte[] bArr);

    int h();

    void i(b bVar);

    K1.b j(byte[] bArr);

    boolean k(byte[] bArr, String str);

    void l(byte[] bArr);

    byte[] m(byte[] bArr, byte[] bArr2);

    a n(byte[] bArr, List list, int i10, HashMap map);

    default void f(byte[] bArr, K1 k10) {
    }
}
