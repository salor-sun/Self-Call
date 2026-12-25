package com.facebook.react.devsupport;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import java.io.File;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0 f29550a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f29551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f29552c;

    static {
        Pattern patternCompile = Pattern.compile("^(?:(.*?)@)?(.*?)\\:([0-9]+)\\:([0-9]+)$");
        p026bb.n.f(patternCompile, "compile(...)");
        f29551b = patternCompile;
        Pattern patternCompile2 = Pattern.compile("\\s*(?:at)\\s*(.+?)\\s*[@(](.*):([0-9]+):([0-9]+)[)]$");
        p026bb.n.f(patternCompile2, "compile(...)");
        f29552c = patternCompile2;
    }

    private u0() {
    }

    public static final M5.j[] a(Throwable th) {
        p026bb.n.g(th, "exception");
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        M5.j[] jVarArr = new M5.j[length];
        for (int i10 = 0; i10 < length; i10++) {
            String className = stackTrace[i10].getClassName();
            String fileName = stackTrace[i10].getFileName();
            String methodName = stackTrace[i10].getMethodName();
            p026bb.n.f(methodName, "getMethodName(...)");
            jVarArr[i10] = new a(className, fileName, methodName, stackTrace[i10].getLineNumber(), -1, false, 32, null);
        }
        return jVarArr;
    }

    public static final JavaOnlyMap b(ReactJsExceptionHandler.ProcessedError processedError) {
        p026bb.n.g(processedError, "error");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        for (ReactJsExceptionHandler.ProcessedError.StackFrame stackFrame : processedError.getStack()) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            Integer column = stackFrame.getColumn();
            if (column != null) {
                javaOnlyMap.putDouble("column", column.intValue());
            }
            Integer lineNumber = stackFrame.getLineNumber();
            if (lineNumber != null) {
                javaOnlyMap.putDouble("lineNumber", lineNumber.intValue());
            }
            javaOnlyMap.putString("file", stackFrame.getFile());
            javaOnlyMap.putString("methodName", stackFrame.getMethodName());
            javaOnlyArray.pushMap(javaOnlyMap);
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.putString("message", processedError.getMessage());
        String originalMessage = processedError.getOriginalMessage();
        if (originalMessage != null) {
            javaOnlyMap2.putString("originalMessage", originalMessage);
        }
        String name = processedError.getName();
        if (name != null) {
            javaOnlyMap2.putString("name", name);
        }
        String componentStack = processedError.getComponentStack();
        if (componentStack != null) {
            javaOnlyMap2.putString("componentStack", componentStack);
        }
        javaOnlyMap2.putArray("stack", javaOnlyArray);
        javaOnlyMap2.putInt("id", processedError.getId());
        javaOnlyMap2.putBoolean("isFatal", processedError.isFatal());
        javaOnlyMap2.putMap("extraData", processedError.getExtraData());
        return javaOnlyMap2;
    }

    public final String c(M5.j jVar) {
        p026bb.n.g(jVar, "frame");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jVar.getFileName());
        int iA = jVar.a();
        if (iA > 0) {
            sb2.append(":");
            sb2.append(iA);
            int column = jVar.getColumn();
            if (column > 0) {
                sb2.append(":");
                sb2.append(column);
            }
        }
        String string = sb2.toString();
        p026bb.n.f(string, "toString(...)");
        return string;
    }

    public static final class a implements M5.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f29553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f29554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f29555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f29556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f29557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f29558f;

        public a(String str, String str2, String str3, int i10, int i11, boolean z10) {
            p026bb.n.g(str3, "method");
            this.f29553a = str;
            this.f29554b = str2;
            this.f29555c = str3;
            this.f29556d = i10;
            this.f29557e = i11;
            this.f29558f = z10;
        }

        @Override // M5.j
        public int a() {
            return this.f29556d;
        }

        @Override // M5.j
        public String b() {
            return this.f29555c;
        }

        @Override // M5.j
        public boolean c() {
            return this.f29558f;
        }

        @Override // M5.j
        public int getColumn() {
            return this.f29557e;
        }

        @Override // M5.j
        public String getFile() {
            return this.f29553a;
        }

        @Override // M5.j
        public String getFileName() {
            return this.f29554b;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, String str2, String str3, int i10, int i11, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i12 & 2) != 0) {
                str2 = str != null ? new File(str).getName() : null;
            }
            this(str, str2, str3, i10, i11, (i12 & 32) != 0 ? false : z10);
        }
    }
}
