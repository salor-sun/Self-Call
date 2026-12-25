.class public LCc/z;
.super Lxc/a;
.source "SourceFile"

# interfaces
.implements LSa/e;


# instance fields
.field public final t:LQa/e;


# direct methods
.method public constructor <init>(LQa/i;LQa/e;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0, v0}, Lxc/a;-><init>(LQa/i;ZZ)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, LCc/z;->t:LQa/e;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method protected X0(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LCc/z;->t:LQa/e;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lxc/D;->a(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LQa/e;->H(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final f()LSa/e;
    .locals 2

    .line 1
    iget-object v0, p0, LCc/z;->t:LQa/e;

    .line 2
    .line 3
    instance-of v1, v0, LSa/e;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LSa/e;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method protected final o0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method protected p(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LCc/z;->t:LQa/e;

    .line 2
    .line 3
    invoke-static {v0}, LRa/b;->c(LQa/e;)LQa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LCc/z;->t:LQa/e;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lxc/D;->a(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {v0, p1}, LCc/i;->b(LQa/e;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
