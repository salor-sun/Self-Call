.class public final LCc/v;
.super Lxc/J;
.source "SourceFile"

# interfaces
.implements Lxc/X;


# instance fields
.field private final synthetic s:Lxc/X;

.field private final t:Lxc/J;

.field private final u:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lxc/J;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lxc/J;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lxc/X;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lxc/X;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-static {}, Lxc/U;->a()Lxc/X;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_1
    iput-object v0, p0, LCc/v;->s:Lxc/X;

    .line 20
    .line 21
    iput-object p1, p0, LCc/v;->t:Lxc/J;

    .line 22
    .line 23
    iput-object p2, p0, LCc/v;->u:Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public B0(JLjava/lang/Runnable;LQa/i;)Lxc/d0;
    .locals 1

    .line 1
    iget-object v0, p0, LCc/v;->s:Lxc/X;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Lxc/X;->B0(JLjava/lang/Runnable;LQa/i;)Lxc/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public V0(LQa/i;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LCc/v;->t:Lxc/J;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lxc/J;->V0(LQa/i;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public W0(LQa/i;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LCc/v;->t:Lxc/J;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxc/J;->W0(LQa/i;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public r0(JLxc/m;)V
    .locals 1

    .line 1
    iget-object v0, p0, LCc/v;->s:Lxc/X;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lxc/X;->r0(JLxc/m;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LCc/v;->u:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
