package O2;

import android.util.SparseArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface L {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f11909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f11911c;

        public a(String str, int i10, byte[] bArr) {
            this.f11909a = str;
            this.f11910b = i10;
            this.f11911c = bArr;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f11913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f11915d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f11916e;

        public b(int i10, String str, int i11, List list, byte[] bArr) {
            this.f11912a = i10;
            this.f11913b = str;
            this.f11914c = i11;
            this.f11915d = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.f11916e = bArr;
        }

        public int a() {
            int i10 = this.f11914c;
            if (i10 == 2) {
                return 2048;
            }
            if (i10 != 3) {
                return 0;
            }
            return IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
        }
    }

    public interface c {
        SparseArray a();

        L b(int i10, b bVar);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f11919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f11920d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f11921e;

        public d(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        private void d() {
            if (this.f11920d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i10 = this.f11920d;
            this.f11920d = i10 == Integer.MIN_VALUE ? this.f11918b : i10 + this.f11919c;
            this.f11921e = this.f11917a + this.f11920d;
        }

        public String b() {
            d();
            return this.f11921e;
        }

        public int c() {
            d();
            return this.f11920d;
        }

        public d(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + "/";
            } else {
                str = "";
            }
            this.f11917a = str;
            this.f11918b = i11;
            this.f11919c = i12;
            this.f11920d = Integer.MIN_VALUE;
            this.f11921e = "";
        }
    }

    void a(G1.M m10, p102h2.r rVar, d dVar);

    void b(G1.H h10, int i10);

    void c();
}
