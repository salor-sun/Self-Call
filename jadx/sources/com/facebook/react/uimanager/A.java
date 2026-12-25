package com.facebook.react.uimanager;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f29918c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f29919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f29920b;

    public static final class a {

        /* JADX INFO: renamed from: com.facebook.react.uimanager.A$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0410a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f29921a;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Number.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.String.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f29921a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final A a(Dynamic dynamic) {
            p026bb.n.g(dynamic, "dynamic");
            int i10 = C0410a.f29921a[dynamic.getType().ordinal()];
            if (i10 == 1) {
                double dAsDouble = dynamic.asDouble();
                if (dAsDouble >= 0.0d) {
                    return new A((float) dAsDouble, B.POINT);
                }
                return null;
            }
            if (i10 != 2) {
                p146k4.a.I("ReactNative", "Unsupported type for radius property: " + dynamic.getType());
                return null;
            }
            String strAsString = dynamic.asString();
            if (strAsString == null || !p308vc.q.x(strAsString, "%", false, 2, null)) {
                p146k4.a.I("ReactNative", "Invalid string value: " + strAsString);
                return null;
            }
            try {
                String strSubstring = strAsString.substring(0, strAsString.length() - 1);
                p026bb.n.f(strSubstring, "substring(...)");
                float f10 = Float.parseFloat(strSubstring);
                if (f10 >= 0.0f) {
                    return new A(f10, B.PERCENT);
                }
                return null;
            } catch (NumberFormatException unused) {
                p146k4.a.I("ReactNative", "Invalid percentage format: " + strAsString);
                return null;
            }
        }

        private a() {
        }
    }

    public A(float f10, B b10) {
        p026bb.n.g(b10, "type");
        this.f29919a = f10;
        this.f29920b = b10;
    }

    public final B a() {
        return this.f29920b;
    }

    public final float b(float f10) {
        return this.f29920b == B.PERCENT ? (this.f29919a / 100) * f10 : this.f29919a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return Float.compare(this.f29919a, a10.f29919a) == 0 && this.f29920b == a10.f29920b;
    }

    public int hashCode() {
        return (Float.hashCode(this.f29919a) * 31) + this.f29920b.hashCode();
    }

    public String toString() {
        return "LengthPercentage(value=" + this.f29919a + ", type=" + this.f29920b + ")";
    }
}
