package androidx.lifecycle;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: renamed from: androidx.lifecycle.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1798f implements InterfaceC1807o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1797e f24236q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC1807o f24237r;

    /* JADX INFO: renamed from: androidx.lifecycle.f$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24238a;

        static {
            int[] iArr = new int[AbstractC1803k.a.values().length];
            try {
                iArr[AbstractC1803k.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC1803k.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC1803k.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC1803k.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC1803k.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC1803k.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC1803k.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f24238a = iArr;
        }
    }

    public C1798f(InterfaceC1797e interfaceC1797e, InterfaceC1807o interfaceC1807o) {
        p026bb.n.g(interfaceC1797e, "defaultLifecycleObserver");
        this.f24236q = interfaceC1797e;
        this.f24237r = interfaceC1807o;
    }

    @Override // androidx.lifecycle.InterfaceC1807o
    public void j(r rVar, AbstractC1803k.a aVar) {
        p026bb.n.g(rVar, "source");
        p026bb.n.g(aVar, "event");
        switch (a.f24238a[aVar.ordinal()]) {
            case 1:
                this.f24236q.e(rVar);
                break;
            case 2:
                this.f24236q.onStart(rVar);
                break;
            case 3:
                this.f24236q.B(rVar);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                this.f24236q.E(rVar);
                break;
            case 5:
                this.f24236q.onStop(rVar);
                break;
            case 6:
                this.f24236q.onDestroy(rVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new Ma.n();
        }
        InterfaceC1807o interfaceC1807o = this.f24237r;
        if (interfaceC1807o != null) {
            interfaceC1807o.j(rVar, aVar);
        }
    }
}
