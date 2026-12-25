package p253s;

/* JADX INFO: renamed from: s.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2975y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final InterfaceC2973w f42770a = new C2972v(0.4f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InterfaceC2973w f42771b = new C2972v(0.0f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final InterfaceC2973w f42772c = new C2972v(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final InterfaceC2973w f42773d = new InterfaceC2973w() { // from class: s.x
        @Override // p253s.InterfaceC2973w
        public final float a(float f10) {
            return AbstractC2975y.b(f10);
        }
    };

    public static final InterfaceC2973w c() {
        return f42770a;
    }

    public static final InterfaceC2973w d() {
        return f42773d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b(float f10) {
        return f10;
    }
}
