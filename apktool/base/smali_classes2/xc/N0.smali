.class final Lxc/N0;
.super Lxc/B0;
.source "SourceFile"


# instance fields
.field private final u:LQa/e;


# direct methods
.method public constructor <init>(LQa/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lxc/B0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxc/N0;->u:LQa/e;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lxc/N0;->u:LQa/e;

    .line 2
    .line 3
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 4
    .line 5
    sget-object v0, LMa/D;->a:LMa/D;

    .line 6
    .line 7
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1, v0}, LQa/e;->H(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
