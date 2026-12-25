package D5;

import android.util.SparseArray;
import com.facebook.react.animated.EventAnimationDriver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C2121q0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class t implements p218p6.i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f3559k = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactApplicationContext f3560a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3565f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3569j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f3561b = new SparseArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f3562c = new SparseArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseArray f3563d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f3564e = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f3566g = new LinkedList();

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public t(ReactApplicationContext reactApplicationContext) {
        this.f3560a = reactApplicationContext;
    }

    private final void A(AbstractC0745b abstractC0745b) {
        ReactApplicationContext reactApplicationContext;
        WritableArray writableArrayCreateArray = null;
        int i10 = 0;
        while (i10 < this.f3562c.size()) {
            e eVar = (e) this.f3562c.valueAt(i10);
            if (p026bb.n.c(abstractC0745b, eVar.f3493b)) {
                B b10 = eVar.f3493b;
                if (b10 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (eVar.f3494c != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    p026bb.n.f(writableMapCreateMap, "createMap(...)");
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put("finished", false);
                    readableMapBuilder.put("value", b10.f3482f);
                    readableMapBuilder.put("offset", b10.f3483g);
                    Callback callback = eVar.f3494c;
                    if (callback != null) {
                        callback.invoke(writableMapCreateMap);
                    }
                } else if (this.f3560a != null) {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    p026bb.n.f(writableMapCreateMap2, "createMap(...)");
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                    readableMapBuilder2.put("animationId", eVar.f3495d);
                    readableMapBuilder2.put("finished", false);
                    readableMapBuilder2.put("value", b10.f3482f);
                    readableMapBuilder2.put("offset", b10.f3483g);
                    if (writableArrayCreateArray == null) {
                        writableArrayCreateArray = Arguments.createArray();
                        p026bb.n.f(writableArrayCreateArray, "createArray(...)");
                    }
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                this.f3562c.removeAt(i10);
                i10--;
            }
            i10++;
        }
        if (writableArrayCreateArray == null || (reactApplicationContext = this.f3560a) == null) {
            return;
        }
        reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b1 A[Catch: JSApplicationCausedNativeException -> 0x00ab, TRY_LEAVE, TryCatch #0 {JSApplicationCausedNativeException -> 0x00ab, blocks: (B:39:0x00a7, B:42:0x00ad, B:44:0x00b1), top: B:82:0x00a7 }] */
    private final void D(List list) {
        List<AbstractC0745b> list2;
        List<AbstractC0745b> list3;
        int i10 = this.f3565f;
        int i11 = i10 + 1;
        this.f3565f = i11;
        if (i11 == 0) {
            this.f3565f = i10 + 2;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        Iterator it = list.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            AbstractC0745b abstractC0745b = (AbstractC0745b) it.next();
            int i13 = abstractC0745b.f3490c;
            int i14 = this.f3565f;
            if (i13 != i14) {
                abstractC0745b.f3490c = i14;
                i12++;
                arrayDeque.add(abstractC0745b);
            }
        }
        while (!arrayDeque.isEmpty()) {
            AbstractC0745b abstractC0745b2 = (AbstractC0745b) arrayDeque.poll();
            if (abstractC0745b2 != null && (list3 = abstractC0745b2.f3488a) != null) {
                for (AbstractC0745b abstractC0745b3 : list3) {
                    abstractC0745b3.f3489b++;
                    int i15 = abstractC0745b3.f3490c;
                    int i16 = this.f3565f;
                    if (i15 != i16) {
                        abstractC0745b3.f3490c = i16;
                        i12++;
                        arrayDeque.add(abstractC0745b3);
                    }
                }
            }
        }
        int i17 = this.f3565f;
        int i18 = i17 + 1;
        this.f3565f = i18;
        if (i18 == 0) {
            this.f3565f = i17 + 2;
        }
        Iterator it2 = list.iterator();
        int i19 = 0;
        while (it2.hasNext()) {
            AbstractC0745b abstractC0745b4 = (AbstractC0745b) it2.next();
            if (abstractC0745b4.f3489b == 0) {
                int i20 = abstractC0745b4.f3490c;
                int i21 = this.f3565f;
                if (i20 != i21) {
                    abstractC0745b4.f3490c = i21;
                    i19++;
                    arrayDeque.add(abstractC0745b4);
                }
            }
        }
        int i22 = 0;
        while (!arrayDeque.isEmpty()) {
            AbstractC0745b abstractC0745b5 = (AbstractC0745b) arrayDeque.poll();
            if (abstractC0745b5 != null) {
                try {
                    abstractC0745b5.h();
                    if (abstractC0745b5 instanceof v) {
                        ((v) abstractC0745b5).m();
                    }
                } catch (JSApplicationCausedNativeException e10) {
                    p146k4.a.n("NativeAnimatedNodesManager", "Native animation workaround, frame lost as result of race condition", e10);
                }
            } else if (abstractC0745b5 instanceof v) {
                ((v) abstractC0745b5).m();
            }
            if (abstractC0745b5 instanceof B) {
                ((B) abstractC0745b5).m();
            }
            if (abstractC0745b5 != null && (list2 = abstractC0745b5.f3488a) != null) {
                for (AbstractC0745b abstractC0745b6 : list2) {
                    int i23 = abstractC0745b6.f3489b - 1;
                    abstractC0745b6.f3489b = i23;
                    int i24 = abstractC0745b6.f3490c;
                    int i25 = this.f3565f;
                    if (i24 != i25 && i23 == 0) {
                        abstractC0745b6.f3490c = i25;
                        i19++;
                        arrayDeque.add(abstractC0745b6);
                    } else if (i24 == i25) {
                        i22++;
                    }
                }
            }
        }
        if (i12 == i19) {
            this.f3569j = false;
            return;
        }
        if (this.f3569j) {
            return;
        }
        this.f3569j = true;
        p146k4.a.m("NativeAnimatedNodesManager", "Detected animation cycle or disconnected graph. ");
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            p146k4.a.m("NativeAnimatedNodesManager", ((AbstractC0745b) it3.next()).f());
        }
        IllegalStateException illegalStateException = new IllegalStateException("Looks like animated nodes graph has " + (i22 > 0 ? "cycles (" + i22 + ")" : "disconnected regions") + ", there are " + i12 + " but toposort visited only " + i19);
        boolean z10 = this.f3567h;
        if (z10 && i22 == 0) {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(illegalStateException));
        } else {
            if (!z10) {
                throw illegalStateException;
            }
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(illegalStateException));
        }
    }

    private final void n(p218p6.d dVar) {
        if (this.f3564e.isEmpty()) {
            return;
        }
        p6.d.b bVarJ = dVar.j();
        boolean z10 = false;
        for (EventAnimationDriver eventAnimationDriver : this.f3564e) {
            if (bVarJ != null && bVarJ.a(eventAnimationDriver.viewTag, eventAnimationDriver.eventName)) {
                A(eventAnimationDriver.valueNode);
                dVar.f(eventAnimationDriver);
                this.f3566g.add(eventAnimationDriver.valueNode);
                z10 = true;
            }
        }
        if (z10) {
            D(this.f3566g);
            this.f3566g.clear();
        }
    }

    private final String q(String str) {
        if (!p308vc.q.N(str, "on", false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(2);
        p026bb.n.f(strSubstring, "substring(...)");
        return "top" + strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(t tVar, p218p6.d dVar) {
        tVar.n(dVar);
    }

    public final void B(int i10) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b != null && (abstractC0745b instanceof B)) {
            ((B) abstractC0745b).n(null);
            return;
        }
        throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C(int i10, ReadableMap readableMap) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b == 0) {
            throw new JSApplicationIllegalArgumentException("updateAnimatedNode: Animated node [" + i10 + "] does not exist");
        }
        if (abstractC0745b instanceof d) {
            A(abstractC0745b);
            ((d) abstractC0745b).a(readableMap);
            this.f3563d.put(i10, abstractC0745b);
        }
    }

    public final void b(int i10, String str, ReadableMap readableMap) {
        p026bb.n.g(str, "eventHandlerName");
        p026bb.n.g(readableMap, "eventMapping");
        int i11 = readableMap.getInt("animatedValueTag");
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i11);
        if (abstractC0745b == null) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node with tag [" + i11 + "] does not exist");
        }
        if (!(abstractC0745b instanceof B)) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node on view [" + i10 + "] connected to event handler (" + str + ") should be of type " + B.class.getName());
        }
        ReadableArray array = readableMap.getArray("nativeEventPath");
        if (array == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ArrayList arrayList = new ArrayList(array.size());
        int size = array.size();
        for (int i12 = 0; i12 < size; i12++) {
            String string = array.getString(i12);
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            arrayList.add(string);
        }
        String strQ = q(str);
        this.f3564e.add(new EventAnimationDriver(strQ, i10, arrayList, (B) abstractC0745b));
        if (p026bb.n.c(strQ, "topScroll")) {
            b(i10, "topScrollEnded", readableMap);
        }
    }

    public final void c(int i10, int i11) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node with tag [" + i10 + "] does not exist");
        }
        if (!(abstractC0745b instanceof v)) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node connected to view [" + i11 + "] should be of type " + v.class.getName());
        }
        ReactApplicationContext reactApplicationContext = this.f3560a;
        if (reactApplicationContext == null) {
            throw new IllegalStateException(("connectAnimatedNodeToView: Animated node could not be connected, no ReactApplicationContext: " + i11).toString());
        }
        UIManager uIManagerI = C2121q0.i(reactApplicationContext, i11);
        if (uIManagerI != null) {
            ((v) abstractC0745b).i(i11, uIManagerI);
            this.f3563d.put(i10, abstractC0745b);
        } else {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException("connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: " + i11));
        }
    }

    public final void d(int i10, int i11) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (parent) [" + i10 + "] does not exist");
        }
        AbstractC0745b abstractC0745b2 = (AbstractC0745b) this.f3561b.get(i11);
        if (abstractC0745b2 != null) {
            abstractC0745b.b(abstractC0745b2);
            this.f3563d.put(i11, abstractC0745b2);
        } else {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (child) [" + i11 + "] does not exist");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void e(int i10, ReadableMap readableMap) {
        AbstractC0745b yVar;
        p026bb.n.g(readableMap, "config");
        if (this.f3561b.get(i10) != null) {
            throw new JSApplicationIllegalArgumentException("createAnimatedNode: Animated node [" + i10 + "] already exists");
        }
        String string = readableMap.getString("type");
        if (string != null) {
            switch (string.hashCode()) {
                case -1774341004:
                    if (string.equals("subtraction")) {
                        yVar = new y(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case -1226589444:
                    if (string.equals("addition")) {
                        yVar = new C0744a(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case -1023368385:
                    if (string.equals("object")) {
                        yVar = new u(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 94842723:
                    if (string.equals("color")) {
                        ReactApplicationContext reactApplicationContext = this.f3560a;
                        if (reactApplicationContext == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        yVar = new f(readableMap, this, reactApplicationContext);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 106940784:
                    if (string.equals("props")) {
                        yVar = new v(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 109780401:
                    if (string.equals("style")) {
                        yVar = new x(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 111972721:
                    if (string.equals("value")) {
                        yVar = new B(readableMap);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 364720301:
                    if (string.equals("division")) {
                        yVar = new i(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 559331748:
                    if (string.equals("interpolation")) {
                        yVar = new k(readableMap);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 668845958:
                    if (string.equals("multiplication")) {
                        yVar = new m(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 1052666732:
                    if (string.equals("transform")) {
                        yVar = new A(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 1227434359:
                    if (string.equals("modulus")) {
                        yVar = new l(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 1270488759:
                    if (string.equals("tracking")) {
                        yVar = new z(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
                case 1300649942:
                    if (string.equals("diffclamp")) {
                        yVar = new h(readableMap, this);
                        yVar.f3491d = i10;
                        this.f3561b.put(i10, yVar);
                        this.f3563d.put(i10, yVar);
                        return;
                    }
                    break;
            }
        }
        throw new JSApplicationIllegalArgumentException("Unsupported node type: " + string);
    }

    public final void f(int i10, int i11) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node with tag [" + i10 + "] does not exist");
        }
        if (abstractC0745b instanceof v) {
            ((v) abstractC0745b).j(i11);
            return;
        }
        throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node connected to view [" + i11 + "] should be of type " + v.class.getName());
    }

    public final void g(int i10, int i11) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (parent) [" + i10 + "] does not exist");
        }
        AbstractC0745b abstractC0745b2 = (AbstractC0745b) this.f3561b.get(i11);
        if (abstractC0745b2 != null) {
            abstractC0745b.g(abstractC0745b2);
            this.f3563d.put(i11, abstractC0745b2);
        } else {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (child) [" + i11 + "] does not exist");
        }
    }

    public final void h(int i10) {
        this.f3561b.remove(i10);
        this.f3563d.remove(i10);
    }

    public final void i(int i10) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b != null && (abstractC0745b instanceof B)) {
            ((B) abstractC0745b).i();
            return;
        }
        throw new JSApplicationIllegalArgumentException("extractAnimatedNodeOffset: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    public final void j(int i10) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b != null && (abstractC0745b instanceof B)) {
            ((B) abstractC0745b).j();
            return;
        }
        throw new JSApplicationIllegalArgumentException("flattenAnimatedNodeOffset: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    public final AbstractC0745b k(int i10) {
        return (AbstractC0745b) this.f3561b.get(i10);
    }

    public final Set l(int i10, String str) {
        int i11;
        p026bb.n.g(str, "eventName");
        HashSet hashSet = new HashSet();
        for (EventAnimationDriver eventAnimationDriver : this.f3564e) {
            if (p026bb.n.c(str, eventAnimationDriver.eventName) && i10 == (i11 = eventAnimationDriver.viewTag)) {
                hashSet.add(Integer.valueOf(i11));
                List list = eventAnimationDriver.valueNode.f3488a;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        hashSet.add(Integer.valueOf(((AbstractC0745b) it.next()).f3491d));
                    }
                }
            }
        }
        return hashSet;
    }

    public final void m(int i10, Callback callback) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b == null || !(abstractC0745b instanceof B)) {
            throw new JSApplicationIllegalArgumentException("getValue: Animated node with tag [" + i10 + "] does not exist or is not a 'value' node");
        }
        double dL = ((B) abstractC0745b).l();
        if (callback != null) {
            callback.invoke(Double.valueOf(dL));
            return;
        }
        if (this.f3560a == null) {
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("tag", i10);
        readableMapBuilder.put("value", dL);
        this.f3560a.emitDeviceEvent("onNativeAnimatedModuleGetValue", writableMapCreateMap);
    }

    public final boolean o() {
        return this.f3562c.size() > 0 || this.f3563d.size() > 0;
    }

    @Override // p218p6.i
    public void onEventDispatch(final p218p6.d dVar) {
        p026bb.n.g(dVar, "event");
        if (UiThreadUtil.isOnUiThread()) {
            n(dVar);
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: D5.s
                @Override // java.lang.Runnable
                public final void run() {
                    t.r(this.f3557q, dVar);
                }
            });
        }
    }

    public final void p(int i10) {
        if (i10 == 2 ? this.f3567h : this.f3568i) {
            return;
        }
        ReactApplicationContext reactApplicationContext = this.f3560a;
        if (reactApplicationContext == null) {
            throw new IllegalStateException("Required value was null.");
        }
        UIManager uIManagerG = C2121q0.g(reactApplicationContext, i10);
        if (uIManagerG != null) {
            uIManagerG.getEventDispatcher().c(this);
            if (i10 == 2) {
                this.f3567h = true;
            } else {
                this.f3568i = true;
            }
        }
    }

    public final void s(int i10, String str, int i11) {
        Object next;
        p026bb.n.g(str, "eventHandlerName");
        String strQ = q(str);
        Iterator it = this.f3564e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) next;
            if (p026bb.n.c(strQ, eventAnimationDriver.eventName) && i10 == eventAnimationDriver.viewTag && i11 == eventAnimationDriver.valueNode.f3491d) {
                break;
            }
        }
        EventAnimationDriver eventAnimationDriver2 = (EventAnimationDriver) next;
        if (eventAnimationDriver2 != null) {
            this.f3564e.remove(eventAnimationDriver2);
        }
        if (p026bb.n.c(strQ, "topScroll")) {
            s(i10, "topScrollEnded", i11);
        }
    }

    public final void t(int i10) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b == null) {
            return;
        }
        if (abstractC0745b instanceof v) {
            ((v) abstractC0745b).l();
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node connected to view [?] should be of type " + v.class.getName());
    }

    public final void u(long j10) {
        ReactApplicationContext reactApplicationContext;
        UiThreadUtil.assertOnUiThread();
        int size = this.f3563d.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3563d.valueAt(i10);
            List list = this.f3566g;
            p026bb.n.d(abstractC0745b);
            list.add(abstractC0745b);
        }
        this.f3563d.clear();
        int size2 = this.f3562c.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < size2; i11++) {
            e eVar = (e) this.f3562c.valueAt(i11);
            eVar.b(j10);
            B b10 = eVar.f3493b;
            if (b10 != null) {
                this.f3566g.add(b10);
            }
            if (eVar.f3492a) {
                z10 = true;
            }
        }
        D(this.f3566g);
        this.f3566g.clear();
        if (z10) {
            WritableArray writableArrayCreateArray = null;
            for (int size3 = this.f3562c.size() - 1; -1 < size3; size3--) {
                e eVar2 = (e) this.f3562c.valueAt(size3);
                if (eVar2.f3492a) {
                    B b11 = eVar2.f3493b;
                    if (b11 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    if (eVar2.f3494c != null) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        p026bb.n.f(writableMapCreateMap, "createMap(...)");
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                        readableMapBuilder.put("finished", true);
                        readableMapBuilder.put("value", b11.f3482f);
                        readableMapBuilder.put("offset", b11.f3483g);
                        Callback callback = eVar2.f3494c;
                        if (callback != null) {
                            callback.invoke(writableMapCreateMap);
                        }
                    } else if (this.f3560a != null) {
                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                        p026bb.n.f(writableMapCreateMap2, "createMap(...)");
                        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                        readableMapBuilder2.put("animationId", eVar2.f3495d);
                        readableMapBuilder2.put("finished", true);
                        readableMapBuilder2.put("value", b11.f3482f);
                        readableMapBuilder2.put("offset", b11.f3483g);
                        if (writableArrayCreateArray == null) {
                            writableArrayCreateArray = Arguments.createArray();
                            p026bb.n.f(writableArrayCreateArray, "createArray(...)");
                        }
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    }
                    this.f3562c.removeAt(size3);
                }
            }
            if (writableArrayCreateArray == null || (reactApplicationContext = this.f3560a) == null) {
                return;
            }
            reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
        }
    }

    public final void v(int i10, double d10) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b != null && (abstractC0745b instanceof B)) {
            ((B) abstractC0745b).f3483g = d10;
            this.f3563d.put(i10, abstractC0745b);
        } else {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeOffset: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
        }
    }

    public final void w(int i10, double d10) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b != null && (abstractC0745b instanceof B)) {
            A(abstractC0745b);
            ((B) abstractC0745b).f3482f = d10;
            this.f3563d.put(i10, abstractC0745b);
        } else {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeValue: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
        }
    }

    public final void x(int i10, int i11, ReadableMap readableMap, Callback callback) {
        e jVar;
        p026bb.n.g(readableMap, "animationConfig");
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i11);
        if (abstractC0745b == null) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + i11 + "] does not exist");
        }
        if (!(abstractC0745b instanceof B)) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + i11 + "] should be of type " + B.class.getName());
        }
        e eVar = (e) this.f3562c.get(i10);
        if (eVar != null) {
            eVar.a(readableMap);
            return;
        }
        String string = readableMap.getString("type");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -1266514778) {
                if (iHashCode != -895679987) {
                    if (iHashCode == 95459258 && string.equals("decay")) {
                        jVar = new g(readableMap);
                        jVar.f3495d = i10;
                        jVar.f3494c = callback;
                        jVar.f3493b = (B) abstractC0745b;
                        this.f3562c.put(i10, jVar);
                        return;
                    }
                } else if (string.equals("spring")) {
                    jVar = new w(readableMap);
                    jVar.f3495d = i10;
                    jVar.f3494c = callback;
                    jVar.f3493b = (B) abstractC0745b;
                    this.f3562c.put(i10, jVar);
                    return;
                }
            } else if (string.equals("frames")) {
                jVar = new j(readableMap);
                jVar.f3495d = i10;
                jVar.f3494c = callback;
                jVar.f3493b = (B) abstractC0745b;
                this.f3562c.put(i10, jVar);
                return;
            }
        }
        throw new JSApplicationIllegalArgumentException("startAnimatingNode: Unsupported animation type [" + i11 + "]: " + string);
    }

    public final void y(int i10, c cVar) {
        AbstractC0745b abstractC0745b = (AbstractC0745b) this.f3561b.get(i10);
        if (abstractC0745b != null && (abstractC0745b instanceof B)) {
            ((B) abstractC0745b).n(cVar);
            return;
        }
        throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + i10 + "] does not exist, or is not a 'value' node");
    }

    public final void z(int i10) {
        WritableArray writableArrayCreateArray;
        ReactApplicationContext reactApplicationContext;
        int size = this.f3562c.size();
        int i11 = 0;
        while (true) {
            writableArrayCreateArray = null;
            if (i11 >= size) {
                break;
            }
            e eVar = (e) this.f3562c.valueAt(i11);
            if (eVar.f3495d == i10) {
                if (eVar.f3494c != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    p026bb.n.f(writableMapCreateMap, "createMap(...)");
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put("finished", false);
                    B b10 = eVar.f3493b;
                    if (b10 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder.put("value", b10.f3482f);
                    B b11 = eVar.f3493b;
                    if (b11 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder.put("offset", b11.f3483g);
                    Callback callback = eVar.f3494c;
                    if (callback == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    callback.invoke(writableMapCreateMap);
                } else if (this.f3560a != null) {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    p026bb.n.f(writableMapCreateMap2, "createMap(...)");
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                    readableMapBuilder2.put("animationId", eVar.f3495d);
                    readableMapBuilder2.put("finished", false);
                    B b12 = eVar.f3493b;
                    if (b12 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder2.put("value", b12.f3482f);
                    B b13 = eVar.f3493b;
                    if (b13 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder2.put("offset", b13.f3483g);
                    writableArrayCreateArray = Arguments.createArray();
                    p026bb.n.f(writableArrayCreateArray, "createArray(...)");
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                this.f3562c.removeAt(i11);
                break;
            }
            i11++;
        }
        if (writableArrayCreateArray == null || (reactApplicationContext = this.f3560a) == null) {
            return;
        }
        reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
    }
}
