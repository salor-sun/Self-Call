.class final LM8/i0$P$a$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$P$a$b;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:LM8/i0;

.field final synthetic r:Lcom/android/billingclient/api/a;

.field final synthetic s:Lkotlin/jvm/functions/Function1;

.field final synthetic t:Lxc/N;

.field final synthetic u:LM8/T;


# direct methods
.method constructor <init>(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Lxc/N;LM8/T;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$P$a$b$a;->q:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$P$a$b$a;->r:Lcom/android/billingclient/api/a;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$P$a$b$a;->s:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iput-object p4, p0, LM8/i0$P$a$b$a;->t:Lxc/N;

    .line 8
    .line 9
    iput-object p5, p0, LM8/i0$P$a$b$a;->u:LM8/T;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 6

    .line 1
    const-string v0, "recovered"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const-string v1, "OpenIapModule"

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-nez v0, :cond_3

    .line 14
    .line 15
    iget-object v0, p0, LM8/i0$P$a$b$a;->q:LM8/i0;

    .line 16
    .line 17
    iget-object v3, p0, LM8/i0$P$a$b$a;->r:Lcom/android/billingclient/api/a;

    .line 18
    .line 19
    iget-object v4, p0, LM8/i0$P$a$b$a;->s:Lkotlin/jvm/functions/Function1;

    .line 20
    .line 21
    invoke-static {v0, v3, v4, v2}, LM8/i0;->K(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Z)LM8/i0$f;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    sget-object v2, LM8/V;->a:LM8/V;

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    new-instance v4, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v5, "Recovered "

    .line 40
    .line 41
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v3, " already-owned purchase(s)"

    .line 48
    .line 49
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v2, v3, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, LM8/i0$P$a$b$a;->q:LM8/i0;

    .line 60
    .line 61
    invoke-virtual {v0}, LM8/i0$f;->d()Lcom/android/billingclient/api/a;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v0}, LM8/i0$f;->e()J

    .line 66
    .line 67
    .line 68
    move-result-wide v3

    .line 69
    invoke-static {v1, v2, v3, v4}, LM8/i0;->m0(LM8/i0;Lcom/android/billingclient/api/a;J)LN8/c;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v1, p1, v2}, LM8/i0;->n0(LM8/i0;Ljava/util/List;LN8/c;)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_2

    .line 85
    .line 86
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, LM8/h1;

    .line 91
    .line 92
    iget-object v3, p0, LM8/i0$P$a$b$a;->q:LM8/i0;

    .line 93
    .line 94
    invoke-static {v3}, LM8/i0;->g0(LM8/i0;)Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    const-string v4, "iterator(...)"

    .line 103
    .line 104
    invoke-static {v3, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-eqz v4, :cond_1

    .line 112
    .line 113
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    check-cast v4, Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;

    .line 118
    .line 119
    :try_start_0
    sget-object v5, LMa/q;->r:LMa/q$a;

    .line 120
    .line 121
    invoke-interface {v4, v2}, Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;->onPurchaseUpdated(LM8/h1;)V

    .line 122
    .line 123
    .line 124
    sget-object v4, LMa/D;->a:LMa/D;

    .line 125
    .line 126
    invoke-static {v4}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :catchall_0
    move-exception v4

    .line 131
    sget-object v5, LMa/q;->r:LMa/q$a;

    .line 132
    .line 133
    invoke-static {v4}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-static {v4}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_2
    invoke-virtual {v0}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-static {p1}, LMa/q;->a(Ljava/lang/Object;)LMa/q;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :cond_3
    sget-object p1, LM8/V;->a:LM8/V;

    .line 158
    .line 159
    const-string v0, "ITEM_ALREADY_OWNED recovery found no matching owned purchases"

    .line 160
    .line 161
    invoke-virtual {p1, v0, v1}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, LM8/i0$P$a$b$a;->q:LM8/i0;

    .line 165
    .line 166
    iget-object v0, p0, LM8/i0$P$a$b$a;->r:Lcom/android/billingclient/api/a;

    .line 167
    .line 168
    iget-object v1, p0, LM8/i0$P$a$b$a;->s:Lkotlin/jvm/functions/Function1;

    .line 169
    .line 170
    iget-object v3, p0, LM8/i0$P$a$b$a;->u:LM8/T;

    .line 171
    .line 172
    invoke-static {p1, v0, v1, v3, v2}, LM8/i0$P$a;->A(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;Z)V

    .line 173
    .line 174
    .line 175
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LM8/i0$P$a$b$a;->a(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
