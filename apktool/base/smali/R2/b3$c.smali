.class final LR2/b3$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/A$c;
.implements LD1/N$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR2/b3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field private final a:LR2/R4;

.field private final b:LR2/c3;

.field final synthetic c:LR2/b3;


# direct methods
.method public constructor <init>(LR2/b3;LR2/R4;LR2/c3;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR2/b3$c;->c:LR2/b3;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LR2/b3$c;->a:LR2/R4;

    .line 7
    .line 8
    iput-object p3, p0, LR2/b3$c;->b:LR2/c3;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public J(LR2/A;LR2/P6;)V
    .locals 1

    .line 1
    iget-object p1, p0, LR2/b3$c;->a:LR2/R4;

    .line 2
    .line 3
    iget-object p2, p0, LR2/b3$c;->b:LR2/c3;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, p2, v0}, LR2/R4;->t(LR2/c3;Z)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public U(LR2/A;Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object p1, p0, LR2/b3$c;->a:LR2/R4;

    .line 2
    .line 3
    iget-object p2, p0, LR2/b3$c;->b:LR2/c3;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, p2, v0}, LR2/R4;->t(LR2/c3;Z)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public i0(LR2/A;)V
    .locals 2

    .line 1
    iget-object p1, p0, LR2/b3$c;->a:LR2/R4;

    .line 2
    .line 3
    iget-object v0, p0, LR2/b3$c;->b:LR2/c3;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, LR2/R4;->p(LR2/c3;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LR2/b3$c;->a:LR2/R4;

    .line 12
    .line 13
    iget-object v0, p0, LR2/b3$c;->b:LR2/c3;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, LR2/R4;->v(LR2/c3;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p1, p0, LR2/b3$c;->a:LR2/R4;

    .line 19
    .line 20
    iget-object v0, p0, LR2/b3$c;->b:LR2/c3;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {p1, v0, v1}, LR2/R4;->t(LR2/c3;Z)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public j0(LR2/A;LR2/O6;Landroid/os/Bundle;)Lcom/google/common/util/concurrent/o;
    .locals 0

    .line 1
    iget-object p1, p2, LR2/O6;->b:Ljava/lang/String;

    .line 2
    .line 3
    const-string p2, "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LR2/b3$c;->c:LR2/b3;

    .line 12
    .line 13
    iget-object p2, p0, LR2/b3$c;->b:LR2/c3;

    .line 14
    .line 15
    invoke-static {p1, p2}, LR2/b3;->e(LR2/b3;LR2/c3;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, -0x6

    .line 21
    :goto_0
    new-instance p2, LR2/S6;

    .line 22
    .line 23
    invoke-direct {p2, p1}, LR2/S6;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-static {p2}, Lcom/google/common/util/concurrent/i;->d(Ljava/lang/Object;)Lcom/google/common/util/concurrent/o;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public n0(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LR2/b3$c;->a:LR2/R4;

    .line 4
    .line 5
    iget-object v0, p0, LR2/b3$c;->b:LR2/c3;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, v0, v1}, LR2/R4;->t(LR2/c3;Z)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public p0(LD1/N;LD1/N$c;)V
    .locals 3

    .line 1
    const/4 p1, 0x4

    .line 2
    const/4 v0, 0x5

    .line 3
    const/16 v1, 0xe

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    filled-new-array {p1, v0, v1, v2}, [I

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p2, p1}, LD1/N$c;->a([I)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, LR2/b3$c;->a:LR2/R4;

    .line 17
    .line 18
    iget-object p2, p0, LR2/b3$c;->b:LR2/c3;

    .line 19
    .line 20
    invoke-virtual {p1, p2, v2}, LR2/R4;->t(LR2/c3;Z)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
