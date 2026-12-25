package H1;

import G1.H;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6536a;

    public static final class b extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f6538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f6539d;

        public b(int i10, long j10) {
            super(i10);
            this.f6537b = j10;
            this.f6538c = new ArrayList();
            this.f6539d = new ArrayList();
        }

        public void b(b bVar) {
            this.f6539d.add(bVar);
        }

        public void c(c cVar) {
            this.f6538c.add(cVar);
        }

        public b d(int i10) {
            int size = this.f6539d.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) this.f6539d.get(i11);
                if (bVar.f6536a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        public c e(int i10) {
            int size = this.f6538c.size();
            for (int i11 = 0; i11 < size; i11++) {
                c cVar = (c) this.f6538c.get(i11);
                if (cVar.f6536a == i10) {
                    return cVar;
                }
            }
            return null;
        }

        @Override // H1.e
        public String toString() {
            return e.a(this.f6536a) + " leaves: " + Arrays.toString(this.f6538c.toArray()) + " containers: " + Arrays.toString(this.f6539d.toArray());
        }
    }

    public static final class c extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final H f6540b;

        public c(int i10, H h10) {
            super(i10);
            this.f6540b = h10;
        }
    }

    public static String a(int i10) {
        return "" + ((char) ((i10 >> 24) & 255)) + ((char) ((i10 >> 16) & 255)) + ((char) ((i10 >> 8) & 255)) + ((char) (i10 & 255));
    }

    public String toString() {
        return a(this.f6536a);
    }

    private e(int i10) {
        this.f6536a = i10;
    }
}
