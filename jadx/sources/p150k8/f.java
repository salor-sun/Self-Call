package p150k8;

import java.io.IOException;
import java.io.StringWriter;
import p178m8.m;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public e a() {
        if (j()) {
            return (e) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public i b() {
        if (o()) {
            return (i) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public k f() {
        if (p()) {
            return (k) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public boolean j() {
        return this instanceof e;
    }

    public boolean n() {
        return this instanceof h;
    }

    public boolean o() {
        return this instanceof i;
    }

    public boolean p() {
        return this instanceof k;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            c cVar = new c(stringWriter);
            cVar.b0(true);
            m.a(this, cVar);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
