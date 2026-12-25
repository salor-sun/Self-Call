.class public Lcom/android/billingclient/api/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/billingclient/api/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Ljava/util/List;

.field private d:Z

.field private e:Lcom/android/billingclient/api/d$c$a;


# direct methods
.method synthetic constructor <init>(Lx3/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/android/billingclient/api/d$c;->a()Lcom/android/billingclient/api/d$c$a;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {p1}, Lcom/android/billingclient/api/d$c$a;->e(Lcom/android/billingclient/api/d$c$a;)Lcom/android/billingclient/api/d$c$a;

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/android/billingclient/api/d$a;->e:Lcom/android/billingclient/api/d$c$a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public a()Lcom/android/billingclient/api/d;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/d$a;->c:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_4

    .line 10
    .line 11
    iget-object v0, p0, Lcom/android/billingclient/api/d$a;->c:Ljava/util/List;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/android/billingclient/api/d$b;

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    const-string v1, "ProductDetailsParams cannot be null."

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0

    .line 43
    :cond_2
    :goto_1
    new-instance v0, Lcom/android/billingclient/api/d;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, v1}, Lcom/android/billingclient/api/d;-><init>(Lx3/L;)V

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lcom/android/billingclient/api/d$a;->c:Ljava/util/List;

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lcom/android/billingclient/api/d$b;

    .line 57
    .line 58
    invoke-virtual {v2}, Lcom/android/billingclient/api/d$b;->c()Lcom/android/billingclient/api/i;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Lcom/android/billingclient/api/i;->i()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    xor-int/lit8 v2, v2, 0x1

    .line 71
    .line 72
    invoke-static {v0, v2}, Lcom/android/billingclient/api/d;->o(Lcom/android/billingclient/api/d;Z)V

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, Lcom/android/billingclient/api/d$a;->a:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {v0, v2}, Lcom/android/billingclient/api/d;->q(Lcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v2, p0, Lcom/android/billingclient/api/d$a;->b:Ljava/lang/String;

    .line 81
    .line 82
    invoke-static {v0, v2}, Lcom/android/billingclient/api/d;->r(Lcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v2, p0, Lcom/android/billingclient/api/d$a;->e:Lcom/android/billingclient/api/d$c$a;

    .line 86
    .line 87
    invoke-virtual {v2}, Lcom/android/billingclient/api/d$c$a;->a()Lcom/android/billingclient/api/d$c;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-static {v0, v2}, Lcom/android/billingclient/api/d;->u(Lcom/android/billingclient/api/d;Lcom/android/billingclient/api/d$c;)V

    .line 92
    .line 93
    .line 94
    new-instance v2, Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-static {v0, v2}, Lcom/android/billingclient/api/d;->t(Lcom/android/billingclient/api/d;Ljava/util/ArrayList;)V

    .line 100
    .line 101
    .line 102
    iget-boolean v2, p0, Lcom/android/billingclient/api/d$a;->d:Z

    .line 103
    .line 104
    invoke-static {v0, v2}, Lcom/android/billingclient/api/d;->p(Lcom/android/billingclient/api/d;Z)V

    .line 105
    .line 106
    .line 107
    iget-object v2, p0, Lcom/android/billingclient/api/d$a;->c:Ljava/util/List;

    .line 108
    .line 109
    if-eqz v2, :cond_3

    .line 110
    .line 111
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/S;->r(Ljava/util/Collection;)Lcom/google/android/gms/internal/play_billing/S;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    goto :goto_2

    .line 116
    :cond_3
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    :goto_2
    invoke-static {v0, v2}, Lcom/android/billingclient/api/d;->s(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/S;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v0, v1}, Lcom/android/billingclient/api/d;->n(Lcom/android/billingclient/api/d;Lx3/r;)V

    .line 124
    .line 125
    .line 126
    return-object v0

    .line 127
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 128
    .line 129
    const-string v1, "Details of the products must be provided."

    .line 130
    .line 131
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw v0
.end method

.method public b(Z)Lcom/android/billingclient/api/d$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/android/billingclient/api/d$a;->d:Z

    return-object p0
.end method

.method public c(Ljava/lang/String;)Lcom/android/billingclient/api/d$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/d$a;->a:Ljava/lang/String;

    return-object p0
.end method

.method public d(Ljava/lang/String;)Lcom/android/billingclient/api/d$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/d$a;->b:Ljava/lang/String;

    return-object p0
.end method

.method public e(Ljava/util/List;)Lcom/android/billingclient/api/d$a;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/android/billingclient/api/d$a;->c:Ljava/util/List;

    .line 7
    .line 8
    return-object p0
.end method

.method public f(Lcom/android/billingclient/api/d$c;)Lcom/android/billingclient/api/d$a;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/android/billingclient/api/d$c;->c(Lcom/android/billingclient/api/d$c;)Lcom/android/billingclient/api/d$c$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/android/billingclient/api/d$a;->e:Lcom/android/billingclient/api/d$c$a;

    .line 6
    .line 7
    return-object p0
.end method
