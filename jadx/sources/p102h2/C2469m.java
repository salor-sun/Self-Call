package p102h2;

import A2.f;
import B2.h;
import B2.n;
import D1.AbstractC0735q;
import E2.g;
import E2.r;
import G1.M;
import O2.C;
import O2.C1206b;
import O2.C1209e;
import O2.C1212h;
import O2.C1214j;
import O2.K;
import android.net.Uri;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p023b8.AbstractC1937u;
import p116i2.b;
import p172m2.d;
import p186n2.c;
import p354z2.e;

/* JADX INFO: renamed from: h2.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2469m implements u {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f37000s = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final a f37001t = new a(new a.InterfaceC0482a() { // from class: h2.k
        @Override // p102h2.C2469m.a.InterfaceC0482a
        public final Constructor a() {
            return C2469m.l();
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final a f37002u = new a(new a.InterfaceC0482a() { // from class: h2.l
        @Override // p102h2.C2469m.a.InterfaceC0482a
        public final Constructor a() {
            return C2469m.m();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f37003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f37005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f37006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f37007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f37008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f37009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f37010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f37011j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f37013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AbstractC1937u f37014m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f37018q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f37019r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f37012k = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f37015n = 112800;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private r.a f37017p = new g();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f37016o = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h2.m$a */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0482a f37020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f37021b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Constructor f37022c;

        /* JADX INFO: renamed from: h2.m$a$a, reason: collision with other inner class name */
        public interface InterfaceC0482a {
            Constructor a();
        }

        public a(InterfaceC0482a interfaceC0482a) {
            this.f37020a = interfaceC0482a;
        }

        private Constructor b() {
            synchronized (this.f37021b) {
                if (this.f37021b.get()) {
                    return this.f37022c;
                }
                try {
                    return this.f37020a.a();
                } catch (ClassNotFoundException unused) {
                    this.f37021b.set(true);
                    return this.f37022c;
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating extension", e10);
                }
            }
        }

        public InterfaceC2472p a(Object... objArr) {
            Constructor constructorB = b();
            if (constructorB == null) {
                return null;
            }
            try {
                return (InterfaceC2472p) constructorB.newInstance(objArr);
            } catch (Exception e10) {
                throw new IllegalStateException("Unexpected error creating extractor", e10);
            }
        }
    }

    private void i(int i10, List list) {
        switch (i10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                list.add(new C1206b());
                break;
            case 1:
                list.add(new C1209e());
                break;
            case 2:
                list.add(new C1212h((this.f37004c ? 2 : 0) | ((this.f37005d | (this.f37003b ? 1 : 0)) == true ? 1 : 0)));
                break;
            case 3:
                list.add(new b((this.f37004c ? 2 : 0) | this.f37006e | (this.f37003b ? 1 : 0)));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                InterfaceC2472p interfaceC2472pA = f37001t.a(Integer.valueOf(this.f37007f));
                if (interfaceC2472pA == null) {
                    list.add(new d(this.f37007f));
                } else {
                    list.add(interfaceC2472pA);
                }
                break;
            case 5:
                list.add(new c());
                break;
            case 6:
                list.add(new e(this.f37017p, (this.f37016o ? 0 : 2) | this.f37008g));
                break;
            case 7:
                list.add(new f((this.f37004c ? 2 : 0) | this.f37011j | (this.f37003b ? 1 : 0)));
                break;
            case 8:
                list.add(new h(this.f37017p, this.f37010i | h.j(this.f37018q) | (this.f37016o ? 0 : 32)));
                list.add(new n(this.f37017p, (this.f37016o ? 0 : 16) | this.f37009h | n.t(this.f37018q)));
                break;
            case 9:
                list.add(new C2.d());
                break;
            case 10:
                list.add(new C());
                break;
            case 11:
                if (this.f37014m == null) {
                    this.f37014m = AbstractC1937u.F();
                }
                list.add(new K(this.f37012k, !this.f37016o ? 1 : 0, this.f37017p, new M(0L), new C1214j(this.f37013l, this.f37014m), this.f37015n));
                break;
            case 12:
                list.add(new P2.b());
                break;
            case 14:
                list.add(new p214p2.a(this.f37019r));
                break;
            case 15:
                InterfaceC2472p interfaceC2472pA2 = f37002u.a(new Object[0]);
                if (interfaceC2472pA2 != null) {
                    list.add(interfaceC2472pA2);
                }
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                list.add(new p130j2.b(!this.f37016o ? 1 : 0, this.f37017p));
                break;
            case 17:
                list.add(new D2.a());
                break;
            case 18:
                list.add(new Q2.a());
                break;
            case 19:
                list.add(new p158l2.a());
                break;
            case 20:
                int i11 = this.f37009h;
                if ((i11 & 2) == 0 && (i11 & 4) == 0) {
                    list.add(new p200o2.a());
                    break;
                }
                break;
            case 21:
                list.add(new p144k2.a());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor l() {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC2472p.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor m() {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC2472p.class).getConstructor(null);
    }

    @Override // p102h2.u
    public synchronized InterfaceC2472p[] d(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            int[] iArr = f37000s;
            arrayList = new ArrayList(iArr.length);
            int iB = AbstractC0735q.b(map);
            if (iB != -1) {
                i(iB, arrayList);
            }
            int iC = AbstractC0735q.c(uri);
            if (iC != -1 && iC != iB) {
                i(iC, arrayList);
            }
            for (int i10 : iArr) {
                if (i10 != iB && i10 != iC) {
                    i(i10, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (InterfaceC2472p[]) arrayList.toArray(new InterfaceC2472p[0]);
    }

    @Override // p102h2.u
    public synchronized InterfaceC2472p[] f() {
        return d(Uri.EMPTY, new HashMap());
    }

    @Override // p102h2.u
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public synchronized C2469m c(int i10) {
        this.f37018q = i10;
        return this;
    }

    @Override // p102h2.u
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public synchronized C2469m b(boolean z10) {
        this.f37016o = z10;
        return this;
    }

    public synchronized C2469m n(int i10) {
        this.f37019r = i10;
        return this;
    }

    @Override // p102h2.u
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public synchronized C2469m a(r.a aVar) {
        this.f37017p = aVar;
        return this;
    }
}
