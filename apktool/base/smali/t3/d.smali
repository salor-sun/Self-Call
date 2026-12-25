.class public abstract Lt3/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LWc/j;)Lt3/b;
    .locals 1

    .line 1
    new-instance v0, Lt3/a;

    .line 2
    .line 3
    invoke-interface {p0}, LWc/j;->q()Ljava/io/InputStream;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lb4/g;->l(Ljava/io/InputStream;)Lb4/g;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, p0}, Lt3/a;-><init>(Lb4/g;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
