.class public final LG/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/r0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG/e$a;,
        LG/e$b;
    }
.end annotation


# instance fields
.field private final q:Lab/a;

.field private final r:Ljava/lang/Object;

.field private s:Ljava/lang/Throwable;

.field private final t:LO/a;

.field private u:Lq/L;

.field private v:Lq/L;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lab/a;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG/e;->q:Lab/a;

    .line 5
    .line 6
    new-instance p1, Ljava/lang/Object;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LG/e;->r:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-static {}, LG/e$a;->b()LO/a;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LG/e;->t:LO/a;

    .line 18
    .line 19
    new-instance p1, Lq/L;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    const/4 v1, 0x1

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-direct {p1, v0, v1, v2}, Lq/L;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LG/e;->u:Lq/L;

    .line 28
    .line 29
    new-instance p1, Lq/L;

    .line 30
    .line 31
    invoke-direct {p1, v0, v1, v2}, Lq/L;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, LG/e;->v:Lq/L;

    .line 35
    .line 36
    return-void
.end method

.method public static final synthetic a(LG/e;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LG/e;->i(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c(LG/e;)Lq/L;
    .locals 0

    .line 1
    iget-object p0, p0, LG/e;->u:Lq/L;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LG/e;)Ljava/lang/Throwable;
    .locals 0

    .line 1
    iget-object p0, p0, LG/e;->s:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LG/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LG/e;->r:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LG/e;)Lab/a;
    .locals 0

    .line 1
    iget-object p0, p0, LG/e;->q:Lab/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(LG/e;)LO/a;
    .locals 0

    .line 1
    iget-object p0, p0, LG/e;->t:LO/a;

    .line 2
    .line 3
    return-object p0
.end method

.method private final i(Ljava/lang/Throwable;)V
    .locals 6

    .line 1
    iget-object v0, p0, LG/e;->r:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LG/e;->s:Ljava/lang/Throwable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    iput-object p1, p0, LG/e;->s:Ljava/lang/Throwable;

    .line 11
    .line 12
    iget-object v1, p0, LG/e;->u:Lq/L;

    .line 13
    .line 14
    iget-object v2, v1, Lq/U;->a:[Ljava/lang/Object;

    .line 15
    .line 16
    iget v1, v1, Lq/U;->b:I

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    move v4, v3

    .line 20
    :goto_0
    if-ge v4, v1, :cond_1

    .line 21
    .line 22
    aget-object v5, v2, v4

    .line 23
    .line 24
    check-cast v5, LG/e$b;

    .line 25
    .line 26
    invoke-virtual {v5, p1}, LG/e$b;->c(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 v4, v4, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object p1, p0, LG/e;->u:Lq/L;

    .line 35
    .line 36
    invoke-virtual {p1}, Lq/L;->n()V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LG/e;->t:LO/a;

    .line 40
    .line 41
    :cond_2
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    ushr-int/lit8 v2, v1, 0x1b

    .line 46
    .line 47
    and-int/lit8 v2, v2, 0xf

    .line 48
    .line 49
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    invoke-static {p1, v2, v3}, LG/e$a;->a(LO/a;II)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    invoke-virtual {p1, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    .line 63
    monitor-exit v0

    .line 64
    return-void

    .line 65
    :goto_1
    monitor-exit v0

    .line 66
    throw p1
.end method


# virtual methods
.method public M0(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LG/r0$a;->a(LG/r0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public R0(LQa/i;)LQa/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LG/r0$a;->d(LG/r0;LQa/i;)LQa/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final k()Z
    .locals 2

    .line 1
    iget-object v0, p0, LG/e;->t:LO/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const v1, 0x7ffffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public final l(J)V
    .locals 6

    .line 1
    iget-object v0, p0, LG/e;->r:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LG/e;->u:Lq/L;

    .line 5
    .line 6
    iget-object v2, p0, LG/e;->v:Lq/L;

    .line 7
    .line 8
    iput-object v2, p0, LG/e;->u:Lq/L;

    .line 9
    .line 10
    iput-object v1, p0, LG/e;->v:Lq/L;

    .line 11
    .line 12
    iget-object v2, p0, LG/e;->t:LO/a;

    .line 13
    .line 14
    :cond_0
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    ushr-int/lit8 v4, v3, 0x1b

    .line 19
    .line 20
    and-int/lit8 v4, v4, 0xf

    .line 21
    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    invoke-static {v2, v4, v5}, LG/e$a;->a(LO/a;II)I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1}, Lq/U;->d()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    :goto_0
    if-ge v5, v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, v5}, Lq/U;->c(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, LG/e$b;

    .line 46
    .line 47
    invoke-virtual {v3, p1, p2}, LG/e$b;->b(J)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v5, v5, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    invoke-virtual {v1}, Lq/L;->n()V

    .line 56
    .line 57
    .line 58
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    monitor-exit v0

    .line 61
    return-void

    .line 62
    :goto_1
    monitor-exit v0

    .line 63
    throw p1
.end method

.method public m(LQa/i$c;)LQa/i$b;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LG/r0$a;->b(LG/r0;LQa/i$c;)LQa/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p0(LQa/i$c;)LQa/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LG/r0$a;->c(LG/r0;LQa/i$c;)LQa/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z(Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    new-instance v0, Lxc/o;

    .line 2
    .line 3
    invoke-static {p2}, LRa/b;->c(LQa/e;)LQa/e;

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
    new-instance v1, LG/e$b;

    .line 15
    .line 16
    invoke-direct {v1, p1, v0}, LG/e$b;-><init>(Lkotlin/jvm/functions/Function1;Lxc/m;)V

    .line 17
    .line 18
    .line 19
    new-instance p1, Lbb/B;

    .line 20
    .line 21
    invoke-direct {p1}, Lbb/B;-><init>()V

    .line 22
    .line 23
    .line 24
    const/4 v3, -0x1

    .line 25
    iput v3, p1, Lbb/B;->q:I

    .line 26
    .line 27
    invoke-static {p0}, LG/e;->f(LG/e;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    monitor-enter v3

    .line 32
    :try_start_0
    invoke-static {p0}, LG/e;->d(LG/e;)Ljava/lang/Throwable;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    sget-object p1, LMa/q;->r:LMa/q$a;

    .line 39
    .line 40
    invoke-static {v4}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {v0, p1}, LQa/e;->H(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    monitor-exit v3

    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_2

    .line 55
    :cond_0
    :try_start_1
    invoke-static {p0}, LG/e;->h(LG/e;)LO/a;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    :cond_1
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    add-int/lit8 v6, v5, 0x1

    .line 64
    .line 65
    invoke-virtual {v4, v5, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_1

    .line 70
    .line 71
    const v4, 0x7ffffff

    .line 72
    .line 73
    .line 74
    and-int/2addr v4, v6

    .line 75
    if-ne v4, v2, :cond_2

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    const/4 v2, 0x0

    .line 79
    :goto_0
    ushr-int/lit8 v4, v6, 0x1b

    .line 80
    .line 81
    and-int/lit8 v4, v4, 0xf

    .line 82
    .line 83
    iput v4, p1, Lbb/B;->q:I

    .line 84
    .line 85
    invoke-static {p0}, LG/e;->c(LG/e;)Lq/L;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-virtual {v4, v1}, Lq/L;->k(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 90
    .line 91
    .line 92
    monitor-exit v3

    .line 93
    new-instance v3, LG/e$c;

    .line 94
    .line 95
    invoke-direct {v3, v1, p0, p1}, LG/e$c;-><init>(LG/e$b;LG/e;Lbb/B;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v0, v3}, Lxc/m;->L(Lkotlin/jvm/functions/Function1;)V

    .line 99
    .line 100
    .line 101
    if-eqz v2, :cond_3

    .line 102
    .line 103
    invoke-static {p0}, LG/e;->g(LG/e;)Lab/a;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_3

    .line 108
    .line 109
    :try_start_2
    invoke-static {p0}, LG/e;->g(LG/e;)Lab/a;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-interface {p1}, Lab/a;->invoke()Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :catchall_1
    move-exception p1

    .line 118
    invoke-static {p0, p1}, LG/e;->a(LG/e;Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    :cond_3
    :goto_1
    invoke-virtual {v0}, Lxc/o;->w()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-ne p1, v0, :cond_4

    .line 130
    .line 131
    invoke-static {p2}, LSa/h;->c(LQa/e;)V

    .line 132
    .line 133
    .line 134
    :cond_4
    return-object p1

    .line 135
    :goto_2
    monitor-exit v3

    .line 136
    throw p1
.end method
