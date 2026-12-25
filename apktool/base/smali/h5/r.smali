.class public abstract Lh5/r;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lj4/n;Lm4/d;Lh5/x$a;)Lh5/n;
    .locals 7

    .line 1
    new-instance v1, Lh5/r$a;

    .line 2
    .line 3
    invoke-direct {v1}, Lh5/r$a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lh5/w;

    .line 7
    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v3, p0

    .line 12
    move-object v2, p2

    .line 13
    invoke-direct/range {v0 .. v6}, Lh5/w;-><init>(Lh5/D;Lh5/x$a;Lj4/n;Lh5/n$b;ZZ)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v0}, Lm4/d;->a(Lm4/c;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
