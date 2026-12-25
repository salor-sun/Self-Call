.class public abstract Lma/j;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Landroid/content/Context;Ljava/lang/String;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "media_type != 0 AND bucket_display_name=?"

    .line 2
    .line 3
    filled-new-array {p1}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p0, v0, p1, p2}, Lma/d;->f(Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
