package p218p6;

import Ma.j;
import Ma.m;
import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C2115n0;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p073f1.f;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f41125o = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f41126p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final f f41127q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MotionEvent f41128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f41129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private short f41130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f41131l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f41132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Lazy f41133n;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final s a(String str, int i10, b bVar, MotionEvent motionEvent) {
            n.g(str, "eventName");
            n.g(bVar, "eventState");
            s sVar = (s) s.f41127q.b();
            if (sVar == null) {
                sVar = new s(null);
            }
            s sVar2 = sVar;
            Object objC = A5.a.c(motionEvent);
            n.f(objC, "assertNotNull(...)");
            sVar2.I(str, i10, bVar, (MotionEvent) objC, (short) 0);
            return sVar2;
        }

        public final s b(String str, int i10, b bVar, MotionEvent motionEvent, short s10) {
            n.g(str, "eventName");
            n.g(bVar, "eventState");
            s sVar = (s) s.f41127q.b();
            if (sVar == null) {
                sVar = new s(null);
            }
            s sVar2 = sVar;
            Object objC = A5.a.c(motionEvent);
            n.f(objC, "assertNotNull(...)");
            sVar2.I(str, i10, bVar, (MotionEvent) objC, s10);
            return sVar2;
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f41134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f41135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f41136c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f41137d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Map f41138e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map f41139f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Map f41140g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Map f41141h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Set f41142i;

        public b(int i10, int i11, int i12, int i13, Map map, Map map2, Map map3, Map map4, Set set) {
            n.g(map, "offsetByPointerId");
            n.g(map2, "hitPathByPointerId");
            n.g(map3, "eventCoordinatesByPointerId");
            n.g(map4, "screenCoordinatesByPointerId");
            n.g(set, "hoveringPointerIds");
            this.f41134a = i10;
            this.f41135b = i11;
            this.f41136c = i12;
            this.f41137d = i13;
            this.f41138e = map;
            this.f41139f = map2;
            this.f41140g = map3;
            this.f41141h = map4;
            this.f41142i = new HashSet(set);
        }

        public final int a() {
            return this.f41135b;
        }

        public final Map b() {
            return this.f41140g;
        }

        public final Map c() {
            return this.f41139f;
        }

        public final List d() {
            Object obj = this.f41139f.get(Integer.valueOf(this.f41135b));
            if (obj != null) {
                return (List) obj;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final Set e() {
            return this.f41142i;
        }

        public final int f() {
            return this.f41136c;
        }

        public final Map g() {
            return this.f41138e;
        }

        public final int h() {
            return this.f41134a;
        }

        public final Map i() {
            return this.f41141h;
        }

        public final int j() {
            return this.f41137d;
        }

        public final boolean k(int i10) {
            return this.f41142i.contains(Integer.valueOf(i10));
        }
    }

    static {
        String simpleName = s.class.getSimpleName();
        n.f(simpleName, "getSimpleName(...)");
        f41126p = simpleName;
        f41127q = new f(6);
    }

    public /* synthetic */ s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void C(WritableMap writableMap, int i10) {
        writableMap.putBoolean("ctrlKey", (i10 & 4096) != 0);
        writableMap.putBoolean("shiftKey", (i10 & 1) != 0);
        writableMap.putBoolean("altKey", (i10 & 2) != 0);
        writableMap.putBoolean("metaKey", (i10 & 65536) != 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        if (r1.equals("topPointerOut") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r1.equals("topPointerCancel") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r1.equals("topClick") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        if (r1.equals("topPointerUp") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r1.equals("topPointerOver") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        if (r1.equals("topPointerMove") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        return F();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        if (r1.equals("topPointerDown") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
    
        if (r1.equals("topPointerLeave") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006e, code lost:
    
        if (r1.equals("topPointerEnter") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0079, code lost:
    
        return Na.AbstractC1199u.e(E(r0));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List D() {
        /*
            r4 = this;
            android.view.MotionEvent r0 = r4.f41128i
            if (r0 == 0) goto L7a
            int r0 = r0.getActionIndex()
            java.lang.String r1 = r4.f41129j
            r2 = 0
            if (r1 != 0) goto L13
            java.lang.String r1 = "_eventName"
            p026bb.n.t(r1)
            r1 = r2
        L13:
            int r3 = r1.hashCode()
            switch(r3) {
                case -1786514288: goto L68;
                case -1780335505: goto L5f;
                case -1304584214: goto L56;
                case -1304316135: goto L48;
                case -1304250340: goto L3f;
                case -1065042973: goto L36;
                case -992108237: goto L2d;
                case 383186882: goto L24;
                case 1343400710: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L70
        L1b:
            java.lang.String r3 = "topPointerOut"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L71
            goto L70
        L24:
            java.lang.String r0 = "topPointerCancel"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L51
            goto L70
        L2d:
            java.lang.String r3 = "topClick"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L71
            goto L70
        L36:
            java.lang.String r3 = "topPointerUp"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L71
            goto L70
        L3f:
            java.lang.String r3 = "topPointerOver"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L71
            goto L70
        L48:
            java.lang.String r0 = "topPointerMove"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L51
            goto L70
        L51:
            java.util.List r0 = r4.F()
            return r0
        L56:
            java.lang.String r3 = "topPointerDown"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L71
            goto L70
        L5f:
            java.lang.String r3 = "topPointerLeave"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L71
            goto L70
        L68:
            java.lang.String r3 = "topPointerEnter"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L71
        L70:
            return r2
        L71:
            com.facebook.react.bridge.WritableMap r0 = r4.E(r0)
            java.util.List r0 = Na.AbstractC1199u.e(r0)
            return r0
        L7a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Required value was null."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p218p6.s.D():java.util.List");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    private final WritableMap E(int i10) {
        boolean z10;
        String str;
        double d10;
        WritableMap writableMapCreateMap = Arguments.createMap();
        n.f(writableMapCreateMap, "createMap(...)");
        MotionEvent motionEvent = this.f41128i;
        if (motionEvent == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int pointerId = motionEvent.getPointerId(i10);
        writableMapCreateMap.putDouble("pointerId", pointerId);
        String strE = t.e(motionEvent.getToolType(i10));
        writableMapCreateMap.putString("pointerType", strE);
        if (J()) {
            z10 = false;
        } else {
            b bVar = this.f41132m;
            if (bVar == null) {
                n.t("eventState");
                bVar = null;
            }
            if (!bVar.k(pointerId)) {
                b bVar2 = this.f41132m;
                if (bVar2 == null) {
                    n.t("eventState");
                    bVar2 = null;
                }
                if (pointerId != bVar2.h()) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        writableMapCreateMap.putBoolean("isPrimary", z10);
        b bVar3 = this.f41132m;
        if (bVar3 == null) {
            n.t("eventState");
            bVar3 = null;
        }
        Object obj = bVar3.b().get(Integer.valueOf(pointerId));
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        float[] fArr = (float[]) obj;
        double dG = J.g(fArr[0]);
        double dG2 = J.g(fArr[1]);
        writableMapCreateMap.putDouble("clientX", dG);
        writableMapCreateMap.putDouble("clientY", dG2);
        b bVar4 = this.f41132m;
        if (bVar4 == null) {
            n.t("eventState");
            bVar4 = null;
        }
        Object obj2 = bVar4.i().get(Integer.valueOf(pointerId));
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        float[] fArr2 = (float[]) obj2;
        double dG3 = J.g(fArr2[0]);
        double dG4 = J.g(fArr2[1]);
        writableMapCreateMap.putDouble("screenX", dG3);
        writableMapCreateMap.putDouble("screenY", dG4);
        writableMapCreateMap.putDouble("x", dG);
        writableMapCreateMap.putDouble("y", dG2);
        writableMapCreateMap.putDouble("pageX", dG);
        writableMapCreateMap.putDouble("pageY", dG2);
        b bVar5 = this.f41132m;
        if (bVar5 == null) {
            n.t("eventState");
            bVar5 = null;
        }
        Object obj3 = bVar5.g().get(Integer.valueOf(pointerId));
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        float[] fArr3 = (float[]) obj3;
        writableMapCreateMap.putDouble("offsetX", J.g(fArr3[0]));
        writableMapCreateMap.putDouble("offsetY", J.g(fArr3[1]));
        writableMapCreateMap.putInt("target", p());
        writableMapCreateMap.putDouble("timestamp", n());
        writableMapCreateMap.putInt("detail", 0);
        writableMapCreateMap.putDouble("tiltX", 0.0d);
        writableMapCreateMap.putDouble("tiltY", 0.0d);
        writableMapCreateMap.putInt("twist", 0);
        if (n.c(strE, "mouse") || J()) {
            writableMapCreateMap.putDouble(Snapshot.WIDTH, 1.0d);
            writableMapCreateMap.putDouble(Snapshot.HEIGHT, 1.0d);
        } else {
            double dG5 = J.g(motionEvent.getTouchMajor(i10));
            writableMapCreateMap.putDouble(Snapshot.WIDTH, dG5);
            writableMapCreateMap.putDouble(Snapshot.HEIGHT, dG5);
        }
        int buttonState = motionEvent.getButtonState();
        b bVar6 = this.f41132m;
        if (bVar6 == null) {
            n.t("eventState");
            bVar6 = null;
        }
        writableMapCreateMap.putInt("button", t.a(strE, bVar6.f(), buttonState));
        String str2 = this.f41129j;
        if (str2 == null) {
            n.t("_eventName");
            str2 = null;
        }
        writableMapCreateMap.putInt("buttons", t.b(str2, strE, buttonState));
        if (J()) {
            d10 = 0.0d;
        } else {
            int i11 = writableMapCreateMap.getInt("buttons");
            String str3 = this.f41129j;
            if (str3 == null) {
                n.t("_eventName");
                str = null;
            } else {
                str = str3;
            }
            d10 = t.d(i11, str);
        }
        writableMapCreateMap.putDouble("pressure", d10);
        writableMapCreateMap.putDouble("tangentialPressure", 0.0d);
        C(writableMapCreateMap, motionEvent.getMetaState());
        return writableMapCreateMap;
    }

    private final List F() {
        ArrayList arrayList = new ArrayList();
        MotionEvent motionEvent = this.f41128i;
        if (motionEvent == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            arrayList.add(E(i10));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d.b G(final s sVar) {
        return new d.b() { // from class: p6.r
            @Override // p6.d.b
            public final boolean a(int i10, String str) {
                return s.H(this.f41124a, i10, str);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(s sVar, int i10, String str) {
        n.g(str, "eventName");
        String str2 = sVar.f41129j;
        b bVar = null;
        if (str2 == null) {
            n.t("_eventName");
            str2 = null;
        }
        if (!n.c(str, str2)) {
            return false;
        }
        if (!t.f(str)) {
            return sVar.p() == i10;
        }
        b bVar2 = sVar.f41132m;
        if (bVar2 == null) {
            n.t("eventState");
        } else {
            bVar = bVar2;
        }
        Iterator it = bVar.d().iterator();
        while (it.hasNext()) {
            if (((C2115n0.b) it.next()).b() == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(String str, int i10, b bVar, MotionEvent motionEvent, short s10) {
        super.r(bVar.j(), i10, motionEvent.getEventTime());
        this.f41129j = str;
        this.f41128i = MotionEvent.obtain(motionEvent);
        this.f41130k = s10;
        this.f41132m = bVar;
    }

    private final boolean J() {
        String str = this.f41129j;
        if (str == null) {
            n.t("_eventName");
            str = null;
        }
        return n.c(str, "topClick");
    }

    public static final s K(String str, int i10, b bVar, MotionEvent motionEvent) {
        return f41125o.a(str, i10, bVar, motionEvent);
    }

    public static final s L(String str, int i10, b bVar, MotionEvent motionEvent, short s10) {
        return f41125o.b(str, i10, bVar, motionEvent, s10);
    }

    @Override // p218p6.d
    public String b() {
        String str = this.f41129j;
        if (str != null) {
            return str;
        }
        n.t("_eventName");
        return null;
    }

    @Override // p218p6.d
    public void e(RCTEventEmitter rCTEventEmitter) {
        n.g(rCTEventEmitter, "rctEventEmitter");
        if (this.f41128i == null) {
            ReactSoftExceptionLogger.logSoftException(f41126p, new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"));
            return;
        }
        if (this.f41131l == null) {
            this.f41131l = D();
        }
        List<WritableMap> list = this.f41131l;
        if (list == null) {
            return;
        }
        boolean z10 = list.size() > 1;
        for (WritableMap writableMapCopy : list) {
            if (z10) {
                writableMapCopy = writableMapCopy.copy();
            }
            int iP = p();
            String str = this.f41129j;
            if (str == null) {
                n.t("_eventName");
                str = null;
            }
            rCTEventEmitter.receiveEvent(iP, str, writableMapCopy);
        }
    }

    @Override // p218p6.d
    public void f(RCTModernEventEmitter rCTModernEventEmitter) {
        n.g(rCTModernEventEmitter, "rctEventEmitter");
        if (this.f41128i == null) {
            ReactSoftExceptionLogger.logSoftException(f41126p, new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"));
            return;
        }
        if (this.f41131l == null) {
            this.f41131l = D();
        }
        List<WritableMap> list = this.f41131l;
        if (list == null) {
            return;
        }
        if (list == null) {
            throw new IllegalStateException("Required value was null.");
        }
        boolean z10 = list.size() > 1;
        for (WritableMap writableMapCopy : list) {
            if (z10) {
                writableMapCopy = writableMapCopy.copy();
            }
            WritableMap writableMap = writableMapCopy;
            int iM = m();
            int iP = p();
            String str = this.f41129j;
            String str2 = null;
            if (str == null) {
                n.t("_eventName");
                str = null;
            }
            short s10 = this.f41130k;
            boolean z11 = s10 != -1;
            String str3 = this.f41129j;
            if (str3 == null) {
                n.t("_eventName");
            } else {
                str2 = str3;
            }
            rCTModernEventEmitter.receiveEvent(iM, iP, str, z11, s10, writableMap, t.c(str2));
        }
    }

    @Override // p218p6.d
    public short i() {
        return this.f41130k;
    }

    @Override // p218p6.d
    public d.b j() {
        return (d.b) this.f41133n.getValue();
    }

    @Override // p218p6.d
    public void x() {
        this.f41131l = null;
        MotionEvent motionEvent = this.f41128i;
        this.f41128i = null;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        try {
            f41127q.a(this);
        } catch (IllegalStateException e10) {
            ReactSoftExceptionLogger.logSoftException(f41126p, e10);
        }
    }

    private s() {
        this.f41130k = (short) -1;
        this.f41133n = j.a(m.NONE, new p012ab.a() { // from class: p6.q
            @Override // p012ab.a
            public final Object invoke() {
                return s.G(this.f41123q);
            }
        });
    }
}
