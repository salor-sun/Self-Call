.class final LP8/e$d;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP8/e;->j(LM8/E1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP8/e$d$a;
    }
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:LM8/E1;

.field final synthetic x:Lkotlin/jvm/functions/Function1;

.field final synthetic y:Ljava/lang/String;


# direct methods
.method constructor <init>(LM8/E1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP8/e$d;->w:LM8/E1;

    .line 2
    .line 3
    iput-object p2, p0, LP8/e$d;->x:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iput-object p3, p0, LP8/e$d;->y:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private static final A(LM8/E1;)Ljava/util/Map;
    .locals 4

    .line 1
    invoke-virtual {p0}, LM8/E1;->a()LM8/B1;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p0}, LM8/B1;->c()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lvc/q;->f1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    if-nez v0, :cond_1

    .line 24
    .line 25
    const-string v0, ""

    .line 26
    .line 27
    :cond_1
    invoke-virtual {p0}, LM8/B1;->a()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, Lvc/q;->f1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v0}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_3

    .line 44
    .line 45
    invoke-static {v1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_3

    .line 50
    .line 51
    sget-object v2, LM8/G;->w:LM8/G;

    .line 52
    .line 53
    invoke-virtual {v2}, LM8/G;->f()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const-string v3, "store"

    .line 58
    .line 59
    invoke-static {v3, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const-string v3, "userId"

    .line 64
    .line 65
    invoke-static {v3, v0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v3, "receiptId"

    .line 70
    .line 71
    invoke-static {v3, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    filled-new-array {v2, v0, v1}, [Lkotlin/Pair;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-static {v0}, LNa/O;->m([Lkotlin/Pair;)Ljava/util/Map;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p0}, LM8/B1;->b()Ljava/lang/Boolean;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    if-eqz p0, :cond_2

    .line 88
    .line 89
    const-string v1, "sandbox"

    .line 90
    .line 91
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    :cond_2
    return-object v0

    .line 95
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 96
    .line 97
    const-string v0, "IAPKit Amazon verification requires userId and receiptId"

    .line 98
    .line 99
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p0

    .line 103
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 104
    .line 105
    const-string v0, "IAPKit Amazon verification requires amazon options"

    .line 106
    .line 107
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p0
.end method

.method private static final C(LM8/E1;)Ljava/util/Map;
    .locals 2

    .line 1
    invoke-virtual {p0}, LM8/E1;->e()LM8/D1;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LM8/D1;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    sget-object v0, LM8/G;->u:LM8/G;

    .line 18
    .line 19
    invoke-virtual {v0}, LM8/G;->f()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "store"

    .line 24
    .line 25
    invoke-static {v1, v0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "purchaseToken"

    .line 30
    .line 31
    invoke-virtual {p0}, LM8/D1;->a()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {v1, p0}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    filled-new-array {v0, p0}, [Lkotlin/Pair;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, LNa/O;->m([Lkotlin/Pair;)Ljava/util/Map;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    const-string v0, "IAPKit Google verification requires purchaseToken"

    .line 51
    .line 52
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 57
    .line 58
    const-string v0, "IAPKit Google verification requires google options"

    .line 59
    .line 60
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0
.end method

.method private static final D(Ljava/util/Map;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "errors"

    .line 2
    .line 3
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Ljava/util/List;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Ljava/util/List;

    .line 12
    .line 13
    invoke-static {v0}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    instance-of v1, v0, Ljava/util/Map;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    check-cast v0, Ljava/util/Map;

    .line 22
    .line 23
    invoke-static {v0}, LP8/e$d;->D(Ljava/util/Map;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    const-string v0, "details"

    .line 29
    .line 30
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    instance-of v1, v0, Ljava/util/Map;

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    check-cast v0, Ljava/util/Map;

    .line 39
    .line 40
    const-string v1, "originalError"

    .line 41
    .line 42
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    instance-of v1, v0, Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    check-cast v0, Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v0}, LP8/e$d;->E(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :cond_1
    const-string v0, "message"

    .line 58
    .line 59
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    instance-of v1, v0, Ljava/lang/String;

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    if-eqz v1, :cond_2

    .line 67
    .line 68
    check-cast v0, Ljava/lang/String;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    move-object v0, v2

    .line 72
    :goto_0
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-static {v0}, LP8/e$d;->E(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_3
    const-string v0, "error"

    .line 80
    .line 81
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    instance-of v0, p0, Ljava/lang/String;

    .line 86
    .line 87
    if-eqz v0, :cond_4

    .line 88
    .line 89
    check-cast p0, Ljava/lang/String;

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_4
    move-object p0, v2

    .line 93
    :goto_1
    if-eqz p0, :cond_5

    .line 94
    .line 95
    invoke-static {p0}, LP8/e$d;->E(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    :cond_5
    return-object v2
.end method

.method private static final E(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, LP8/e;->b()Lk8/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Ljava/util/Map;

    .line 6
    .line 7
    invoke-virtual {v0, p0, v1}, Lk8/d;->h(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Ljava/util/Map;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    check-cast v0, Ljava/util/Map;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-static {v0}, LP8/e$d;->D(Ljava/util/Map;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    return-object v0

    .line 29
    :catch_0
    :cond_2
    :goto_1
    return-object p0
.end method

.method private static final F()LM8/T$u;
    .locals 2

    .line 1
    new-instance v0, LM8/T$u;

    .line 2
    .line 3
    const-string v1, "IAPKit returned malformed response"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LM8/T$u;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method private static final G(Ljava/lang/reflect/Type;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, LP8/e;->b()Lk8/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p0}, Lk8/d;->i(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/util/Map;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-static {}, LP8/e$d;->F()LM8/T$u;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    throw p0
    :try_end_0
    .catch Lk8/l; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    :catch_0
    move-exception p0

    .line 20
    sget-object p2, LM8/V;->a:LM8/V;

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v1, "Failed to parse IAPKit verification response: "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p2, p0, p1}, LM8/V;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance p0, LM8/T$u;

    .line 47
    .line 48
    const-string p1, "Failed to parse response"

    .line 49
    .line 50
    invoke-direct {p0, p1}, LM8/T$u;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0
.end method

.method private static final J(LM8/G;Lxc/N;Ljava/util/Map;)LM8/F1;
    .locals 9

    .line 1
    const-string p1, "errors"

    .line 2
    .line 3
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    instance-of v0, p1, Ljava/util/List;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    check-cast p1, Ljava/util/Collection;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    invoke-static {p2}, LP8/e$d;->D(Ljava/util/Map;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    const-string p0, "IAPKit verification failed"

    .line 26
    .line 27
    :cond_0
    new-instance p1, LM8/T$u;

    .line 28
    .line 29
    invoke-direct {p1, p0}, LM8/T$u;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    const-string p1, "isValid"

    .line 34
    .line 35
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    instance-of v0, p1, Ljava/lang/Boolean;

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    check-cast p1, Ljava/lang/Boolean;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    move-object p1, v1

    .line 48
    :goto_0
    if-eqz p1, :cond_a

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    const-string v0, "state"

    .line 55
    .line 56
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    instance-of v2, v0, Ljava/lang/String;

    .line 61
    .line 62
    if-eqz v2, :cond_3

    .line 63
    .line 64
    check-cast v0, Ljava/lang/String;

    .line 65
    .line 66
    move-object v2, v0

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    move-object v2, v1

    .line 69
    :goto_1
    if-eqz v2, :cond_9

    .line 70
    .line 71
    const-string v0, "store"

    .line 72
    .line 73
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    instance-of v0, p2, Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    check-cast p2, Ljava/lang/String;

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    move-object p2, v1

    .line 85
    :goto_2
    if-eqz p2, :cond_8

    .line 86
    .line 87
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 88
    .line 89
    sget-object v0, LM8/G;->r:LM8/G$a;

    .line 90
    .line 91
    invoke-virtual {v0, p2}, LM8/G$a;->a(Ljava/lang/String;)LM8/G;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-static {p2}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    goto :goto_3

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    move-object p2, v0

    .line 102
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 103
    .line 104
    invoke-static {p2}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-static {p2}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    :goto_3
    invoke-static {p2}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_5

    .line 117
    .line 118
    goto :goto_4

    .line 119
    :cond_5
    move-object v1, p2

    .line 120
    :goto_4
    check-cast v1, LM8/G;

    .line 121
    .line 122
    if-eqz v1, :cond_8

    .line 123
    .line 124
    if-ne v1, p0, :cond_7

    .line 125
    .line 126
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 127
    .line 128
    const-string p2, "ROOT"

    .line 129
    .line 130
    invoke-static {p0, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2, p0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    const-string p0, "toLowerCase(...)"

    .line 138
    .line 139
    invoke-static {v3, p0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const/4 v7, 0x4

    .line 143
    const/4 v8, 0x0

    .line 144
    const-string v4, "_"

    .line 145
    .line 146
    const-string v5, "-"

    .line 147
    .line 148
    const/4 v6, 0x0

    .line 149
    invoke-static/range {v3 .. v8}, Lvc/q;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    :try_start_1
    sget-object p2, LM8/H;->r:LM8/H$a;

    .line 154
    .line 155
    invoke-virtual {p2, p0}, LM8/H$a;->a(Ljava/lang/String;)LM8/H;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-static {p0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 163
    goto :goto_5

    .line 164
    :catchall_1
    move-exception v0

    .line 165
    move-object p0, v0

    .line 166
    sget-object p2, LMa/q;->r:LMa/q$a;

    .line 167
    .line 168
    invoke-static {p0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-static {p0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    :goto_5
    sget-object p2, LM8/H;->z:LM8/H;

    .line 177
    .line 178
    invoke-static {p0}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-eqz v0, :cond_6

    .line 183
    .line 184
    move-object p0, p2

    .line 185
    :cond_6
    check-cast p0, LM8/H;

    .line 186
    .line 187
    new-instance p2, LM8/F1;

    .line 188
    .line 189
    invoke-direct {p2, p1, p0, v1}, LM8/F1;-><init>(ZLM8/H;LM8/G;)V

    .line 190
    .line 191
    .line 192
    return-object p2

    .line 193
    :cond_7
    invoke-static {}, LP8/e$d;->F()LM8/T$u;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    throw p0

    .line 198
    :cond_8
    invoke-static {}, LP8/e$d;->F()LM8/T$u;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    throw p0

    .line 203
    :cond_9
    invoke-static {}, LP8/e$d;->F()LM8/T$u;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    throw p0

    .line 208
    :cond_a
    invoke-static {}, LP8/e$d;->F()LM8/T$u;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    throw p0
.end method

.method private static final M(LM8/E1;)Ljava/lang/String;
    .locals 7

    .line 1
    const-string v0, "IAPKit baseUrl must be a valid HTTP(S) origin"

    .line 2
    .line 3
    invoke-virtual {p0}, LM8/E1;->d()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-static {p0}, Lvc/q;->f1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p0, v1

    .line 20
    :goto_0
    if-eqz p0, :cond_8

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_1
    const/4 v2, 0x1

    .line 31
    new-array v3, v2, [C

    .line 32
    .line 33
    const/16 v4, 0x2f

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    aput-char v4, v3, v5

    .line 37
    .line 38
    invoke-static {p0, v3}, Lvc/q;->g1(Ljava/lang/String;[C)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :try_start_0
    new-instance v3, Ljava/net/URI;

    .line 43
    .line 44
    invoke-direct {v3, p0}, Ljava/net/URI;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 54
    .line 55
    const-string v6, "ROOT"

    .line 56
    .line 57
    invoke-static {v1, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const-string v4, "toLowerCase(...)"

    .line 65
    .line 66
    invoke-static {v1, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    invoke-virtual {v3}, Ljava/net/URI;->getPort()I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    const/4 v6, -0x1

    .line 74
    if-eq v4, v6, :cond_4

    .line 75
    .line 76
    invoke-virtual {v3}, Ljava/net/URI;->getPort()I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-gt v2, v4, :cond_3

    .line 81
    .line 82
    const/high16 v6, 0x10000

    .line 83
    .line 84
    if-ge v4, v6, :cond_3

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    move v2, v5

    .line 88
    :cond_4
    :goto_1
    const-string v4, "http"

    .line 89
    .line 90
    invoke-static {v1, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-nez v4, :cond_5

    .line 95
    .line 96
    const-string v4, "https"

    .line 97
    .line 98
    invoke-static {v1, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_7

    .line 103
    .line 104
    :cond_5
    invoke-virtual {v3}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-eqz v1, :cond_7

    .line 109
    .line 110
    invoke-static {v1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-nez v1, :cond_7

    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/net/URI;->getRawUserInfo()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    if-nez v1, :cond_7

    .line 121
    .line 122
    invoke-virtual {v3}, Ljava/net/URI;->getRawQuery()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    if-nez v1, :cond_7

    .line 127
    .line 128
    invoke-virtual {v3}, Ljava/net/URI;->getRawFragment()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-nez v1, :cond_7

    .line 133
    .line 134
    invoke-virtual {v3}, Ljava/net/URI;->getPath()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    if-eqz v1, :cond_6

    .line 139
    .line 140
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-nez v1, :cond_7

    .line 145
    .line 146
    :cond_6
    if-eqz v2, :cond_7

    .line 147
    .line 148
    new-instance v0, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string p0, "/v1/purchase/verify"

    .line 157
    .line 158
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0

    .line 166
    :cond_7
    new-instance p0, LM8/T$d;

    .line 167
    .line 168
    invoke-direct {p0, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw p0

    .line 172
    :catch_0
    new-instance p0, LM8/T$d;

    .line 173
    .line 174
    invoke-direct {p0, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw p0

    .line 178
    :cond_8
    :goto_2
    const-string p0, "https://kit.openiap.dev/v1/purchase/verify"

    .line 179
    .line 180
    return-object p0
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 4

    .line 1
    new-instance v0, LP8/e$d;

    .line 2
    .line 3
    iget-object v1, p0, LP8/e$d;->w:LM8/E1;

    .line 4
    .line 5
    iget-object v2, p0, LP8/e$d;->x:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iget-object v3, p0, LP8/e$d;->y:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, LP8/e$d;-><init>(LM8/E1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;LQa/e;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LP8/e$d;->v:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const-string v0, "HTTP "

    .line 2
    .line 3
    iget-object v1, p0, LP8/e$d;->v:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lxc/N;

    .line 6
    .line 7
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iget v2, p0, LP8/e$d;->u:I

    .line 11
    .line 12
    if-nez v2, :cond_12

    .line 13
    .line 14
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, LP8/e$d;->w:LM8/E1;

    .line 18
    .line 19
    invoke-virtual {p1}, LM8/E1;->c()LM8/C1;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    move p1, v3

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move p1, v2

    .line 30
    :goto_0
    iget-object v4, p0, LP8/e$d;->w:LM8/E1;

    .line 31
    .line 32
    invoke-virtual {v4}, LM8/E1;->e()LM8/D1;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    move v4, v3

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v4, v2

    .line 41
    :goto_1
    iget-object v5, p0, LP8/e$d;->w:LM8/E1;

    .line 42
    .line 43
    invoke-virtual {v5}, LM8/E1;->a()LM8/B1;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    move v5, v3

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    move v5, v2

    .line 52
    :goto_2
    invoke-static {p1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-static {v4}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-static {v5}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    filled-new-array {v6, v4, v7}, [Ljava/lang/Boolean;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-static {v4}, LNa/u;->o([Ljava/lang/Object;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    if-eqz v4, :cond_3

    .line 73
    .line 74
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-eqz v6, :cond_3

    .line 79
    .line 80
    move v6, v2

    .line 81
    goto :goto_4

    .line 82
    :cond_3
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    move v6, v2

    .line 87
    :cond_4
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-eqz v7, :cond_5

    .line 92
    .line 93
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    check-cast v7, Ljava/lang/Boolean;

    .line 98
    .line 99
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-eqz v7, :cond_4

    .line 104
    .line 105
    add-int/lit8 v6, v6, 0x1

    .line 106
    .line 107
    if-gez v6, :cond_4

    .line 108
    .line 109
    invoke-static {}, LNa/u;->u()V

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_5
    :goto_4
    if-ne v6, v3, :cond_11

    .line 114
    .line 115
    if-nez p1, :cond_11

    .line 116
    .line 117
    if-eqz v5, :cond_6

    .line 118
    .line 119
    sget-object p1, LM8/G;->w:LM8/G;

    .line 120
    .line 121
    goto :goto_5

    .line 122
    :cond_6
    sget-object p1, LM8/G;->u:LM8/G;

    .line 123
    .line 124
    :goto_5
    sget-object v4, LP8/e$d$a;->a:[I

    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    aget v4, v4, v5

    .line 131
    .line 132
    if-eq v4, v3, :cond_8

    .line 133
    .line 134
    const/4 v5, 0x2

    .line 135
    if-ne v4, v5, :cond_7

    .line 136
    .line 137
    iget-object v4, p0, LP8/e$d;->w:LM8/E1;

    .line 138
    .line 139
    invoke-static {v4}, LP8/e$d;->C(LM8/E1;)Ljava/util/Map;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    goto :goto_6

    .line 144
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 145
    .line 146
    invoke-virtual {p1}, LM8/G;->f()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    new-instance v1, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .line 154
    .line 155
    const-string v2, "IAPKit verification on Android does not support "

    .line 156
    .line 157
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw v0

    .line 171
    :cond_8
    iget-object v4, p0, LP8/e$d;->w:LM8/E1;

    .line 172
    .line 173
    invoke-static {v4}, LP8/e$d;->A(LM8/E1;)Ljava/util/Map;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    :goto_6
    iget-object v5, p0, LP8/e$d;->w:LM8/E1;

    .line 178
    .line 179
    invoke-static {v5}, LP8/e$d;->M(LM8/E1;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    iget-object v6, p0, LP8/e$d;->x:Lkotlin/jvm/functions/Function1;

    .line 184
    .line 185
    invoke-interface {v6, v5}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    iget-object v6, p0, LP8/e$d;->w:LM8/E1;

    .line 190
    .line 191
    check-cast v5, Ljava/net/HttpURLConnection;

    .line 192
    .line 193
    const-string v7, "POST"

    .line 194
    .line 195
    invoke-virtual {v5, v7}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v5, v3}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 199
    .line 200
    .line 201
    const-string v7, "Content-Type"

    .line 202
    .line 203
    const-string v8, "application/json"

    .line 204
    .line 205
    invoke-virtual {v5, v7, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v6}, LM8/E1;->b()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    const/4 v7, 0x0

    .line 213
    if-eqz v6, :cond_a

    .line 214
    .line 215
    invoke-static {v6}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 216
    .line 217
    .line 218
    move-result v8

    .line 219
    if-nez v8, :cond_9

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_9
    move-object v6, v7

    .line 223
    :goto_7
    if-eqz v6, :cond_a

    .line 224
    .line 225
    new-instance v8, Ljava/lang/StringBuilder;

    .line 226
    .line 227
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 228
    .line 229
    .line 230
    const-string v9, "Bearer "

    .line 231
    .line 232
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v6

    .line 242
    const-string v8, "Authorization"

    .line 243
    .line 244
    invoke-virtual {v5, v8, v6}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :cond_a
    :try_start_0
    invoke-static {}, LP8/e;->b()Lk8/d;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    invoke-virtual {v6, v4}, Lk8/d;->r(Ljava/lang/Object;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v4

    .line 255
    new-instance v6, LP8/e$d$b;

    .line 256
    .line 257
    invoke-direct {v6}, LP8/e$d$b;-><init>()V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v6}, Lr8/a;->d()Ljava/lang/reflect/Type;

    .line 261
    .line 262
    .line 263
    move-result-object v6

    .line 264
    invoke-virtual {v5}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 265
    .line 266
    .line 267
    move-result-object v8
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 268
    :try_start_1
    invoke-static {v4}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    sget-object v9, Lvc/d;->b:Ljava/nio/charset/Charset;

    .line 272
    .line 273
    invoke-virtual {v4, v9}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    const-string v10, "getBytes(...)"

    .line 278
    .line 279
    invoke-static {v4, v10}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v8, v4}, Ljava/io/OutputStream;->write([B)V

    .line 283
    .line 284
    .line 285
    sget-object v4, LMa/D;->a:LMa/D;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 286
    .line 287
    :try_start_2
    invoke-static {v8, v7}, LXa/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 291
    .line 292
    .line 293
    move-result v4

    .line 294
    const/16 v8, 0x12c

    .line 295
    .line 296
    const/16 v10, 0xc8

    .line 297
    .line 298
    if-gt v10, v4, :cond_b

    .line 299
    .line 300
    if-ge v4, v8, :cond_b

    .line 301
    .line 302
    move v11, v3

    .line 303
    goto :goto_8

    .line 304
    :cond_b
    move v11, v2

    .line 305
    :goto_8
    if-eqz v11, :cond_c

    .line 306
    .line 307
    invoke-virtual {v5}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 308
    .line 309
    .line 310
    move-result-object v11

    .line 311
    goto :goto_9

    .line 312
    :catchall_0
    move-exception p1

    .line 313
    goto/16 :goto_d

    .line 314
    .line 315
    :catch_0
    move-exception p1

    .line 316
    goto/16 :goto_c

    .line 317
    .line 318
    :cond_c
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 319
    .line 320
    .line 321
    move-result-object v11

    .line 322
    :goto_9
    if-eqz v11, :cond_d

    .line 323
    .line 324
    new-instance v12, Ljava/io/InputStreamReader;

    .line 325
    .line 326
    invoke-direct {v12, v11, v9}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 327
    .line 328
    .line 329
    new-instance v9, Ljava/io/BufferedReader;

    .line 330
    .line 331
    const/16 v11, 0x2000

    .line 332
    .line 333
    invoke-direct {v9, v12, v11}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 334
    .line 335
    .line 336
    :try_start_3
    invoke-static {v9}, LXa/s;->c(Ljava/io/Reader;)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v11
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 340
    :try_start_4
    invoke-static {v9, v7}, LXa/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 341
    .line 342
    .line 343
    move-object v7, v11

    .line 344
    goto :goto_a

    .line 345
    :catchall_1
    move-exception p1

    .line 346
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 347
    :catchall_2
    move-exception v0

    .line 348
    :try_start_6
    invoke-static {v9, p1}, LXa/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 349
    .line 350
    .line 351
    throw v0

    .line 352
    :cond_d
    :goto_a
    const-string v9, ""

    .line 353
    .line 354
    invoke-static {v7, v9}, LP8/e;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v7

    .line 358
    if-gt v10, v4, :cond_e

    .line 359
    .line 360
    if-ge v4, v8, :cond_e

    .line 361
    .line 362
    move v2, v3

    .line 363
    :cond_e
    if-nez v2, :cond_10

    .line 364
    .line 365
    sget-object v1, LM8/V;->a:LM8/V;

    .line 366
    .line 367
    new-instance v2, Ljava/lang/StringBuilder;

    .line 368
    .line 369
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 370
    .line 371
    .line 372
    const-string v3, "verifyPurchaseWithProvider failed (HTTP "

    .line 373
    .line 374
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 375
    .line 376
    .line 377
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 378
    .line 379
    .line 380
    const-string v3, ") ["

    .line 381
    .line 382
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    const-string p1, "]"

    .line 389
    .line 390
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object p1

    .line 397
    iget-object v2, p0, LP8/e$d;->y:Ljava/lang/String;

    .line 398
    .line 399
    invoke-virtual {v1, p1, v2}, LM8/V;->l(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 400
    .line 401
    .line 402
    :try_start_7
    invoke-static {}, LP8/e;->b()Lk8/d;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    invoke-virtual {p1, v7, v6}, Lk8/d;->i(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    check-cast p1, Ljava/util/Map;

    .line 411
    .line 412
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    invoke-static {p1}, LP8/e$d;->D(Ljava/util/Map;)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object p1

    .line 419
    if-nez p1, :cond_f

    .line 420
    .line 421
    new-instance p1, Ljava/lang/StringBuilder;

    .line 422
    .line 423
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 424
    .line 425
    .line 426
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object p1
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 436
    goto :goto_b

    .line 437
    :catch_1
    :try_start_8
    new-instance p1, Ljava/lang/StringBuilder;

    .line 438
    .line 439
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 440
    .line 441
    .line 442
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 443
    .line 444
    .line 445
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object p1

    .line 452
    :cond_f
    :goto_b
    new-instance v0, LM8/T$u;

    .line 453
    .line 454
    invoke-direct {v0, p1}, LM8/T$u;-><init>(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    throw v0

    .line 458
    :cond_10
    iget-object v0, p0, LP8/e$d;->y:Ljava/lang/String;

    .line 459
    .line 460
    invoke-static {v6, v0, v7}, LP8/e$d;->G(Ljava/lang/reflect/Type;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    invoke-static {p1, v1, v0}, LP8/e$d;->J(LM8/G;Lxc/N;Ljava/util/Map;)LM8/F1;

    .line 465
    .line 466
    .line 467
    move-result-object p1
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 468
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 469
    .line 470
    .line 471
    return-object p1

    .line 472
    :catchall_3
    move-exception p1

    .line 473
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 474
    :catchall_4
    move-exception v0

    .line 475
    :try_start_a
    invoke-static {v8, p1}, LXa/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 476
    .line 477
    .line 478
    throw v0
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 479
    :goto_c
    :try_start_b
    sget-object v0, LM8/V;->a:LM8/V;

    .line 480
    .line 481
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object p1

    .line 485
    new-instance v1, Ljava/lang/StringBuilder;

    .line 486
    .line 487
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 488
    .line 489
    .line 490
    const-string v2, "Network error during IAPKit verification: "

    .line 491
    .line 492
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 493
    .line 494
    .line 495
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 496
    .line 497
    .line 498
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object p1

    .line 502
    iget-object v1, p0, LP8/e$d;->y:Ljava/lang/String;

    .line 503
    .line 504
    invoke-virtual {v0, p1, v1}, LM8/V;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    sget-object p1, LM8/T$m;->w:LM8/T$m;

    .line 508
    .line 509
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 510
    :goto_d
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 511
    .line 512
    .line 513
    throw p1

    .line 514
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 515
    .line 516
    const-string v0, "IAPKit verification on Android requires exactly one google or amazon payload"

    .line 517
    .line 518
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 519
    .line 520
    .line 521
    throw p1

    .line 522
    :cond_12
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 523
    .line 524
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 525
    .line 526
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LP8/e$d;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LP8/e$d;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LP8/e$d;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LP8/e$d;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
