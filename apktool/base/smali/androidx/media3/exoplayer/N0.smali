.class public interface abstract Landroidx/media3/exoplayer/N0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/L0$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/N0$a;
    }
.end annotation


# virtual methods
.method public C(JJ)J
    .locals 0

    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/N0;->getState()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x1

    .line 6
    if-ne p1, p2, :cond_1

    .line 7
    .line 8
    invoke-interface {p0}, Landroidx/media3/exoplayer/N0;->g()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-interface {p0}, Landroidx/media3/exoplayer/N0;->c()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    :cond_0
    const-wide/32 p1, 0xf4240

    .line 21
    .line 22
    .line 23
    return-wide p1

    .line 24
    :cond_1
    const-wide/16 p1, 0x2710

    .line 25
    .line 26
    return-wide p1
.end method

.method public abstract D(ILM1/K1;LG1/i;)V
.end method

.method public abstract F([LD1/v;LZ1/c0;JJLZ1/D$b;)V
.end method

.method public abstract G()Landroidx/media3/exoplayer/O0;
.end method

.method public J(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract M()LZ1/c0;
.end method

.method public abstract N()J
.end method

.method public abstract O(J)V
.end method

.method public abstract P()LL1/H;
.end method

.method public abstract Q(LD1/V;)V
.end method

.method public abstract a()V
.end method

.method public abstract c()Z
.end method

.method public abstract d()I
.end method

.method public abstract disable()V
.end method

.method public abstract g()Z
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method public abstract getState()I
.end method

.method public abstract i(JJ)V
.end method

.method public abstract j()Z
.end method

.method public m()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract n()V
.end method

.method public abstract r(LL1/J;[LD1/v;LZ1/c0;JZZJJLZ1/D$b;)V
.end method

.method public abstract reset()V
.end method

.method public abstract start()V
.end method

.method public abstract stop()V
.end method

.method public abstract w()V
.end method

.method public abstract z()Z
.end method
