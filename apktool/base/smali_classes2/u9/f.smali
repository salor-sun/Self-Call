.class public final Lu9/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu9/f$a;,
        Lu9/f$b;
    }
.end annotation


# static fields
.field public static final a:Lu9/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lu9/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lu9/f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lu9/f;->a:Lu9/f;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/r;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lu9/f;->u(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/r;)V

    return-void
.end method

.method public static synthetic b(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/h1;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lu9/f;->v(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/h1;)V

    return-void
.end method

.method public static synthetic c(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;LM8/T;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lu9/f;->s(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;LM8/T;)V

    return-void
.end method

.method public static synthetic d(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/O1;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lu9/f;->t(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/O1;)V

    return-void
.end method

.method public static synthetic e(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/h1;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lu9/f;->r(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/h1;)V

    return-void
.end method

.method private final n(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p6}, Lu9/f;->h(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;)V

    .line 4
    .line 5
    .line 6
    sget-object p5, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    invoke-static {p5}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    move-object p5, v0

    .line 15
    sget-object p6, LMa/q;->r:LMa/q$a;

    .line 16
    .line 17
    invoke-static {p5}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p5

    .line 21
    invoke-static {p5}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p5

    .line 25
    :goto_0
    invoke-static {p5}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 26
    .line 27
    .line 28
    move-result-object p5

    .line 29
    if-eqz p5, :cond_0

    .line 30
    .line 31
    sget-object p6, Lu9/g;->a:Lu9/g;

    .line 32
    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v1, "buffer/send "

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p10

    .line 50
    invoke-virtual {p6, p10, p5}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    const-string p6, "code"

    .line 54
    .line 55
    invoke-static {p6, p8}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 56
    .line 57
    .line 58
    move-result-object p6

    .line 59
    invoke-virtual {p5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p5

    .line 63
    new-instance p8, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {p8}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p8, p9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p9, ": "

    .line 72
    .line 73
    invoke-virtual {p8, p9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p8, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p5

    .line 83
    const-string p8, "message"

    .line 84
    .line 85
    invoke-static {p8, p5}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 86
    .line 87
    .line 88
    move-result-object p5

    .line 89
    filled-new-array {p6, p5}, [Lkotlin/Pair;

    .line 90
    .line 91
    .line 92
    move-result-object p5

    .line 93
    invoke-static {p5}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 94
    .line 95
    .line 96
    move-result-object p5

    .line 97
    move-object p6, p7

    .line 98
    move-object p7, p5

    .line 99
    move-object p5, p4

    .line 100
    move-object p4, p3

    .line 101
    move-object p3, p2

    .line 102
    move-object p2, p1

    .line 103
    sget-object p1, Lu9/f;->a:Lu9/f;

    .line 104
    .line 105
    :try_start_1
    invoke-virtual/range {p1 .. p7}, Lu9/f;->h(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;)V

    .line 106
    .line 107
    .line 108
    sget-object p1, LMa/D;->a:LMa/D;

    .line 109
    .line 110
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 114
    goto :goto_1

    .line 115
    :catchall_1
    move-exception v0

    .line 116
    move-object p1, v0

    .line 117
    sget-object p2, LMa/q;->r:LMa/q$a;

    .line 118
    .line 119
    invoke-static {p1}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    :goto_1
    invoke-static {p1}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    if-eqz p1, :cond_0

    .line 132
    .line 133
    sget-object p2, Lu9/g;->a:Lu9/g;

    .line 134
    .line 135
    const-string p3, "send error event"

    .line 136
    .line 137
    invoke-virtual {p2, p3, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 138
    .line 139
    .line 140
    :cond_0
    return-void
.end method

.method private static final r(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/h1;)V
    .locals 8

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-static {p6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lu9/f;->a:Lu9/f;

    .line 7
    .line 8
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 9
    .line 10
    invoke-interface {p6}, LM8/h1;->a()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 14
    move-object v2, p0

    .line 15
    move-object v3, p1

    .line 16
    move-object v4, p2

    .line 17
    move-object v5, p3

    .line 18
    move-object v6, p4

    .line 19
    :try_start_1
    invoke-virtual/range {v1 .. v7}, Lu9/f;->h(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 20
    .line 21
    .line 22
    move-object p1, v2

    .line 23
    move-object p2, v3

    .line 24
    move-object p3, v4

    .line 25
    move-object p4, v5

    .line 26
    :try_start_2
    sget-object p0, LMa/D;->a:LMa/D;

    .line 27
    .line 28
    invoke-static {p0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 32
    goto :goto_2

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    :goto_0
    move-object p0, v0

    .line 35
    goto :goto_1

    .line 36
    :catchall_1
    move-exception v0

    .line 37
    move-object p1, v2

    .line 38
    move-object p2, v3

    .line 39
    move-object p3, v4

    .line 40
    move-object p4, v5

    .line 41
    goto :goto_0

    .line 42
    :catchall_2
    move-exception v0

    .line 43
    move-object p4, p3

    .line 44
    move-object p3, p2

    .line 45
    move-object p2, p1

    .line 46
    move-object p1, p0

    .line 47
    goto :goto_0

    .line 48
    :goto_1
    sget-object p6, LMa/q;->r:LMa/q$a;

    .line 49
    .line 50
    invoke-static {p0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-static {p0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    :goto_2
    invoke-static {p0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-eqz p0, :cond_0

    .line 63
    .line 64
    sget-object p6, Lu9/g;->a:Lu9/g;

    .line 65
    .line 66
    const-string v0, "buffer/send PURCHASE_UPDATED"

    .line 67
    .line 68
    invoke-virtual {p6, v0, p0}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    sget-object p6, LM8/T$t;->z:LM8/T$t$a;

    .line 72
    .line 73
    invoke-virtual {p6}, LM8/T$t$a;->a()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p6

    .line 77
    const-string v0, "code"

    .line 78
    .line 79
    invoke-static {v0, p6}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 80
    .line 81
    .line 82
    move-result-object p6

    .line 83
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    new-instance v0, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v1, "Failed to process purchase update: "

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    const-string v0, "message"

    .line 105
    .line 106
    invoke-static {v0, p0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    filled-new-array {p6, p0}, [Lkotlin/Pair;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-static {p0}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 115
    .line 116
    .line 117
    move-result-object p6

    .line 118
    sget-object p0, Lu9/f;->a:Lu9/f;

    .line 119
    .line 120
    :try_start_3
    invoke-virtual/range {p0 .. p6}, Lu9/f;->h(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;)V

    .line 121
    .line 122
    .line 123
    sget-object p0, LMa/D;->a:LMa/D;

    .line 124
    .line 125
    invoke-static {p0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 129
    goto :goto_3

    .line 130
    :catchall_3
    move-exception v0

    .line 131
    move-object p0, v0

    .line 132
    sget-object p1, LMa/q;->r:LMa/q$a;

    .line 133
    .line 134
    invoke-static {p0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-static {p0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    :goto_3
    invoke-static {p0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    if-eqz p0, :cond_0

    .line 147
    .line 148
    sget-object p1, Lu9/g;->a:Lu9/g;

    .line 149
    .line 150
    const-string p2, "send error event"

    .line 151
    .line 152
    invoke-virtual {p1, p2, p0}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 153
    .line 154
    .line 155
    :cond_0
    return-void
.end method

.method private static final s(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;LM8/T;)V
    .locals 16

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    const-string v1, "e"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v2, Lu9/f;->a:Lu9/f;

    .line 9
    .line 10
    invoke-virtual {v2, v0}, Lu9/f;->p(LM8/T;)Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v8

    .line 14
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 15
    .line 16
    move-object/from16 v3, p0

    .line 17
    .line 18
    move-object/from16 v4, p1

    .line 19
    .line 20
    move-object/from16 v5, p2

    .line 21
    .line 22
    move-object/from16 v6, p3

    .line 23
    .line 24
    move-object/from16 v7, p4

    .line 25
    .line 26
    invoke-virtual/range {v2 .. v8}, Lu9/f;->h(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, LMa/D;->a:LMa/D;

    .line 30
    .line 31
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 38
    .line 39
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :goto_0
    invoke-static {v0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v1, "code"

    .line 52
    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    sget-object v2, Lu9/g;->a:Lu9/g;

    .line 56
    .line 57
    const-string v3, "buffer/send PURCHASE_ERROR"

    .line 58
    .line 59
    invoke-virtual {v2, v3, v0}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    sget-object v2, LM8/T$C;->z:LM8/T$C$a;

    .line 63
    .line 64
    invoke-virtual {v2}, LM8/T$C$a;->a()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    new-instance v3, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v4, "Failed to emit purchase error: "

    .line 82
    .line 83
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const-string v3, "message"

    .line 94
    .line 95
    invoke-static {v3, v0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    filled-new-array {v2, v0}, [Lkotlin/Pair;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 104
    .line 105
    .line 106
    move-result-object v15

    .line 107
    sget-object v9, Lu9/f;->a:Lu9/f;

    .line 108
    .line 109
    move-object/from16 v10, p0

    .line 110
    .line 111
    move-object/from16 v11, p1

    .line 112
    .line 113
    move-object/from16 v12, p2

    .line 114
    .line 115
    move-object/from16 v13, p3

    .line 116
    .line 117
    move-object/from16 v14, p4

    .line 118
    .line 119
    :try_start_1
    invoke-virtual/range {v9 .. v15}, Lu9/f;->h(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;)V

    .line 120
    .line 121
    .line 122
    sget-object v0, LMa/D;->a:LMa/D;

    .line 123
    .line 124
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 128
    goto :goto_1

    .line 129
    :catchall_1
    move-exception v0

    .line 130
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 131
    .line 132
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    :goto_1
    invoke-static {v0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-eqz v0, :cond_0

    .line 145
    .line 146
    sget-object v2, Lu9/g;->a:Lu9/g;

    .line 147
    .line 148
    const-string v3, "send fallback error event"

    .line 149
    .line 150
    invoke-virtual {v2, v3, v0}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    :cond_0
    invoke-interface {v8, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    instance-of v1, v0, Ljava/lang/String;

    .line 158
    .line 159
    const/4 v2, 0x0

    .line 160
    if-eqz v1, :cond_1

    .line 161
    .line 162
    check-cast v0, Ljava/lang/String;

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_1
    move-object v0, v2

    .line 166
    :goto_2
    if-nez v0, :cond_2

    .line 167
    .line 168
    sget-object v0, LM8/T$t;->z:LM8/T$t$a;

    .line 169
    .line 170
    invoke-virtual {v0}, LM8/T$t$a;->a()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    :cond_2
    sget-object v1, Lu9/f;->a:Lu9/f;

    .line 175
    .line 176
    invoke-virtual {v1, v8}, Lu9/f;->o(Ljava/util/Map;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-virtual {v1, v0, v3, v2}, Lu9/f;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 181
    .line 182
    .line 183
    return-void
.end method

.method private static final t(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/O1;)V
    .locals 12

    .line 1
    const-string v0, "details"

    .line 2
    .line 3
    move-object/from16 v1, p6

    .line 4
    .line 5
    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lu9/f;->a:Lu9/f;

    .line 9
    .line 10
    invoke-virtual/range {p6 .. p6}, LM8/O1;->a()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    const-string v10, "Failed to process user choice billing"

    .line 15
    .line 16
    const-string v11, "USER_CHOICE_BILLING"

    .line 17
    .line 18
    const-string v9, "alternative-billing-not-available"

    .line 19
    .line 20
    move-object v2, p0

    .line 21
    move-object v3, p1

    .line 22
    move-object v4, p2

    .line 23
    move-object v5, p3

    .line 24
    move-object/from16 v6, p4

    .line 25
    .line 26
    move-object/from16 v8, p5

    .line 27
    .line 28
    invoke-direct/range {v1 .. v11}, Lu9/f;->n(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private static final u(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/r;)V
    .locals 12

    .line 1
    const-string v0, "details"

    .line 2
    .line 3
    move-object/from16 v1, p6

    .line 4
    .line 5
    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lu9/f;->a:Lu9/f;

    .line 9
    .line 10
    invoke-virtual/range {p6 .. p6}, LM8/r;->a()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    const-string v10, "Failed to process developer provided billing"

    .line 15
    .line 16
    const-string v11, "DEVELOPER_PROVIDED_BILLING"

    .line 17
    .line 18
    const-string v9, "developer-billing-error"

    .line 19
    .line 20
    move-object v2, p0

    .line 21
    move-object v3, p1

    .line 22
    move-object v4, p2

    .line 23
    move-object v5, p3

    .line 24
    move-object/from16 v6, p4

    .line 25
    .line 26
    move-object/from16 v8, p5

    .line 27
    .line 28
    invoke-direct/range {v1 .. v11}, Lu9/f;->n(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private static final v(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;LM8/h1;)V
    .locals 12

    .line 1
    const-string v0, "purchase"

    .line 2
    .line 3
    move-object/from16 v1, p6

    .line 4
    .line 5
    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lu9/f;->a:Lu9/f;

    .line 9
    .line 10
    invoke-interface/range {p6 .. p6}, LM8/h1;->a()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    const-string v10, "Failed to process subscription billing issue"

    .line 15
    .line 16
    const-string v11, "SUBSCRIPTION_BILLING_ISSUE"

    .line 17
    .line 18
    const-string v9, "subscription-billing-issue-error"

    .line 19
    .line 20
    move-object v2, p0

    .line 21
    move-object v3, p1

    .line 22
    move-object v4, p2

    .line 23
    move-object v5, p3

    .line 24
    move-object/from16 v6, p4

    .line 25
    .line 26
    move-object/from16 v8, p5

    .line 27
    .line 28
    invoke-direct/range {v1 .. v11}, Lu9/f;->n(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final f(LL9/s;)V
    .locals 2

    .line 1
    const-string v0, "promise"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lu9/n;->a:Lu9/n;

    .line 7
    .line 8
    const-string v1, "PROMISE_BUY_ITEM"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Lu9/n;->c(Ljava/lang/String;LL9/s;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final g(LM8/i0;Lu9/f$a;)V
    .locals 1

    .line 1
    const-string v0, "openIap"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p2}, Lu9/f$a;->c()Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, LM8/i0;->h(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lu9/f$a;->b()Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, LM8/i0;->a(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Lu9/f$a;->e()Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, LM8/i0;->G1(Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Lu9/f$a;->a()Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v0}, LM8/i0;->E1(Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2}, Lu9/f$a;->d()Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p1, p2}, LM8/i0;->F1(Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final h(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/util/Map;)V
    .locals 6

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "connectionReady"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "pendingEvents"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "name"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "payload"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    if-eqz p3, :cond_0

    .line 36
    .line 37
    new-instance v3, Lu9/f$c;

    .line 38
    .line 39
    const/4 p3, 0x0

    .line 40
    invoke-direct {v3, p1, p5, p6, p3}, Lu9/f$c;-><init>(LW9/c;Ljava/lang/String;Ljava/util/Map;LQa/e;)V

    .line 41
    .line 42
    .line 43
    const/4 v4, 0x3

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v1, 0x0

    .line 46
    const/4 v2, 0x0

    .line 47
    move-object v0, p2

    .line 48
    invoke-static/range {v0 .. v5}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    invoke-virtual {p4}, Ljava/util/concurrent/ConcurrentLinkedQueue;->size()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    const/16 p2, 0xc8

    .line 57
    .line 58
    if-lt p1, p2, :cond_1

    .line 59
    .line 60
    invoke-virtual {p4}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    sget-object p1, Lu9/g;->a:Lu9/g;

    .line 64
    .line 65
    const-string p2, "pendingEvents overflow; dropping oldest"

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Lu9/g;->j(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    invoke-static {p5, p6}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p4, p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final i(Ljava/lang/String;)LM8/a1;
    .locals 14

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, Lvc/q;->f1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 14
    .line 15
    const-string v1, "US"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string p1, "toLowerCase(...)"

    .line 25
    .line 26
    invoke-static {v2, p1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    const/4 v6, 0x4

    .line 32
    const/4 v7, 0x0

    .line 33
    const-string v3, "-"

    .line 34
    .line 35
    const-string v4, ""

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-static/range {v2 .. v7}, Lvc/q;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v8

    .line 42
    if-eqz v8, :cond_0

    .line 43
    .line 44
    const/4 v12, 0x4

    .line 45
    const/4 v13, 0x0

    .line 46
    const-string v9, "_"

    .line 47
    .line 48
    const-string v10, ""

    .line 49
    .line 50
    const/4 v11, 0x0

    .line 51
    invoke-static/range {v8 .. v13}, Lvc/q;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 p1, 0x0

    .line 57
    :goto_0
    const-string v0, "subs"

    .line 58
    .line 59
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    sget-object p1, LM8/a1;->t:LM8/a1;

    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_1
    const-string v0, "all"

    .line 69
    .line 70
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_2

    .line 75
    .line 76
    sget-object p1, LM8/a1;->u:LM8/a1;

    .line 77
    .line 78
    return-object p1

    .line 79
    :cond_2
    sget-object p1, LM8/a1;->s:LM8/a1;

    .line 80
    .line 81
    return-object p1
.end method

.method public final j(Ljava/util/Map;)Lu9/f$b;
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "params"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "request"

    .line 9
    .line 10
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    instance-of v3, v2, Ljava/util/Map;

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    check-cast v2, Ljava/util/Map;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x0

    .line 22
    :goto_0
    if-eqz v2, :cond_8

    .line 23
    .line 24
    const-string v3, "google"

    .line 25
    .line 26
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    instance-of v5, v3, Ljava/util/Map;

    .line 31
    .line 32
    if-eqz v5, :cond_1

    .line 33
    .line 34
    check-cast v3, Ljava/util/Map;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v3, 0x0

    .line 38
    :goto_1
    if-nez v3, :cond_3

    .line 39
    .line 40
    const-string v3, "android"

    .line 41
    .line 42
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    instance-of v3, v2, Ljava/util/Map;

    .line 47
    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    move-object v3, v2

    .line 51
    check-cast v3, Ljava/util/Map;

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/4 v3, 0x0

    .line 55
    :cond_3
    :goto_2
    if-eqz v3, :cond_8

    .line 56
    .line 57
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 58
    .line 59
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :cond_4
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_5

    .line 75
    .line 76
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    check-cast v5, Ljava/util/Map$Entry;

    .line 81
    .line 82
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    check-cast v6, Ljava/lang/String;

    .line 87
    .line 88
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    invoke-static {v6, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    if-nez v7, :cond_4

    .line 97
    .line 98
    invoke-interface {v2, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_5
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    :cond_6
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_7

    .line 115
    .line 116
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    check-cast v1, Ljava/util/Map$Entry;

    .line 121
    .line 122
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    instance-of v5, v3, Ljava/lang/String;

    .line 131
    .line 132
    if-eqz v5, :cond_6

    .line 133
    .line 134
    invoke-interface {v2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_7
    move-object v0, v2

    .line 139
    :cond_8
    const-string v1, "type"

    .line 140
    .line 141
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    instance-of v2, v1, Ljava/lang/String;

    .line 146
    .line 147
    if-eqz v2, :cond_9

    .line 148
    .line 149
    check-cast v1, Ljava/lang/String;

    .line 150
    .line 151
    move-object v6, v1

    .line 152
    goto :goto_5

    .line 153
    :cond_9
    const/4 v6, 0x0

    .line 154
    :goto_5
    const-string v1, "skus"

    .line 155
    .line 156
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    instance-of v2, v1, Ljava/util/List;

    .line 161
    .line 162
    if-eqz v2, :cond_a

    .line 163
    .line 164
    check-cast v1, Ljava/util/List;

    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_a
    const/4 v1, 0x0

    .line 168
    :goto_6
    if-eqz v1, :cond_d

    .line 169
    .line 170
    new-instance v2, Ljava/util/ArrayList;

    .line 171
    .line 172
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 173
    .line 174
    .line 175
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    :cond_b
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    if-eqz v3, :cond_c

    .line 184
    .line 185
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    instance-of v5, v3, Ljava/lang/String;

    .line 190
    .line 191
    if-eqz v5, :cond_b

    .line 192
    .line 193
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    goto :goto_7

    .line 197
    :cond_c
    :goto_8
    move-object v7, v2

    .line 198
    goto :goto_b

    .line 199
    :cond_d
    const-string v1, "skuArr"

    .line 200
    .line 201
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    instance-of v2, v1, Ljava/util/List;

    .line 206
    .line 207
    if-eqz v2, :cond_e

    .line 208
    .line 209
    check-cast v1, Ljava/util/List;

    .line 210
    .line 211
    goto :goto_9

    .line 212
    :cond_e
    const/4 v1, 0x0

    .line 213
    :goto_9
    if-eqz v1, :cond_10

    .line 214
    .line 215
    new-instance v2, Ljava/util/ArrayList;

    .line 216
    .line 217
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    :cond_f
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    if-eqz v3, :cond_c

    .line 229
    .line 230
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    instance-of v5, v3, Ljava/lang/String;

    .line 235
    .line 236
    if-eqz v5, :cond_f

    .line 237
    .line 238
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    goto :goto_a

    .line 242
    :cond_10
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    goto :goto_8

    .line 247
    :goto_b
    const-string v1, "obfuscatedAccountId"

    .line 248
    .line 249
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    instance-of v2, v1, Ljava/lang/String;

    .line 254
    .line 255
    if-eqz v2, :cond_11

    .line 256
    .line 257
    check-cast v1, Ljava/lang/String;

    .line 258
    .line 259
    move-object v8, v1

    .line 260
    goto :goto_c

    .line 261
    :cond_11
    const/4 v8, 0x0

    .line 262
    :goto_c
    const-string v1, "obfuscatedProfileId"

    .line 263
    .line 264
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    instance-of v2, v1, Ljava/lang/String;

    .line 269
    .line 270
    if-eqz v2, :cond_12

    .line 271
    .line 272
    check-cast v1, Ljava/lang/String;

    .line 273
    .line 274
    move-object v9, v1

    .line 275
    goto :goto_d

    .line 276
    :cond_12
    const/4 v9, 0x0

    .line 277
    :goto_d
    const-string v1, "isOfferPersonalized"

    .line 278
    .line 279
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    instance-of v2, v1, Ljava/lang/Boolean;

    .line 284
    .line 285
    if-eqz v2, :cond_13

    .line 286
    .line 287
    check-cast v1, Ljava/lang/Boolean;

    .line 288
    .line 289
    goto :goto_e

    .line 290
    :cond_13
    const/4 v1, 0x0

    .line 291
    :goto_e
    if-eqz v1, :cond_14

    .line 292
    .line 293
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    :goto_f
    move v10, v1

    .line 298
    goto :goto_10

    .line 299
    :cond_14
    const/4 v1, 0x0

    .line 300
    goto :goto_f

    .line 301
    :goto_10
    const-string v1, "offerTokenArr"

    .line 302
    .line 303
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    instance-of v2, v1, Ljava/util/List;

    .line 308
    .line 309
    if-eqz v2, :cond_15

    .line 310
    .line 311
    check-cast v1, Ljava/util/List;

    .line 312
    .line 313
    goto :goto_11

    .line 314
    :cond_15
    const/4 v1, 0x0

    .line 315
    :goto_11
    if-eqz v1, :cond_18

    .line 316
    .line 317
    new-instance v2, Ljava/util/ArrayList;

    .line 318
    .line 319
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 320
    .line 321
    .line 322
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    :cond_16
    :goto_12
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 327
    .line 328
    .line 329
    move-result v3

    .line 330
    if-eqz v3, :cond_17

    .line 331
    .line 332
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v3

    .line 336
    instance-of v5, v3, Ljava/lang/String;

    .line 337
    .line 338
    if-eqz v5, :cond_16

    .line 339
    .line 340
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    goto :goto_12

    .line 344
    :cond_17
    :goto_13
    move-object v12, v2

    .line 345
    goto :goto_14

    .line 346
    :cond_18
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    goto :goto_13

    .line 351
    :goto_14
    const-string v1, "subscriptionOffers"

    .line 352
    .line 353
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    instance-of v2, v1, Ljava/util/List;

    .line 358
    .line 359
    if-eqz v2, :cond_19

    .line 360
    .line 361
    check-cast v1, Ljava/util/List;

    .line 362
    .line 363
    goto :goto_15

    .line 364
    :cond_19
    const/4 v1, 0x0

    .line 365
    :goto_15
    const-string v2, "offerToken"

    .line 366
    .line 367
    if-eqz v1, :cond_23

    .line 368
    .line 369
    new-instance v3, Ljava/util/ArrayList;

    .line 370
    .line 371
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 372
    .line 373
    .line 374
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    :cond_1a
    :goto_16
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 379
    .line 380
    .line 381
    move-result v5

    .line 382
    if-eqz v5, :cond_22

    .line 383
    .line 384
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v5

    .line 388
    instance-of v11, v5, Ljava/util/Map;

    .line 389
    .line 390
    if-eqz v11, :cond_1b

    .line 391
    .line 392
    check-cast v5, Ljava/util/Map;

    .line 393
    .line 394
    goto :goto_17

    .line 395
    :cond_1b
    const/4 v5, 0x0

    .line 396
    :goto_17
    if-nez v5, :cond_1d

    .line 397
    .line 398
    :cond_1c
    :goto_18
    const/4 v13, 0x0

    .line 399
    goto :goto_1b

    .line 400
    :cond_1d
    const-string v11, "sku"

    .line 401
    .line 402
    invoke-interface {v5, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v11

    .line 406
    instance-of v13, v11, Ljava/lang/String;

    .line 407
    .line 408
    if-eqz v13, :cond_1e

    .line 409
    .line 410
    check-cast v11, Ljava/lang/String;

    .line 411
    .line 412
    goto :goto_19

    .line 413
    :cond_1e
    const/4 v11, 0x0

    .line 414
    :goto_19
    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v5

    .line 418
    instance-of v13, v5, Ljava/lang/String;

    .line 419
    .line 420
    if-eqz v13, :cond_1f

    .line 421
    .line 422
    check-cast v5, Ljava/lang/String;

    .line 423
    .line 424
    goto :goto_1a

    .line 425
    :cond_1f
    const/4 v5, 0x0

    .line 426
    :goto_1a
    if-eqz v11, :cond_1c

    .line 427
    .line 428
    invoke-interface {v11}, Ljava/lang/CharSequence;->length()I

    .line 429
    .line 430
    .line 431
    move-result v13

    .line 432
    if-nez v13, :cond_20

    .line 433
    .line 434
    goto :goto_18

    .line 435
    :cond_20
    if-eqz v5, :cond_1c

    .line 436
    .line 437
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 438
    .line 439
    .line 440
    move-result v13

    .line 441
    if-nez v13, :cond_21

    .line 442
    .line 443
    goto :goto_18

    .line 444
    :cond_21
    new-instance v13, LM8/e;

    .line 445
    .line 446
    invoke-direct {v13, v5, v11}, LM8/e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    :goto_1b
    if-eqz v13, :cond_1a

    .line 450
    .line 451
    invoke-interface {v3, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    goto :goto_16

    .line 455
    :cond_22
    :goto_1c
    move-object v13, v3

    .line 456
    goto :goto_1d

    .line 457
    :cond_23
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 458
    .line 459
    .line 460
    move-result-object v3

    .line 461
    goto :goto_1c

    .line 462
    :goto_1d
    const-string v1, "purchaseToken"

    .line 463
    .line 464
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v1

    .line 468
    instance-of v3, v1, Ljava/lang/String;

    .line 469
    .line 470
    if-eqz v3, :cond_24

    .line 471
    .line 472
    check-cast v1, Ljava/lang/String;

    .line 473
    .line 474
    move-object/from16 v16, v1

    .line 475
    .line 476
    goto :goto_1e

    .line 477
    :cond_24
    const/16 v16, 0x0

    .line 478
    .line 479
    :goto_1e
    const-string v1, "originalExternalTransactionId"

    .line 480
    .line 481
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    instance-of v3, v1, Ljava/lang/String;

    .line 486
    .line 487
    if-eqz v3, :cond_25

    .line 488
    .line 489
    check-cast v1, Ljava/lang/String;

    .line 490
    .line 491
    move-object v15, v1

    .line 492
    goto :goto_1f

    .line 493
    :cond_25
    const/4 v15, 0x0

    .line 494
    :goto_1f
    const-string v1, "replacementMode"

    .line 495
    .line 496
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    instance-of v5, v3, Ljava/lang/Number;

    .line 501
    .line 502
    if-eqz v5, :cond_26

    .line 503
    .line 504
    check-cast v3, Ljava/lang/Number;

    .line 505
    .line 506
    move-object/from16 v17, v3

    .line 507
    .line 508
    goto :goto_20

    .line 509
    :cond_26
    const/16 v17, 0x0

    .line 510
    .line 511
    :goto_20
    const-string v3, "developerBillingOption"

    .line 512
    .line 513
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v3

    .line 517
    instance-of v5, v3, Ljava/util/Map;

    .line 518
    .line 519
    if-eqz v5, :cond_27

    .line 520
    .line 521
    check-cast v3, Ljava/util/Map;

    .line 522
    .line 523
    goto :goto_21

    .line 524
    :cond_27
    const/4 v3, 0x0

    .line 525
    :goto_21
    if-eqz v3, :cond_2c

    .line 526
    .line 527
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 528
    .line 529
    .line 530
    move-result-object v3

    .line 531
    check-cast v3, Ljava/lang/Iterable;

    .line 532
    .line 533
    new-instance v5, Ljava/util/ArrayList;

    .line 534
    .line 535
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 536
    .line 537
    .line 538
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 539
    .line 540
    .line 541
    move-result-object v3

    .line 542
    :cond_28
    :goto_22
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 543
    .line 544
    .line 545
    move-result v11

    .line 546
    if-eqz v11, :cond_2b

    .line 547
    .line 548
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v11

    .line 552
    check-cast v11, Ljava/util/Map$Entry;

    .line 553
    .line 554
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v14

    .line 558
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v11

    .line 562
    instance-of v4, v14, Ljava/lang/String;

    .line 563
    .line 564
    if-eqz v4, :cond_29

    .line 565
    .line 566
    check-cast v14, Ljava/lang/String;

    .line 567
    .line 568
    goto :goto_23

    .line 569
    :cond_29
    const/4 v14, 0x0

    .line 570
    :goto_23
    if-eqz v14, :cond_2a

    .line 571
    .line 572
    invoke-static {v14, v11}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 573
    .line 574
    .line 575
    move-result-object v4

    .line 576
    goto :goto_24

    .line 577
    :cond_2a
    const/4 v4, 0x0

    .line 578
    :goto_24
    if-eqz v4, :cond_28

    .line 579
    .line 580
    invoke-interface {v5, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 581
    .line 582
    .line 583
    goto :goto_22

    .line 584
    :cond_2b
    invoke-static {v5}, LNa/O;->r(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 585
    .line 586
    .line 587
    move-result-object v3

    .line 588
    sget-object v4, LM8/p;->e:LM8/p$a;

    .line 589
    .line 590
    invoke-virtual {v4, v3}, LM8/p$a;->a(Ljava/util/Map;)LM8/p;

    .line 591
    .line 592
    .line 593
    move-result-object v3

    .line 594
    move-object v14, v3

    .line 595
    goto :goto_25

    .line 596
    :cond_2c
    const/4 v14, 0x0

    .line 597
    :goto_25
    const-string v3, "subscriptionProductReplacementParams"

    .line 598
    .line 599
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v3

    .line 603
    instance-of v4, v3, Ljava/util/Map;

    .line 604
    .line 605
    if-eqz v4, :cond_2d

    .line 606
    .line 607
    check-cast v3, Ljava/util/Map;

    .line 608
    .line 609
    goto :goto_26

    .line 610
    :cond_2d
    const/4 v3, 0x0

    .line 611
    :goto_26
    if-eqz v3, :cond_32

    .line 612
    .line 613
    const-string v4, "oldProductId"

    .line 614
    .line 615
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 616
    .line 617
    .line 618
    move-result-object v4

    .line 619
    instance-of v5, v4, Ljava/lang/String;

    .line 620
    .line 621
    if-eqz v5, :cond_2e

    .line 622
    .line 623
    check-cast v4, Ljava/lang/String;

    .line 624
    .line 625
    goto :goto_27

    .line 626
    :cond_2e
    const/4 v4, 0x0

    .line 627
    :goto_27
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    move-result-object v1

    .line 631
    instance-of v3, v1, Ljava/lang/String;

    .line 632
    .line 633
    if-eqz v3, :cond_2f

    .line 634
    .line 635
    check-cast v1, Ljava/lang/String;

    .line 636
    .line 637
    goto :goto_28

    .line 638
    :cond_2f
    const/4 v1, 0x0

    .line 639
    :goto_28
    if-eqz v4, :cond_32

    .line 640
    .line 641
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 642
    .line 643
    .line 644
    move-result v3

    .line 645
    if-nez v3, :cond_30

    .line 646
    .line 647
    goto :goto_29

    .line 648
    :cond_30
    if-eqz v1, :cond_32

    .line 649
    .line 650
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 651
    .line 652
    .line 653
    move-result v3

    .line 654
    if-nez v3, :cond_31

    .line 655
    .line 656
    goto :goto_29

    .line 657
    :cond_31
    new-instance v3, LM8/L1;

    .line 658
    .line 659
    sget-object v5, Lu9/f;->a:Lu9/f;

    .line 660
    .line 661
    invoke-virtual {v5, v1}, Lu9/f;->k(Ljava/lang/String;)LM8/M1;

    .line 662
    .line 663
    .line 664
    move-result-object v1

    .line 665
    invoke-direct {v3, v4, v1}, LM8/L1;-><init>(Ljava/lang/String;LM8/M1;)V

    .line 666
    .line 667
    .line 668
    goto :goto_2a

    .line 669
    :cond_32
    :goto_29
    const/4 v3, 0x0

    .line 670
    :goto_2a
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    instance-of v1, v0, Ljava/lang/String;

    .line 675
    .line 676
    if-eqz v1, :cond_33

    .line 677
    .line 678
    move-object v4, v0

    .line 679
    check-cast v4, Ljava/lang/String;

    .line 680
    .line 681
    move-object v11, v4

    .line 682
    goto :goto_2b

    .line 683
    :cond_33
    const/4 v11, 0x0

    .line 684
    :goto_2b
    new-instance v5, Lu9/f$b;

    .line 685
    .line 686
    move-object/from16 v18, v3

    .line 687
    .line 688
    invoke-direct/range {v5 .. v18}, Lu9/f$b;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;LM8/p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;LM8/L1;)V

    .line 689
    .line 690
    .line 691
    return-object v5
.end method

.method public final k(Ljava/lang/String;)LM8/M1;
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sparse-switch v0, :sswitch_data_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :sswitch_0
    const-string v0, "charge-full-price"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object p1, LM8/M1;->v:LM8/M1;

    .line 24
    .line 25
    return-object p1

    .line 26
    :sswitch_1
    const-string v0, "with-time-proration"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_4

    .line 33
    .line 34
    sget-object p1, LM8/M1;->t:LM8/M1;

    .line 35
    .line 36
    return-object p1

    .line 37
    :sswitch_2
    const-string v0, "deferred"

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    sget-object p1, LM8/M1;->x:LM8/M1;

    .line 47
    .line 48
    return-object p1

    .line 49
    :sswitch_3
    const-string v0, "charge-prorated-price"

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    sget-object p1, LM8/M1;->u:LM8/M1;

    .line 59
    .line 60
    return-object p1

    .line 61
    :sswitch_4
    const-string v0, "keep-existing"

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-nez p1, :cond_3

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    sget-object p1, LM8/M1;->y:LM8/M1;

    .line 71
    .line 72
    return-object p1

    .line 73
    :sswitch_5
    const-string v0, "without-proration"

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_5

    .line 80
    .line 81
    :cond_4
    :goto_0
    sget-object p1, LM8/M1;->s:LM8/M1;

    .line 82
    .line 83
    return-object p1

    .line 84
    :cond_5
    sget-object p1, LM8/M1;->w:LM8/M1;

    .line 85
    .line 86
    return-object p1

    .line 87
    :sswitch_data_0
    .sparse-switch
        -0x53058815 -> :sswitch_5
        -0x16484d2d -> :sswitch_4
        0x10e77d2c -> :sswitch_3
        0x269e07df -> :sswitch_2
        0x2ff95f97 -> :sswitch_1
        0x31aed144 -> :sswitch_0
    .end sparse-switch
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 2

    .line 1
    const-string v0, "code"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lu9/n;->a:Lu9/n;

    .line 7
    .line 8
    const-string v1, "PROMISE_BUY_ITEM"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1, p2, p3}, Lu9/n;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final m(Ljava/util/List;)V
    .locals 2

    .line 1
    const-string v0, "purchases"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lu9/n;->a:Lu9/n;

    .line 7
    .line 8
    const-string v1, "PROMISE_BUY_ITEM"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Lu9/n;->h(Ljava/lang/String;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final o(Ljava/util/Map;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "payload"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "OPENIAP_ERROR_JSON:"

    .line 17
    .line 18
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final p(LM8/T;)Ljava/util/Map;
    .locals 2

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LM8/T;->h()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v1, p1, LM8/T$A;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast p1, LM8/T$A;

    .line 15
    .line 16
    invoke-virtual {p1}, LM8/T$A;->l()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v1, "productId"

    .line 21
    .line 22
    invoke-static {v1, p1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, LNa/O;->f(Lkotlin/Pair;)Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {}, LNa/O;->i()Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    :goto_0
    invoke-static {v0, p1}, LNa/O;->o(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public final q(LM8/i0;LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lu9/f$a;
    .locals 12

    .line 1
    const-string v0, "openIap"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "module"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "scope"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "connectionReady"

    .line 17
    .line 18
    move-object/from16 v4, p4

    .line 19
    .line 20
    invoke-static {v4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "pendingEvents"

    .line 24
    .line 25
    move-object/from16 v5, p5

    .line 26
    .line 27
    invoke-static {v5, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "eventPurchaseUpdated"

    .line 31
    .line 32
    move-object/from16 v6, p6

    .line 33
    .line 34
    invoke-static {v6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v0, "eventPurchaseError"

    .line 38
    .line 39
    move-object/from16 v7, p7

    .line 40
    .line 41
    invoke-static {v7, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v0, "eventUserChoiceBilling"

    .line 45
    .line 46
    move-object/from16 v8, p8

    .line 47
    .line 48
    invoke-static {v8, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "eventDeveloperProvidedBilling"

    .line 52
    .line 53
    move-object/from16 v9, p9

    .line 54
    .line 55
    invoke-static {v9, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v0, "eventSubscriptionBillingIssue"

    .line 59
    .line 60
    move-object/from16 v10, p10

    .line 61
    .line 62
    invoke-static {v10, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance v1, Lu9/a;

    .line 66
    .line 67
    move-object v2, p2

    .line 68
    move-object v3, p3

    .line 69
    invoke-direct/range {v1 .. v7}, Lu9/a;-><init>(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    move-object v0, v1

    .line 73
    invoke-virtual {p1, v0}, LM8/i0;->e(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V

    .line 74
    .line 75
    .line 76
    new-instance v1, Lu9/b;

    .line 77
    .line 78
    move-object/from16 v6, p7

    .line 79
    .line 80
    invoke-direct/range {v1 .. v6}, Lu9/b;-><init>(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    move-object v11, v1

    .line 84
    invoke-virtual {p1, v11}, LM8/i0;->c(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V

    .line 85
    .line 86
    .line 87
    new-instance v1, Lu9/c;

    .line 88
    .line 89
    move-object v6, v8

    .line 90
    invoke-direct/range {v1 .. v7}, Lu9/c;-><init>(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    move-object v8, v1

    .line 94
    invoke-virtual {p1, v8}, LM8/i0;->y0(Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;)V

    .line 95
    .line 96
    .line 97
    new-instance v1, Lu9/d;

    .line 98
    .line 99
    move-object v6, v9

    .line 100
    invoke-direct/range {v1 .. v7}, Lu9/d;-><init>(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    move-object v9, v1

    .line 104
    invoke-virtual {p1, v9}, LM8/i0;->w0(Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;)V

    .line 105
    .line 106
    .line 107
    new-instance v1, Lu9/e;

    .line 108
    .line 109
    move-object v6, v10

    .line 110
    invoke-direct/range {v1 .. v7}, Lu9/e;-><init>(LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v1}, LM8/i0;->x0(Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;)V

    .line 114
    .line 115
    .line 116
    new-instance p1, Lu9/f$a;

    .line 117
    .line 118
    move-object p2, v0

    .line 119
    move-object/from16 p6, v1

    .line 120
    .line 121
    move-object/from16 p4, v8

    .line 122
    .line 123
    move-object/from16 p5, v9

    .line 124
    .line 125
    move-object p3, v11

    .line 126
    invoke-direct/range {p1 .. p6}, Lu9/f$a;-><init>(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;)V

    .line 127
    .line 128
    .line 129
    return-object p1
.end method
