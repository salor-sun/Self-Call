.class public final LG/s1$b;
.super LQa/a;
.source "SourceFile"

# interfaces
.implements Lxc/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/s1;->getCoroutineContext()LQa/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic r:LS/h;

.field final synthetic s:LG/s1;


# direct methods
.method public constructor <init>(Lxc/K$b;LS/h;LG/s1;)V
    .locals 0

    .line 1
    iput-object p2, p0, LG/s1$b;->r:LS/h;

    .line 2
    .line 3
    iput-object p3, p0, LG/s1$b;->s:LG/s1;

    .line 4
    .line 5
    invoke-direct {p0, p1}, LQa/a;-><init>(LQa/i$c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a0(LQa/i;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG/s1$b;->r:LS/h;

    .line 2
    .line 3
    iget-object v1, p0, LG/s1$b;->s:LG/s1;

    .line 4
    .line 5
    invoke-virtual {v0, p2, v1}, LS/h;->a(Ljava/lang/Throwable;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LG/s1$b;->s:LG/s1;

    .line 9
    .line 10
    invoke-static {v0}, LG/s1;->b(LG/s1;)LQa/i;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lxc/K;->n:Lxc/K$b;

    .line 15
    .line 16
    invoke-interface {v0, v1}, LQa/i;->m(LQa/i$c;)LQa/i$b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lxc/K;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-interface {v0, p1, p2}, Lxc/K;->a0(LQa/i;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, LG/s1$b;->s:LG/s1;

    .line 29
    .line 30
    invoke-static {v0}, LG/s1;->e(LG/s1;)LQa/i;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0, v1}, LQa/i;->m(LQa/i$c;)LQa/i$b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lxc/K;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-interface {v0, p1, p2}, Lxc/K;->a0(LQa/i;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    throw p2
.end method
