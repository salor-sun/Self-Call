.class public abstract Llb/K0$a;
.super Llb/A;
.source "SourceFile"

# interfaces
.implements Lib/g;
.implements Lib/k$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llb/K0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Llb/A;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public c0()Llb/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llb/K0$a;->k0()Llb/K0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/K0;->c0()Llb/d0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public d0()Lmb/h;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public h0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Llb/K0$a;->k0()Llb/K0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/K0;->h0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public abstract j0()Lrb/Y;
.end method

.method public abstract k0()Llb/K0;
.end method

.method public s()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Llb/K0$a;->j0()Lrb/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lrb/z;->s()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method
