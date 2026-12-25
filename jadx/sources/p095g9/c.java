package p095g9;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public enum c {
    Trace("trace"),
    Timer("timer"),
    Stacktrace("stacktrace"),
    Debug("debug"),
    Info("info"),
    Warn("warn"),
    Error("error"),
    Fatal("fatal");


    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f35939B = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f35940r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f35949q;

    public static final class a {

        /* JADX INFO: renamed from: g9.c$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0474a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f35950a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.Trace.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.Timer.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.Stacktrace.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[c.Debug.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[c.Info.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[c.Warn.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[c.Error.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[c.Fatal.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                f35950a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(c cVar) {
            n.g(cVar, "type");
            switch (C0474a.f35950a[cVar.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    return 3;
                case 5:
                    return 4;
                case 6:
                    return 5;
                case 7:
                    return 6;
                case 8:
                    return 7;
                default:
                    throw new Ma.n();
            }
        }

        private a() {
        }
    }

    c(String str) {
        this.f35949q = str;
    }

    public final String f() {
        return this.f35949q;
    }
}
