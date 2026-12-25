.class final Lxc/M0;
.super Lxc/B0;
.source "SourceFile"


# instance fields
.field private final u:Lxc/o;


# direct methods
.method public constructor <init>(Lxc/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lxc/B0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxc/M0;->u:Lxc/o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public w()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public x(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lxc/B0;->v()Lxc/C0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lxc/C0;->h0()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    instance-of v0, p1, Lxc/B;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lxc/M0;->u:Lxc/o;

    .line 14
    .line 15
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 16
    .line 17
    check-cast p1, Lxc/B;

    .line 18
    .line 19
    iget-object p1, p1, Lxc/B;->a:Ljava/lang/Throwable;

    .line 20
    .line 21
    invoke-static {p1}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {v0, p1}, LQa/e;->H(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object v0, p0, Lxc/M0;->u:Lxc/o;

    .line 34
    .line 35
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 36
    .line 37
    invoke-static {p1}, Lxc/D0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {v0, p1}, LQa/e;->H(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
