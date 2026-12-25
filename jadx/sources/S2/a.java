package S2;

import G1.AbstractC0879a;
import android.media.AudioAttributes;
import android.os.Build;
import android.util.SparseIntArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SparseIntArray f15879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f15880c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0221a f15881a;

    /* JADX INFO: renamed from: S2.a$a, reason: collision with other inner class name */
    private interface InterfaceC0221a {

        /* JADX INFO: renamed from: S2.a$a$a, reason: collision with other inner class name */
        public interface InterfaceC0222a {
            InterfaceC0221a build();

            InterfaceC0222a d(int i10);

            InterfaceC0222a e(int i10);

            InterfaceC0222a f(int i10);
        }

        int b();

        int c();

        int d();

        int e();
    }

    private static class b implements InterfaceC0221a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AudioAttributes f15882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15883b;

        /* JADX INFO: renamed from: S2.a$b$a, reason: collision with other inner class name */
        static class C0223a implements InterfaceC0221a.InterfaceC0222a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final AudioAttributes.Builder f15884a = new AudioAttributes.Builder();

            C0223a() {
            }

            @Override // S2.a.InterfaceC0221a.InterfaceC0222a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0223a f(int i10) {
                this.f15884a.setContentType(i10);
                return this;
            }

            @Override // S2.a.InterfaceC0221a.InterfaceC0222a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0223a d(int i10) {
                this.f15884a.setFlags(i10);
                return this;
            }

            @Override // S2.a.InterfaceC0221a.InterfaceC0222a
            public InterfaceC0221a build() {
                return new b(this.f15884a.build());
            }

            @Override // S2.a.InterfaceC0221a.InterfaceC0222a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C0223a e(int i10) {
                if (i10 == 16) {
                    i10 = 12;
                }
                this.f15884a.setUsage(i10);
                return this;
            }
        }

        b(AudioAttributes audioAttributes) {
            this(audioAttributes, -1);
        }

        @Override // S2.a.InterfaceC0221a
        public int b() {
            return ((AudioAttributes) AbstractC0879a.e(this.f15882a)).getFlags();
        }

        @Override // S2.a.InterfaceC0221a
        public int c() {
            return ((AudioAttributes) AbstractC0879a.e(this.f15882a)).getContentType();
        }

        @Override // S2.a.InterfaceC0221a
        public int d() {
            return ((AudioAttributes) AbstractC0879a.e(this.f15882a)).getUsage();
        }

        @Override // S2.a.InterfaceC0221a
        public int e() {
            int i10 = this.f15883b;
            return i10 != -1 ? i10 : a.e(b(), d());
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return Objects.equals(this.f15882a, ((b) obj).f15882a);
            }
            return false;
        }

        public int hashCode() {
            return ((AudioAttributes) AbstractC0879a.e(this.f15882a)).hashCode();
        }

        public String toString() {
            return "AudioAttributesCompat: audioattributes=" + this.f15882a;
        }

        b(AudioAttributes audioAttributes, int i10) {
            this.f15882a = audioAttributes;
            this.f15883b = i10;
        }
    }

    private static class c extends b {

        /* JADX INFO: renamed from: S2.a$c$a, reason: collision with other inner class name */
        static class C0224a extends b.C0223a {
            C0224a() {
            }

            @Override // S2.a.b.C0223a, S2.a.InterfaceC0221a.InterfaceC0222a
            public InterfaceC0221a build() {
                return new c(this.f15884a.build());
            }

            @Override // S2.a.b.C0223a, S2.a.InterfaceC0221a.InterfaceC0222a
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public C0224a e(int i10) {
                this.f15884a.setUsage(i10);
                return this;
            }
        }

        c(AudioAttributes audioAttributes) {
            super(audioAttributes, -1);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InterfaceC0221a.InterfaceC0222a f15885a;

        public d() {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f15885a = new c.C0224a();
            } else {
                this.f15885a = new b.C0223a();
            }
        }

        public a a() {
            return new a(this.f15885a.build());
        }

        public d b(int i10) {
            this.f15885a.f(i10);
            return this;
        }

        public d c(int i10) {
            this.f15885a.d(i10);
            return this;
        }

        public d d(int i10) {
            this.f15885a.e(i10);
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f15879b = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        f15880c = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    a(InterfaceC0221a interfaceC0221a) {
        this.f15881a = interfaceC0221a;
    }

    static int e(int i10, int i11) {
        if ((i10 & 1) == 1) {
            return 7;
        }
        if ((i10 & 4) == 4) {
            return 6;
        }
        switch (i11) {
            case 2:
                return 0;
            case 3:
                return 8;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 12:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    public static a f(Object obj) {
        return Build.VERSION.SDK_INT >= 26 ? new a(new c((AudioAttributes) obj)) : new a(new b((AudioAttributes) obj));
    }

    public int a() {
        return this.f15881a.c();
    }

    public int b() {
        return this.f15881a.b();
    }

    public int c() {
        return this.f15881a.e();
    }

    public int d() {
        return this.f15881a.d();
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f15881a.equals(((a) obj).f15881a);
        }
        return false;
    }

    public int hashCode() {
        return this.f15881a.hashCode();
    }

    public String toString() {
        return this.f15881a.toString();
    }
}
