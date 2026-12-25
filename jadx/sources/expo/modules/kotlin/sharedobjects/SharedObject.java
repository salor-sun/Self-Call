package expo.modules.kotlin.sharedobjects;

import L9.e;
import L9.x;
import L9.z;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p011aa.c;
import p026bb.n;
import p039ca.M;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0016\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0011\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u000bR\"\u0010#\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\"R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lexpo/modules/kotlin/sharedobjects/SharedObject;", "", "LL9/x;", "runtimeContext", "<init>", "(LL9/x;)V", "LL9/c;", "appContext", "(LL9/c;)V", "", "getSharedObjectId", "()I", "Lexpo/modules/kotlin/jni/JavaScriptWeakObject;", "s", "()Lexpo/modules/kotlin/jni/JavaScriptWeakObject;", "", "eventName", "", "args", "LMa/D;", "b", "(Ljava/lang/String;[Ljava/lang/Object;)V", "E", "(Ljava/lang/String;)V", "J", "S", "()V", "a", "j", "Laa/c;", "q", "I", "B", "P", "(I)V", "sharedObjectId", "Ljava/lang/ref/WeakReference;", "r", "Ljava/lang/ref/WeakReference;", "z", "()Ljava/lang/ref/WeakReference;", "M", "(Ljava/lang/ref/WeakReference;)V", "runtimeContextHolder", "u", "()LL9/x;", "o", "()LL9/c;", "expo-modules-core_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public class SharedObject {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int sharedObjectId;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private WeakReference runtimeContextHolder;

    /* JADX WARN: Multi-variable type inference failed */
    public SharedObject() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final int getSharedObjectId() {
        return this.sharedObjectId;
    }

    private final JavaScriptWeakObject s() {
        int iB = c.b(this.sharedObjectId);
        x xVarU = u();
        if (xVarU == null) {
            return null;
        }
        return c.i(iB, xVarU);
    }

    private final x u() {
        return (x) this.runtimeContextHolder.get();
    }

    public final int B() {
        return this.sharedObjectId;
    }

    public void E(String eventName) {
        n.g(eventName, "eventName");
    }

    public void J(String eventName) {
        n.g(eventName, "eventName");
    }

    public final void M(WeakReference weakReference) {
        n.g(weakReference, "<set-?>");
        this.runtimeContextHolder = weakReference;
    }

    public final void P(int i10) {
        this.sharedObjectId = i10;
    }

    public void S() {
        a();
    }

    public void a() {
    }

    public final void b(String eventName, Object... args) {
        x xVarU;
        JSIContext jSIContextF;
        n.g(eventName, "eventName");
        n.g(args, "args");
        JavaScriptWeakObject javaScriptWeakObjectS = s();
        if (javaScriptWeakObjectS == null || (xVarU = u()) == null || (jSIContextF = xVarU.f()) == null) {
            return;
        }
        try {
            JNIUtils.Companion aVar = JNIUtils.INSTANCE;
            ArrayList arrayList = new ArrayList(args.length);
            for (Object obj : args) {
                arrayList.add(M.b(M.f27847a, obj, null, false, 6, null));
            }
            aVar.b(javaScriptWeakObjectS, jSIContextF, eventName, arrayList.toArray(new Object[0]));
        } catch (Throwable th) {
            e.a().a("Unable to send event '" + eventName + "' by shared object of type " + getClass().getSimpleName(), th);
        }
    }

    public int j() {
        return 0;
    }

    public final L9.c o() {
        x xVarU = u();
        if (xVarU != null) {
            return xVarU.b();
        }
        return null;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final WeakReference getRuntimeContextHolder() {
        return this.runtimeContextHolder;
    }

    public SharedObject(x xVar) {
        this.sharedObjectId = c.b(0);
        this.runtimeContextHolder = z.a(xVar);
    }

    public /* synthetic */ SharedObject(x xVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : xVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedObject(L9.c cVar) {
        this(cVar.r());
        n.g(cVar, "appContext");
    }
}
