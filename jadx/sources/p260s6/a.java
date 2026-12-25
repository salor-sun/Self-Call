package p260s6;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Shader;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0570a f42852b = new C0570a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f42853a;

    /* JADX INFO: renamed from: s6.a$a, reason: collision with other inner class name */
    public static final class C0570a {
        public /* synthetic */ C0570a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final m b(ReadableMap readableMap, Context context) {
            if (readableMap.hasKey("type") && readableMap.getType("type") == ReadableType.String) {
                String string = readableMap.getString("type");
                if (n.c(string, "linear-gradient")) {
                    return n.f42912c.a(readableMap, context);
                }
                if (n.c(string, "radial-gradient")) {
                    return s.f42955e.a(readableMap, context);
                }
            }
            return null;
        }

        public final a a(ReadableMap readableMap, Context context) {
            m mVarB;
            n.g(context, "context");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (readableMap == null || (mVarB = b(readableMap, context)) == null) {
                return null;
            }
            return new a(mVarB, defaultConstructorMarker);
        }

        private C0570a() {
        }
    }

    public /* synthetic */ a(m mVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar);
    }

    public final Shader a(Rect rect) {
        n.g(rect, "bounds");
        m mVar = this.f42853a;
        if (mVar == null) {
            n.t("gradient");
            mVar = null;
        }
        return mVar.a(rect.width(), rect.height());
    }

    public a() {
    }

    private a(m mVar) {
        this();
        this.f42853a = mVar;
    }
}
