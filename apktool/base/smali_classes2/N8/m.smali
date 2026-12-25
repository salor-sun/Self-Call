.class public final LN8/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lxc/m;

.field private final b:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lxc/m;Lab/a;)V
    .locals 2

    .line 1
    const-string v0, "continuation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LN8/m;->a:Lxc/m;

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LN8/m;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    new-instance v0, LN8/k;

    .line 20
    .line 21
    invoke-direct {v0, p0, p2}, LN8/k;-><init>(LN8/m;Lab/a;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, v0}, Lxc/m;->L(Lkotlin/jvm/functions/Function1;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static synthetic a()LMa/D;
    .locals 1

    .line 1
    invoke-static {}, LN8/m;->g()LMa/D;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic b(LN8/m;Lab/a;Ljava/lang/Throwable;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LN8/m;->c(LN8/m;Lab/a;Ljava/lang/Throwable;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final c(LN8/m;Lab/a;Ljava/lang/Throwable;)LMa/D;
    .locals 1

    .line 1
    iget-object p0, p0, LN8/m;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, p2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final g()LMa/D;
    .locals 1

    .line 1
    sget-object v0, LMa/D;->a:LMa/D;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LN8/m;->a:Lxc/m;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, p1, v1}, Lxc/m;->y(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, LN8/m;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LN8/m;->a:Lxc/m;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lxc/m;->V(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final e(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LN8/l;

    .line 7
    .line 8
    invoke-direct {v0}, LN8/l;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, LN8/m;->f(Ljava/lang/Throwable;Lab/a;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final f(Ljava/lang/Throwable;Lab/a;)Z
    .locals 2

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "beforeComplete"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LN8/m;->a:Lxc/m;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lxc/m;->N(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_0
    iget-object v0, p0, LN8/m;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 25
    .line 26
    .line 27
    :try_start_0
    invoke-interface {p2}, Lab/a;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    iget-object p2, p0, LN8/m;->a:Lxc/m;

    .line 31
    .line 32
    invoke-interface {p2, p1}, Lxc/m;->V(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :catchall_0
    move-exception p2

    .line 37
    iget-object v0, p0, LN8/m;->a:Lxc/m;

    .line 38
    .line 39
    invoke-interface {v0, p1}, Lxc/m;->V(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    throw p2
.end method
