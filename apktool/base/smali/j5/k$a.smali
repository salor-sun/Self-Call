.class public final Lj5/k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj5/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj5/k;-><init>(Lj5/q;Lr5/D;Lj5/p;Lh5/t;ILe4/d;Le4/d;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private final a:Lkotlin/Lazy;

.field private final b:Lkotlin/Lazy;

.field private final c:Lkotlin/Lazy;

.field private final d:Lkotlin/Lazy;

.field private final e:Lkotlin/Lazy;

.field private final f:Lkotlin/Lazy;


# direct methods
.method constructor <init>(Lj5/k;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/m;->q:LMa/m;

    .line 5
    .line 6
    new-instance v1, Lj5/e;

    .line 7
    .line 8
    invoke-direct {v1, p1}, Lj5/e;-><init>(Lj5/k;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iput-object v1, p0, Lj5/k$a;->a:Lkotlin/Lazy;

    .line 16
    .line 17
    new-instance v1, Lj5/f;

    .line 18
    .line 19
    invoke-direct {v1, p0, p1}, Lj5/f;-><init>(Lj5/k$a;Lj5/k;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0, v1}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iput-object v1, p0, Lj5/k$a;->b:Lkotlin/Lazy;

    .line 27
    .line 28
    new-instance v1, Lj5/g;

    .line 29
    .line 30
    invoke-direct {v1, p1}, Lj5/g;-><init>(Lj5/k;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p0, Lj5/k$a;->c:Lkotlin/Lazy;

    .line 38
    .line 39
    new-instance v1, Lj5/h;

    .line 40
    .line 41
    invoke-direct {v1, p0, p1}, Lj5/h;-><init>(Lj5/k$a;Lj5/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0, v1}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, p0, Lj5/k$a;->d:Lkotlin/Lazy;

    .line 49
    .line 50
    new-instance v1, Lj5/i;

    .line 51
    .line 52
    invoke-direct {v1, p1, p0}, Lj5/i;-><init>(Lj5/k;Lj5/k$a;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0, v1}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p0, Lj5/k$a;->e:Lkotlin/Lazy;

    .line 60
    .line 61
    new-instance v1, Lj5/j;

    .line 62
    .line 63
    invoke-direct {v1, p0, p1}, Lj5/j;-><init>(Lj5/k$a;Lj5/k;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0, v1}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Lj5/k$a;->f:Lkotlin/Lazy;

    .line 71
    .line 72
    return-void
.end method

.method public static synthetic d(Lj5/k;)Le4/k;
    .locals 0

    .line 1
    invoke-static {p0}, Lj5/k$a;->r(Lj5/k;)Le4/k;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic e(Lj5/k$a;Lj5/k;)Lh5/j;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj5/k$a;->q(Lj5/k$a;Lj5/k;)Lh5/j;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic f(Lj5/k$a;Lj5/k;)Lh5/j;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj5/k$a;->o(Lj5/k$a;Lj5/k;)Lh5/j;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic g(Lj5/k;)Le4/k;
    .locals 0

    .line 1
    invoke-static {p0}, Lj5/k$a;->p(Lj5/k;)Le4/k;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic h(Lj5/k$a;Lj5/k;)Lj4/g;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj5/k$a;->j(Lj5/k$a;Lj5/k;)Lj4/g;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic i(Lj5/k;Lj5/k$a;)Ljava/util/Map;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj5/k$a;->k(Lj5/k;Lj5/k$a;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method private static final j(Lj5/k$a;Lj5/k;)Lj4/g;
    .locals 10

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$1"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lj5/k$a;->l()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {v1}, LNa/O;->e(I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Ljava/lang/Iterable;

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/util/Map$Entry;

    .line 49
    .line 50
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    move-object v4, v1

    .line 59
    check-cast v4, Le4/k;

    .line 60
    .line 61
    new-instance v3, Lh5/j;

    .line 62
    .line 63
    invoke-static {p1}, Lj5/k;->h(Lj5/k;)Lr5/D;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {p1}, Lj5/k;->g(Lj5/k;)I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    invoke-virtual {v1, v5}, Lr5/D;->i(I)Lm4/i;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    const-string v1, "getPooledByteBufferFactory(...)"

    .line 76
    .line 77
    invoke-static {v5, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-static {p1}, Lj5/k;->h(Lj5/k;)Lr5/D;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Lr5/D;->j()Lm4/l;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    const-string v1, "getPooledByteStreams(...)"

    .line 89
    .line 90
    invoke-static {v6, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-static {p1}, Lj5/k;->c(Lj5/k;)Lj5/p;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-interface {v1}, Lj5/p;->f()Ljava/util/concurrent/Executor;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    const-string v1, "forLocalStorageRead(...)"

    .line 102
    .line 103
    invoke-static {v7, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-static {p1}, Lj5/k;->c(Lj5/k;)Lj5/p;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-interface {v1}, Lj5/p;->b()Ljava/util/concurrent/Executor;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    const-string v1, "forLocalStorageWrite(...)"

    .line 115
    .line 116
    invoke-static {v8, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-static {p1}, Lj5/k;->e(Lj5/k;)Lh5/t;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    invoke-direct/range {v3 .. v9}, Lh5/j;-><init>(Le4/k;Lm4/i;Lm4/l;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lh5/t;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_0
    invoke-static {v0}, Lj4/g;->c(Ljava/util/Map;)Lj4/g;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0
.end method

.method private static final k(Lj5/k;Lj5/k$a;)Ljava/util/Map;
    .locals 4

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$1"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lj5/k;->b(Lj5/k;)Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-static {v1}, LNa/O;->e(I)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/lang/Iterable;

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/util/Map$Entry;

    .line 51
    .line 52
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Le4/d;

    .line 61
    .line 62
    invoke-static {p0}, Lj5/k;->d(Lj5/k;)Lj5/q;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-interface {v3, v1}, Lj5/q;->a(Le4/d;)Le4/k;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    return-object v0

    .line 75
    :cond_1
    invoke-static {}, LNa/O;->i()Ljava/util/Map;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method

.method private static final o(Lj5/k$a;Lj5/k;)Lh5/j;
    .locals 8

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$1"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lh5/j;

    .line 12
    .line 13
    invoke-virtual {p0}, Lj5/k$a;->m()Le4/k;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {p1}, Lj5/k;->h(Lj5/k;)Lr5/D;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p1}, Lj5/k;->g(Lj5/k;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p0, v0}, Lr5/D;->i(I)Lm4/i;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const-string p0, "getPooledByteBufferFactory(...)"

    .line 30
    .line 31
    invoke-static {v3, p0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Lj5/k;->h(Lj5/k;)Lr5/D;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lr5/D;->j()Lm4/l;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const-string p0, "getPooledByteStreams(...)"

    .line 43
    .line 44
    invoke-static {v4, p0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1}, Lj5/k;->c(Lj5/k;)Lj5/p;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-interface {p0}, Lj5/p;->f()Ljava/util/concurrent/Executor;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    const-string p0, "forLocalStorageRead(...)"

    .line 56
    .line 57
    invoke-static {v5, p0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p1}, Lj5/k;->c(Lj5/k;)Lj5/p;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-interface {p0}, Lj5/p;->b()Ljava/util/concurrent/Executor;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    const-string p0, "forLocalStorageWrite(...)"

    .line 69
    .line 70
    invoke-static {v6, p0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p1}, Lj5/k;->e(Lj5/k;)Lh5/t;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    invoke-direct/range {v1 .. v7}, Lh5/j;-><init>(Le4/k;Lm4/i;Lm4/l;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lh5/t;)V

    .line 78
    .line 79
    .line 80
    return-object v1
.end method

.method private static final p(Lj5/k;)Le4/k;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lj5/k;->d(Lj5/k;)Lj5/q;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p0}, Lj5/k;->f(Lj5/k;)Le4/d;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {v0, p0}, Lj5/q;->a(Le4/d;)Le4/k;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method private static final q(Lj5/k$a;Lj5/k;)Lh5/j;
    .locals 8

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$1"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lh5/j;

    .line 12
    .line 13
    invoke-virtual {p0}, Lj5/k$a;->n()Le4/k;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {p1}, Lj5/k;->h(Lj5/k;)Lr5/D;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p1}, Lj5/k;->g(Lj5/k;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p0, v0}, Lr5/D;->i(I)Lm4/i;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const-string p0, "getPooledByteBufferFactory(...)"

    .line 30
    .line 31
    invoke-static {v3, p0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Lj5/k;->h(Lj5/k;)Lr5/D;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lr5/D;->j()Lm4/l;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const-string p0, "getPooledByteStreams(...)"

    .line 43
    .line 44
    invoke-static {v4, p0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1}, Lj5/k;->c(Lj5/k;)Lj5/p;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-interface {p0}, Lj5/p;->f()Ljava/util/concurrent/Executor;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    const-string p0, "forLocalStorageRead(...)"

    .line 56
    .line 57
    invoke-static {v5, p0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p1}, Lj5/k;->c(Lj5/k;)Lj5/p;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-interface {p0}, Lj5/p;->b()Ljava/util/concurrent/Executor;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    const-string p0, "forLocalStorageWrite(...)"

    .line 69
    .line 70
    invoke-static {v6, p0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p1}, Lj5/k;->e(Lj5/k;)Lh5/t;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    invoke-direct/range {v1 .. v7}, Lh5/j;-><init>(Le4/k;Lm4/i;Lm4/l;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lh5/t;)V

    .line 78
    .line 79
    .line 80
    return-object v1
.end method

.method private static final r(Lj5/k;)Le4/k;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lj5/k;->d(Lj5/k;)Lj5/q;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p0}, Lj5/k;->i(Lj5/k;)Le4/d;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {v0, p0}, Lj5/q;->a(Le4/d;)Le4/k;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method


# virtual methods
.method public a()Lh5/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/k$a;->d:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lh5/j;

    .line 8
    .line 9
    return-object v0
.end method

.method public b()Lh5/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/k$a;->b:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lh5/j;

    .line 8
    .line 9
    return-object v0
.end method

.method public c()Lj4/g;
    .locals 2

    .line 1
    iget-object v0, p0, Lj5/k$a;->f:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getValue(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lj4/g;

    .line 13
    .line 14
    return-object v0
.end method

.method public l()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/k$a;->e:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 8
    .line 9
    return-object v0
.end method

.method public m()Le4/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/k$a;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Le4/k;

    .line 8
    .line 9
    return-object v0
.end method

.method public n()Le4/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/k$a;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Le4/k;

    .line 8
    .line 9
    return-object v0
.end method
