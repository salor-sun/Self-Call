package bd;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f27428a = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f27429b = StandardCharsets.US_ASCII;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f27430c = StandardCharsets.UTF_16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f27431d = StandardCharsets.UTF_16BE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f27432e = StandardCharsets.UTF_16LE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f27433f = StandardCharsets.UTF_8;

    public static Charset a(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }
}
