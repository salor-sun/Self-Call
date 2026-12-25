.class final LGc/f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lxc/m;
.implements Lxc/a1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LGc/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field public final q:Lxc/o;

.field public final r:Ljava/lang/Object;

.field final synthetic s:LGc/f;


# direct methods
.method public constructor <init>(LGc/f;Lxc/o;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LGc/f$a;->s:LGc/f;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LGc/f$a;->q:Lxc/o;

    .line 7
    .line 8
    iput-object p3, p0, LGc/f$a;->r:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic d(LGc/f;LGc/f$a;Ljava/lang/Throwable;LMa/D;LQa/i;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LGc/f$a;->k(LGc/f;LGc/f$a;Ljava/lang/Throwable;LMa/D;LQa/i;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic e(LGc/f;LGc/f$a;Ljava/lang/Throwable;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LGc/f$a;->g(LGc/f;LGc/f$a;Ljava/lang/Throwable;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final g(LGc/f;LGc/f$a;Ljava/lang/Throwable;)LMa/D;
    .locals 0

    .line 1
    iget-object p1, p1, LGc/f$a;->r:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LGc/f;->e(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final k(LGc/f;LGc/f$a;Ljava/lang/Throwable;LMa/D;LQa/i;)LMa/D;
    .locals 0

    .line 1
    invoke-static {}, LGc/f;->y()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object p3, p1, LGc/f$a;->r:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {p2, p0, p3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p1, LGc/f$a;->r:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LGc/f;->e(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, LMa/D;->a:LMa/D;

    .line 16
    .line 17
    return-object p0
.end method


# virtual methods
.method public H(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxc/o;->H(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic I(Ljava/lang/Object;Lab/o;)V
    .locals 0

    .line 1
    check-cast p1, LMa/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LGc/f$a;->f(LMa/D;Lab/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic K(Lxc/J;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, LMa/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LGc/f$a;->h(Lxc/J;LMa/D;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public L(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxc/o;->L(Lkotlin/jvm/functions/Function1;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public N(Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxc/o;->N(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public Q(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxc/o;->Q(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic U(Ljava/lang/Object;Ljava/lang/Object;Lab/o;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LMa/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LGc/f$a;->j(LMa/D;Ljava/lang/Object;Lab/o;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public V(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxc/o;->V(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a()LQa/i;
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lxc/o;->a()LQa/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lxc/o;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c(LCc/A;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lxc/o;->c(LCc/A;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(LMa/D;Lab/o;)V
    .locals 2

    .line 1
    invoke-static {}, LGc/f;->y()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, LGc/f$a;->s:LGc/f;

    .line 6
    .line 7
    iget-object v1, p0, LGc/f$a;->r:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, LGc/f$a;->q:Lxc/o;

    .line 13
    .line 14
    iget-object v0, p0, LGc/f$a;->s:LGc/f;

    .line 15
    .line 16
    new-instance v1, LGc/e;

    .line 17
    .line 18
    invoke-direct {v1, v0, p0}, LGc/e;-><init>(LGc/f;LGc/f$a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1, v1}, Lxc/o;->T(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public h(Lxc/J;LMa/D;)V
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lxc/o;->K(Lxc/J;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i(LMa/D;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lxc/o;->y(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public isCancelled()Z
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lxc/o;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j(LMa/D;Ljava/lang/Object;Lab/o;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p3, p0, LGc/f$a;->s:LGc/f;

    .line 2
    .line 3
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 4
    .line 5
    new-instance v1, LGc/d;

    .line 6
    .line 7
    invoke-direct {v1, p3, p0}, LGc/d;-><init>(LGc/f;LGc/f$a;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1, p2, v1}, Lxc/o;->U(Ljava/lang/Object;Ljava/lang/Object;Lab/o;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-static {}, LGc/f;->y()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, LGc/f$a;->s:LGc/f;

    .line 21
    .line 22
    iget-object v0, p0, LGc/f$a;->r:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {p2, p3, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-object p1
.end method

.method public o()Z
    .locals 1

    .line 1
    iget-object v0, p0, LGc/f$a;->q:Lxc/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lxc/o;->o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic y(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LMa/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LGc/f$a;->i(LMa/D;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
