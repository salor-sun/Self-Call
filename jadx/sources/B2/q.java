package B2;

import D1.J;
import G1.H;
import java.util.ArrayList;
import java.util.List;
import p102h2.I;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p009a8.o f1190d = p009a8.o.d(':');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p009a8.o f1191e = p009a8.o.d('*');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f1192a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1193b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1194c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f1196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1197c;

        public a(int i10, long j10, int i11) {
            this.f1195a = i10;
            this.f1196b = j10;
            this.f1197c = i11;
        }
    }

    private void a(InterfaceC2473q interfaceC2473q, I i10) {
        H h10 = new H(8);
        interfaceC2473q.readFully(h10.f(), 0, 8);
        this.f1194c = h10.z() + 8;
        if (h10.v() != 1397048916) {
            i10.f36864a = 0L;
        } else {
            i10.f36864a = interfaceC2473q.getPosition() - ((long) (this.f1194c - 12));
            this.f1193b = 2;
        }
    }

    private static int b(String str) throws J {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw J.a("Invalid SEF name", null);
        }
    }

    private void d(InterfaceC2473q interfaceC2473q, I i10) {
        long length = interfaceC2473q.getLength();
        int i11 = this.f1194c - 20;
        H h10 = new H(i11);
        interfaceC2473q.readFully(h10.f(), 0, i11);
        for (int i12 = 0; i12 < i11 / 12; i12++) {
            h10.c0(2);
            short sB = h10.B();
            if (sB == 2192 || sB == 2816 || sB == 2817 || sB == 2819 || sB == 2820) {
                this.f1192a.add(new a(sB, (length - ((long) this.f1194c)) - ((long) h10.z()), h10.z()));
            } else {
                h10.c0(8);
            }
        }
        if (this.f1192a.isEmpty()) {
            i10.f36864a = 0L;
        } else {
            this.f1193b = 3;
            i10.f36864a = ((a) this.f1192a.get(0)).f1196b;
        }
    }

    private void e(InterfaceC2473q interfaceC2473q, List list) throws J {
        long position = interfaceC2473q.getPosition();
        int length = (int) ((interfaceC2473q.getLength() - interfaceC2473q.getPosition()) - ((long) this.f1194c));
        H h10 = new H(length);
        interfaceC2473q.readFully(h10.f(), 0, length);
        for (int i10 = 0; i10 < this.f1192a.size(); i10++) {
            a aVar = (a) this.f1192a.get(i10);
            h10.b0((int) (aVar.f1196b - position));
            h10.c0(4);
            int iZ = h10.z();
            int iB = b(h10.J(iZ));
            int i11 = aVar.f1197c - (iZ + 8);
            if (iB == 2192) {
                list.add(f(h10, i11));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static p312w2.c f(H h10, int i10) throws J {
        ArrayList arrayList = new ArrayList();
        List listF = f1191e.f(h10.J(i10));
        for (int i11 = 0; i11 < listF.size(); i11++) {
            List listF2 = f1190d.f((CharSequence) listF.get(i11));
            if (listF2.size() != 3) {
                throw J.a(null, null);
            }
            try {
                arrayList.add(new w2.c.a(Long.parseLong((String) listF2.get(0)), Long.parseLong((String) listF2.get(1)), 1 << (Integer.parseInt((String) listF2.get(2)) - 1)));
            } catch (NumberFormatException e10) {
                throw J.a(null, e10);
            }
        }
        return new p312w2.c(arrayList);
    }

    public int c(InterfaceC2473q interfaceC2473q, I i10, List list) throws J {
        int i11 = this.f1193b;
        long j10 = 0;
        if (i11 == 0) {
            long length = interfaceC2473q.getLength();
            if (length != -1 && length >= 8) {
                j10 = length - 8;
            }
            i10.f36864a = j10;
            this.f1193b = 1;
        } else if (i11 == 1) {
            a(interfaceC2473q, i10);
        } else if (i11 == 2) {
            d(interfaceC2473q, i10);
        } else {
            if (i11 != 3) {
                throw new IllegalStateException();
            }
            e(interfaceC2473q, list);
            i10.f36864a = 0L;
        }
        return 1;
    }

    public void g() {
        this.f1192a.clear();
        this.f1193b = 0;
    }
}
