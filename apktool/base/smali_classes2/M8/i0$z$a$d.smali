.class public final LM8/i0$z$a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx3/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$z$a;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LM8/i0;

.field final synthetic b:LM8/i0$c;

.field final synthetic c:Lcom/android/billingclient/api/a;


# direct methods
.method constructor <init>(LM8/i0;LM8/i0$c;Lcom/android/billingclient/api/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$z$a$d;->a:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$z$a$d;->b:LM8/i0$c;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$z$a$d;->c:Lcom/android/billingclient/api/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic c()LM8/T;
    .locals 1

    .line 1
    invoke-static {}, LM8/i0$z$a$d;->d()LM8/T;

    move-result-object v0

    return-object v0
.end method

.method private static final d()LM8/T;
    .locals 2

    .line 1
    new-instance v0, LM8/T$x;

    .line 2
    .line 3
    const-string v1, "Billing service disconnected"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LM8/T$x;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method


# virtual methods
.method public a(Lcom/android/billingclient/api/e;)V
    .locals 3

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-nez v0, :cond_3

    .line 16
    .line 17
    sget-object v1, LM8/V;->a:LM8/V;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    :goto_1
    if-nez p1, :cond_2

    .line 35
    .line 36
    const-string p1, "Billing setup failed"

    .line 37
    .line 38
    :cond_2
    const-string v2, "OpenIapModule"

    .line 39
    .line 40
    invoke-virtual {v1, p1, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_3
    iget-object p1, p0, LM8/i0$z$a$d;->a:LM8/i0;

    .line 44
    .line 45
    iget-object v1, p0, LM8/i0$z$a$d;->b:LM8/i0$c;

    .line 46
    .line 47
    iget-object v2, p0, LM8/i0$z$a$d;->c:Lcom/android/billingclient/api/a;

    .line 48
    .line 49
    invoke-static {p1, v1, v2, v0}, LM8/i0;->R(LM8/i0;LM8/i0$c;Lcom/android/billingclient/api/a;Z)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public b()V
    .locals 10

    .line 1
    sget-object v0, LM8/V;->a:LM8/V;

    .line 2
    .line 3
    const-string v1, "Billing service disconnected"

    .line 4
    .line 5
    const-string v2, "OpenIapModule"

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LM8/V;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LM8/i0$z$a$d;->a:LM8/i0;

    .line 11
    .line 12
    invoke-static {v0}, LM8/i0;->Y(LM8/i0;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LM8/i0$z$a$d;->a:LM8/i0;

    .line 17
    .line 18
    iget-object v2, p0, LM8/i0$z$a$d;->b:LM8/i0$c;

    .line 19
    .line 20
    iget-object v3, p0, LM8/i0$z$a$d;->c:Lcom/android/billingclient/api/a;

    .line 21
    .line 22
    monitor-enter v0

    .line 23
    :try_start_0
    invoke-static {v1}, LM8/i0;->W(LM8/i0;)LM8/i0$c;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const/4 v5, 0x0

    .line 28
    if-ne v4, v2, :cond_0

    .line 29
    .line 30
    invoke-static {v1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-ne v2, v3, :cond_0

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v1

    .line 39
    goto :goto_2

    .line 40
    :cond_0
    move v2, v5

    .line 41
    :goto_0
    if-nez v2, :cond_1

    .line 42
    .line 43
    invoke-static {v1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    if-ne v4, v3, :cond_1

    .line 48
    .line 49
    invoke-static {v1}, LM8/i0;->X(LM8/i0;)J

    .line 50
    .line 51
    .line 52
    move-result-wide v6

    .line 53
    const-wide/16 v8, 0x1

    .line 54
    .line 55
    add-long/2addr v6, v8

    .line 56
    invoke-static {v1, v6, v7}, LM8/i0;->r0(LM8/i0;J)V

    .line 57
    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-static {v1, v4}, LM8/i0;->p0(LM8/i0;Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;

    .line 61
    .line 62
    .line 63
    :cond_1
    invoke-static {v1}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    new-instance v4, LM8/D0;

    .line 68
    .line 69
    invoke-direct {v4}, LM8/D0;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v3, v4}, LN8/h;->i(Ljava/lang/Object;Lab/a;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-static {v2, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 81
    .line 82
    .line 83
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    monitor-exit v0

    .line 85
    invoke-virtual {v1}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Ljava/lang/Boolean;

    .line 90
    .line 91
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    invoke-virtual {v1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Ljava/util/List;

    .line 100
    .line 101
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_2

    .line 110
    .line 111
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Lab/a;

    .line 116
    .line 117
    invoke-interface {v2}, Lab/a;->invoke()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_2
    if-eqz v0, :cond_3

    .line 122
    .line 123
    iget-object v0, p0, LM8/i0$z$a$d;->a:LM8/i0;

    .line 124
    .line 125
    iget-object v1, p0, LM8/i0$z$a$d;->b:LM8/i0$c;

    .line 126
    .line 127
    iget-object v2, p0, LM8/i0$z$a$d;->c:Lcom/android/billingclient/api/a;

    .line 128
    .line 129
    invoke-static {v0, v1, v2, v5}, LM8/i0;->R(LM8/i0;LM8/i0$c;Lcom/android/billingclient/api/a;Z)V

    .line 130
    .line 131
    .line 132
    :cond_3
    iget-object v0, p0, LM8/i0$z$a$d;->a:LM8/i0;

    .line 133
    .line 134
    iget-object v1, p0, LM8/i0$z$a$d;->c:Lcom/android/billingclient/api/a;

    .line 135
    .line 136
    new-instance v2, LM8/T$x;

    .line 137
    .line 138
    const-string v3, "Billing service disconnected during purchase"

    .line 139
    .line 140
    invoke-direct {v2, v3}, LM8/T$x;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-static {v0, v1, v2}, LM8/i0;->Q(LM8/i0;Lcom/android/billingclient/api/a;LM8/T;)V

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :goto_2
    monitor-exit v0

    .line 148
    throw v1
.end method
