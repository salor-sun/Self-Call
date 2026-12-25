.class public abstract Lb8/r;
.super Lb8/v;
.source "SourceFile"

# interfaces
.implements Ljava/util/Map;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb8/r$a;
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb8/v;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static n()Lb8/r$a;
    .locals 1

    .line 1
    new-instance v0, Lb8/r$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lb8/r$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static q()Lb8/r;
    .locals 1

    .line 1
    sget-object v0, Lb8/M;->z:Lb8/M;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method bridge synthetic g()Lb8/s;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb8/r;->o()Lb8/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic m()Lb8/s;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb8/r;->r()Lb8/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method final o()Lb8/w;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    const-string v1, "should never be called"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public abstract p()Lb8/r;
.end method

.method public r()Lb8/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb8/r;->p()Lb8/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lb8/v;->k()Lb8/w;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public bridge synthetic values()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb8/r;->r()Lb8/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
