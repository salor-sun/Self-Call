package Sc;

import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f16418a = new f();

    private f() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        p026bb.n.g(logRecord, "record");
        e eVar = e.f16415a;
        String loggerName = logRecord.getLoggerName();
        p026bb.n.f(loggerName, "record.loggerName");
        int iB = g.b(logRecord);
        String message = logRecord.getMessage();
        p026bb.n.f(message, "record.message");
        eVar.a(loggerName, iB, message, logRecord.getThrown());
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }
}
