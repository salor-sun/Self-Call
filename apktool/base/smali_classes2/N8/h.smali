.class public final LN8/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN8/h$a;,
        LN8/h$b;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Lab/a;

.field private final c:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Lab/a;)V
    .locals 1

    .line 1
    const-string v0, "lock"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "current"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LN8/h;->a:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object p2, p0, LN8/h;->b:Lab/a;

    .line 17
    .line 18
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LN8/h;->c:Ljava/util/Set;

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic a(LN8/h$b;Lab/a;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LN8/h;->k(LN8/h$b;Lab/a;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic b(LN8/h;LN8/h$b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LN8/h;->g(LN8/h$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c(LN8/h;LN8/h$b;Lab/a;)LN8/h$a;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LN8/h;->h(LN8/h$b;Lab/a;)LN8/h$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(LN8/h;LN8/h$b;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LN8/h;->l(LN8/h$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic e(LN8/h;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LN8/h$b;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LN8/h;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LN8/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final g(LN8/h$b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LN8/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LN8/h;->c:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {v1, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    monitor-exit v0

    .line 13
    throw p1
.end method

.method private final h(LN8/h$b;Lab/a;)LN8/h$a;
    .locals 9

    .line 1
    iget-object v0, p0, LN8/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LN8/h;->c:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x2

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    new-instance p1, LN8/h$a;

    .line 16
    .line 17
    invoke-direct {p1, v3, v4, v2, v4}, LN8/h$a;-><init>(ZLjava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_3

    .line 23
    :cond_0
    iget-object v1, p0, LN8/h;->b:Lab/a;

    .line 24
    .line 25
    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, LN8/a;

    .line 30
    .line 31
    invoke-virtual {v1}, LN8/a;->a()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {p1}, LN8/h$b;->a()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    if-ne v5, v6, :cond_2

    .line 40
    .line 41
    invoke-virtual {v1}, LN8/a;->b()J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    invoke-virtual {p1}, LN8/h$b;->c()J

    .line 46
    .line 47
    .line 48
    move-result-wide v7

    .line 49
    cmp-long v1, v5, v7

    .line 50
    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    iget-object v1, p0, LN8/h;->c:Ljava/util/Set;

    .line 55
    .line 56
    invoke-interface {v1, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    :try_start_1
    sget-object p1, LMa/q;->r:LMa/q$a;

    .line 60
    .line 61
    invoke-interface {p2}, Lab/a;->invoke()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 69
    goto :goto_0

    .line 70
    :catchall_1
    move-exception p1

    .line 71
    :try_start_2
    sget-object p2, LMa/q;->r:LMa/q$a;

    .line 72
    .line 73
    invoke-static {p1}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    :goto_0
    invoke-static {p1}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance p2, LN8/h$a;

    .line 86
    .line 87
    const/4 v1, 0x1

    .line 88
    invoke-direct {p2, v1, p1}, LN8/h$a;-><init>(ZLjava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    move-object p1, p2

    .line 92
    goto :goto_2

    .line 93
    :cond_2
    :goto_1
    new-instance p1, LN8/h$a;

    .line 94
    .line 95
    invoke-direct {p1, v3, v4, v2, v4}, LN8/h$a;-><init>(ZLjava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 96
    .line 97
    .line 98
    :goto_2
    monitor-exit v0

    .line 99
    return-object p1

    .line 100
    :goto_3
    monitor-exit v0

    .line 101
    throw p1
.end method

.method public static synthetic j(LN8/h;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, LN8/h;->i(Ljava/lang/Object;Lab/a;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final k(LN8/h$b;Lab/a;)LMa/D;
    .locals 0

    .line 1
    invoke-virtual {p0}, LN8/h$b;->b()Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    sget-object p0, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p0
.end method

.method private final l(LN8/h$b;)Z
    .locals 5

    .line 1
    iget-object v0, p0, LN8/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LN8/h;->b:Lab/a;

    .line 5
    .line 6
    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LN8/a;

    .line 11
    .line 12
    iget-object v2, p0, LN8/h;->c:Ljava/util/Set;

    .line 13
    .line 14
    invoke-interface {v2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, LN8/a;->a()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p1}, LN8/h$b;->a()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    if-ne v2, v3, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1}, LN8/a;->b()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    invoke-virtual {p1}, LN8/h$b;->c()J

    .line 35
    .line 36
    .line 37
    move-result-wide v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    cmp-long p1, v1, v3

    .line 39
    .line 40
    if-nez p1, :cond_0

    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    const/4 p1, 0x0

    .line 47
    :goto_0
    monitor-exit v0

    .line 48
    return p1

    .line 49
    :goto_1
    monitor-exit v0

    .line 50
    throw p1
.end method

.method private final m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LN8/h$b;
    .locals 5

    .line 1
    iget-object v0, p0, LN8/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LN8/h;->b:Lab/a;

    .line 5
    .line 6
    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LN8/a;

    .line 11
    .line 12
    invoke-virtual {v1}, LN8/a;->a()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eq v2, p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v2, LN8/h$b;

    .line 21
    .line 22
    invoke-virtual {v1}, LN8/a;->b()J

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    invoke-direct {v2, p1, v3, v4, p2}, LN8/h$b;-><init>(Ljava/lang/Object;JLkotlin/jvm/functions/Function1;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LN8/h;->c:Ljava/util/Set;

    .line 30
    .line 31
    invoke-interface {p1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    move-object p1, v2

    .line 35
    :goto_0
    monitor-exit v0

    .line 36
    return-object p1

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    monitor-exit v0

    .line 39
    throw p1
.end method


# virtual methods
.method public final f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    new-instance v0, Lxc/o;

    .line 2
    .line 3
    invoke-static {p3}, LRa/b;->c(LQa/e;)LQa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, Lxc/o;-><init>(LQa/e;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lxc/o;->D()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    new-instance v3, LN8/h$g;

    .line 21
    .line 22
    invoke-direct {v3, v1, p0}, LN8/h$g;-><init>(Ljava/util/concurrent/atomic/AtomicReference;LN8/h;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v3}, LN8/n;->a(Lxc/m;Lab/a;)LN8/m;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    new-instance v4, LN8/h$f;

    .line 30
    .line 31
    invoke-direct {v4, v3}, LN8/h$f;-><init>(LN8/m;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p0, p1, v4}, LN8/h;->e(LN8/h;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LN8/h$b;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    new-instance p1, LM8/T$x;

    .line 41
    .line 42
    const-string p2, "Billing connection changed before the operation could start"

    .line 43
    .line 44
    invoke-direct {p1, p2}, LM8/T$x;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3, p1}, LN8/m;->e(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v0}, Lxc/m;->b()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_1

    .line 59
    .line 60
    invoke-static {p0, p1}, LN8/h;->b(LN8/h;LN8/h$b;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    new-instance v1, LN8/f;

    .line 65
    .line 66
    new-instance v4, LN8/h$c;

    .line 67
    .line 68
    invoke-direct {v4, p0, p1}, LN8/h$c;-><init>(LN8/h;LN8/h$b;)V

    .line 69
    .line 70
    .line 71
    new-instance v5, LN8/h$d;

    .line 72
    .line 73
    invoke-direct {v5, p0, p1, v3}, LN8/h$d;-><init>(LN8/h;LN8/h$b;LN8/m;)V

    .line 74
    .line 75
    .line 76
    new-instance v6, LN8/h$e;

    .line 77
    .line 78
    invoke-direct {v6, p0, p1, v3}, LN8/h$e;-><init>(LN8/h;LN8/h$b;LN8/m;)V

    .line 79
    .line 80
    .line 81
    invoke-direct {v1, v4, v5, v6}, LN8/f;-><init>(Lab/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 82
    .line 83
    .line 84
    :try_start_0
    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :catchall_0
    move-exception p2

    .line 89
    instance-of v3, p2, Ljava/lang/Error;

    .line 90
    .line 91
    if-nez v3, :cond_3

    .line 92
    .line 93
    const/4 p1, 0x2

    .line 94
    invoke-static {v1, p2, v2, p1, v2}, LN8/f;->d(LN8/f;Ljava/lang/Throwable;Lab/a;ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :goto_0
    invoke-virtual {v0}, Lxc/o;->w()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    if-ne p1, p2, :cond_2

    .line 106
    .line 107
    invoke-static {p3}, LSa/h;->c(LQa/e;)V

    .line 108
    .line 109
    .line 110
    :cond_2
    return-object p1

    .line 111
    :cond_3
    invoke-static {p0, p1}, LN8/h;->b(LN8/h;LN8/h$b;)V

    .line 112
    .line 113
    .line 114
    throw p2
.end method

.method public final i(Ljava/lang/Object;Lab/a;)Ljava/util/List;
    .locals 5

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN8/h;->a:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, LN8/h;->c:Ljava/util/Set;

    .line 10
    .line 11
    check-cast v1, Ljava/lang/Iterable;

    .line 12
    .line 13
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    move-object v4, v3

    .line 33
    check-cast v4, LN8/h$b;

    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v4}, LN8/h$b;->a()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    if-ne v4, p1, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_3

    .line 46
    :cond_1
    :goto_1
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget-object p1, p0, LN8/h;->c:Ljava/util/Set;

    .line 51
    .line 52
    invoke-interface {p1, v2}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 53
    .line 54
    .line 55
    new-instance p1, Ljava/util/ArrayList;

    .line 56
    .line 57
    const/16 v1, 0xa

    .line 58
    .line 59
    invoke-static {v2, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 64
    .line 65
    .line 66
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_3

    .line 75
    .line 76
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, LN8/h$b;

    .line 81
    .line 82
    new-instance v3, LN8/g;

    .line 83
    .line 84
    invoke-direct {v3, v2, p2}, LN8/g;-><init>(LN8/h$b;Lab/a;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    monitor-exit v0

    .line 92
    return-object p1

    .line 93
    :goto_3
    monitor-exit v0

    .line 94
    throw p1
.end method
