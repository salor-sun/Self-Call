.class public LHc/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;
.implements LHc/e$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LHc/z$a;,
        LHc/z$b;
    }
.end annotation


# static fields
.field public static final U:LHc/z$b;

.field private static final V:Ljava/util/List;

.field private static final W:Ljava/util/List;


# instance fields
.field private final A:LHc/c;

.field private final B:LHc/q;

.field private final C:Ljava/net/Proxy;

.field private final D:Ljava/net/ProxySelector;

.field private final E:LHc/b;

.field private final F:Ljavax/net/SocketFactory;

.field private final G:Ljavax/net/ssl/SSLSocketFactory;

.field private final H:Ljavax/net/ssl/X509TrustManager;

.field private final I:Ljava/util/List;

.field private final J:Ljava/util/List;

.field private final K:Ljavax/net/ssl/HostnameVerifier;

.field private final L:LHc/g;

.field private final M:LUc/c;

.field private final N:I

.field private final O:I

.field private final P:I

.field private final Q:I

.field private final R:I

.field private final S:J

.field private final T:LMc/h;

.field private final q:LHc/p;

.field private final r:LHc/k;

.field private final s:Ljava/util/List;

.field private final t:Ljava/util/List;

.field private final u:LHc/r$c;

.field private final v:Z

.field private final w:LHc/b;

.field private final x:Z

.field private final y:Z

.field private final z:LHc/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LHc/z$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LHc/z$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LHc/z;->U:LHc/z$b;

    .line 8
    .line 9
    sget-object v0, LHc/A;->v:LHc/A;

    .line 10
    .line 11
    sget-object v1, LHc/A;->t:LHc/A;

    .line 12
    .line 13
    filled-new-array {v0, v1}, [LHc/A;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, LIc/e;->w([Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LHc/z;->V:Ljava/util/List;

    .line 22
    .line 23
    sget-object v0, LHc/l;->i:LHc/l;

    .line 24
    .line 25
    sget-object v1, LHc/l;->k:LHc/l;

    .line 26
    .line 27
    filled-new-array {v0, v1}, [LHc/l;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, LIc/e;->w([Ljava/lang/Object;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, LHc/z;->W:Ljava/util/List;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 51
    new-instance v0, LHc/z$a;

    invoke-direct {v0}, LHc/z$a;-><init>()V

    invoke-direct {p0, v0}, LHc/z;-><init>(LHc/z$a;)V

    return-void
.end method

.method public constructor <init>(LHc/z$a;)V
    .locals 3

    const-string v0, "builder"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p1}, LHc/z$a;->t()LHc/p;

    move-result-object v0

    iput-object v0, p0, LHc/z;->q:LHc/p;

    .line 3
    invoke-virtual {p1}, LHc/z$a;->q()LHc/k;

    move-result-object v0

    iput-object v0, p0, LHc/z;->r:LHc/k;

    .line 4
    invoke-virtual {p1}, LHc/z$a;->z()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LIc/e;->V(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LHc/z;->s:Ljava/util/List;

    .line 5
    invoke-virtual {p1}, LHc/z$a;->B()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LIc/e;->V(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LHc/z;->t:Ljava/util/List;

    .line 6
    invoke-virtual {p1}, LHc/z$a;->v()LHc/r$c;

    move-result-object v0

    iput-object v0, p0, LHc/z;->u:LHc/r$c;

    .line 7
    invoke-virtual {p1}, LHc/z$a;->I()Z

    move-result v0

    iput-boolean v0, p0, LHc/z;->v:Z

    .line 8
    invoke-virtual {p1}, LHc/z$a;->k()LHc/b;

    move-result-object v0

    iput-object v0, p0, LHc/z;->w:LHc/b;

    .line 9
    invoke-virtual {p1}, LHc/z$a;->w()Z

    move-result v0

    iput-boolean v0, p0, LHc/z;->x:Z

    .line 10
    invoke-virtual {p1}, LHc/z$a;->x()Z

    move-result v0

    iput-boolean v0, p0, LHc/z;->y:Z

    .line 11
    invoke-virtual {p1}, LHc/z$a;->s()LHc/n;

    move-result-object v0

    iput-object v0, p0, LHc/z;->z:LHc/n;

    .line 12
    invoke-virtual {p1}, LHc/z$a;->l()LHc/c;

    move-result-object v0

    iput-object v0, p0, LHc/z;->A:LHc/c;

    .line 13
    invoke-virtual {p1}, LHc/z$a;->u()LHc/q;

    move-result-object v0

    iput-object v0, p0, LHc/z;->B:LHc/q;

    .line 14
    invoke-virtual {p1}, LHc/z$a;->E()Ljava/net/Proxy;

    move-result-object v0

    iput-object v0, p0, LHc/z;->C:Ljava/net/Proxy;

    .line 15
    invoke-virtual {p1}, LHc/z$a;->E()Ljava/net/Proxy;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v0, LTc/a;->a:LTc/a;

    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, LHc/z$a;->G()Ljava/net/ProxySelector;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-static {}, Ljava/net/ProxySelector;->getDefault()Ljava/net/ProxySelector;

    move-result-object v0

    :cond_1
    if-nez v0, :cond_2

    sget-object v0, LTc/a;->a:LTc/a;

    .line 17
    :cond_2
    :goto_0
    iput-object v0, p0, LHc/z;->D:Ljava/net/ProxySelector;

    .line 18
    invoke-virtual {p1}, LHc/z$a;->F()LHc/b;

    move-result-object v0

    iput-object v0, p0, LHc/z;->E:LHc/b;

    .line 19
    invoke-virtual {p1}, LHc/z$a;->K()Ljavax/net/SocketFactory;

    move-result-object v0

    iput-object v0, p0, LHc/z;->F:Ljavax/net/SocketFactory;

    .line 20
    invoke-virtual {p1}, LHc/z$a;->r()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LHc/z;->I:Ljava/util/List;

    .line 21
    invoke-virtual {p1}, LHc/z$a;->D()Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, LHc/z;->J:Ljava/util/List;

    .line 22
    invoke-virtual {p1}, LHc/z$a;->y()Ljavax/net/ssl/HostnameVerifier;

    move-result-object v1

    iput-object v1, p0, LHc/z;->K:Ljavax/net/ssl/HostnameVerifier;

    .line 23
    invoke-virtual {p1}, LHc/z$a;->m()I

    move-result v1

    iput v1, p0, LHc/z;->N:I

    .line 24
    invoke-virtual {p1}, LHc/z$a;->p()I

    move-result v1

    iput v1, p0, LHc/z;->O:I

    .line 25
    invoke-virtual {p1}, LHc/z$a;->H()I

    move-result v1

    iput v1, p0, LHc/z;->P:I

    .line 26
    invoke-virtual {p1}, LHc/z$a;->M()I

    move-result v1

    iput v1, p0, LHc/z;->Q:I

    .line 27
    invoke-virtual {p1}, LHc/z$a;->C()I

    move-result v1

    iput v1, p0, LHc/z;->R:I

    .line 28
    invoke-virtual {p1}, LHc/z$a;->A()J

    move-result-wide v1

    iput-wide v1, p0, LHc/z;->S:J

    .line 29
    invoke-virtual {p1}, LHc/z$a;->J()LMc/h;

    move-result-object v1

    if-nez v1, :cond_3

    new-instance v1, LMc/h;

    invoke-direct {v1}, LMc/h;-><init>()V

    :cond_3
    iput-object v1, p0, LHc/z;->T:LMc/h;

    if-eqz v0, :cond_4

    .line 30
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    .line 31
    :cond_4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LHc/l;

    .line 32
    invoke-virtual {v1}, LHc/l;->f()Z

    move-result v1

    if-eqz v1, :cond_5

    .line 33
    invoke-virtual {p1}, LHc/z$a;->L()Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v0

    if-eqz v0, :cond_6

    .line 34
    invoke-virtual {p1}, LHc/z$a;->L()Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v0

    iput-object v0, p0, LHc/z;->G:Ljavax/net/ssl/SSLSocketFactory;

    .line 35
    invoke-virtual {p1}, LHc/z$a;->n()LUc/c;

    move-result-object v0

    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    iput-object v0, p0, LHc/z;->M:LUc/c;

    .line 36
    invoke-virtual {p1}, LHc/z$a;->N()Ljavax/net/ssl/X509TrustManager;

    move-result-object v1

    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    iput-object v1, p0, LHc/z;->H:Ljavax/net/ssl/X509TrustManager;

    .line 37
    invoke-virtual {p1}, LHc/z$a;->o()LHc/g;

    move-result-object p1

    .line 38
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, LHc/g;->e(LUc/c;)LHc/g;

    move-result-object p1

    .line 39
    iput-object p1, p0, LHc/z;->L:LHc/g;

    goto :goto_2

    .line 40
    :cond_6
    sget-object v0, LRc/j;->a:LRc/j$a;

    invoke-virtual {v0}, LRc/j$a;->g()LRc/j;

    move-result-object v1

    invoke-virtual {v1}, LRc/j;->p()Ljavax/net/ssl/X509TrustManager;

    move-result-object v1

    iput-object v1, p0, LHc/z;->H:Ljavax/net/ssl/X509TrustManager;

    .line 41
    invoke-virtual {v0}, LRc/j$a;->g()LRc/j;

    move-result-object v0

    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, LRc/j;->o(Ljavax/net/ssl/X509TrustManager;)Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v0

    iput-object v0, p0, LHc/z;->G:Ljavax/net/ssl/SSLSocketFactory;

    .line 42
    sget-object v0, LUc/c;->a:LUc/c$a;

    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, LUc/c$a;->a(Ljavax/net/ssl/X509TrustManager;)LUc/c;

    move-result-object v0

    iput-object v0, p0, LHc/z;->M:LUc/c;

    .line 43
    invoke-virtual {p1}, LHc/z$a;->o()LHc/g;

    move-result-object p1

    .line 44
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, LHc/g;->e(LUc/c;)LHc/g;

    move-result-object p1

    .line 45
    iput-object p1, p0, LHc/z;->L:LHc/g;

    goto :goto_2

    :cond_7
    :goto_1
    const/4 p1, 0x0

    .line 46
    iput-object p1, p0, LHc/z;->G:Ljavax/net/ssl/SSLSocketFactory;

    .line 47
    iput-object p1, p0, LHc/z;->M:LUc/c;

    .line 48
    iput-object p1, p0, LHc/z;->H:Ljavax/net/ssl/X509TrustManager;

    .line 49
    sget-object p1, LHc/g;->d:LHc/g;

    iput-object p1, p0, LHc/z;->L:LHc/g;

    .line 50
    :goto_2
    invoke-direct {p0}, LHc/z;->R()V

    return-void
.end method

.method private final R()V
    .locals 3

    .line 1
    iget-object v0, p0, LHc/z;->s:Ljava/util/List;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_b

    .line 14
    .line 15
    iget-object v0, p0, LHc/z;->t:Ljava/util/List;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_a

    .line 25
    .line 26
    iget-object v0, p0, LHc/z;->I:Ljava/util/List;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_5

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, LHc/l;

    .line 52
    .line 53
    invoke-virtual {v1}, LHc/l;->f()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    iget-object v0, p0, LHc/z;->G:Ljavax/net/ssl/SSLSocketFactory;

    .line 60
    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    iget-object v0, p0, LHc/z;->M:LUc/c;

    .line 64
    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    iget-object v0, p0, LHc/z;->H:Ljavax/net/ssl/X509TrustManager;

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 73
    .line 74
    const-string v1, "x509TrustManager == null"

    .line 75
    .line 76
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw v0

    .line 80
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 81
    .line 82
    const-string v1, "certificateChainCleaner == null"

    .line 83
    .line 84
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw v0

    .line 88
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 89
    .line 90
    const-string v1, "sslSocketFactory == null"

    .line 91
    .line 92
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw v0

    .line 96
    :cond_5
    :goto_0
    iget-object v0, p0, LHc/z;->G:Ljavax/net/ssl/SSLSocketFactory;

    .line 97
    .line 98
    const-string v1, "Check failed."

    .line 99
    .line 100
    if-nez v0, :cond_9

    .line 101
    .line 102
    iget-object v0, p0, LHc/z;->M:LUc/c;

    .line 103
    .line 104
    if-nez v0, :cond_8

    .line 105
    .line 106
    iget-object v0, p0, LHc/z;->H:Ljavax/net/ssl/X509TrustManager;

    .line 107
    .line 108
    if-nez v0, :cond_7

    .line 109
    .line 110
    iget-object v0, p0, LHc/z;->L:LHc/g;

    .line 111
    .line 112
    sget-object v2, LHc/g;->d:LHc/g;

    .line 113
    .line 114
    invoke-static {v0, v2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_6

    .line 119
    .line 120
    :goto_1
    return-void

    .line 121
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 122
    .line 123
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw v0

    .line 127
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 128
    .line 129
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw v0

    .line 133
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 134
    .line 135
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw v0

    .line 139
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 140
    .line 141
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw v0

    .line 145
    :cond_a
    new-instance v0, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    const-string v1, "Null network interceptor: "

    .line 151
    .line 152
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    iget-object v1, p0, LHc/z;->t:Ljava/util/List;

    .line 156
    .line 157
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 165
    .line 166
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw v1

    .line 174
    :cond_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v1, "Null interceptor: "

    .line 180
    .line 181
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    iget-object v1, p0, LHc/z;->s:Ljava/util/List;

    .line 185
    .line 186
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 194
    .line 195
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw v1
.end method

.method public static final synthetic g()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, LHc/z;->W:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic h()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, LHc/z;->V:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic i(LHc/z;)Ljavax/net/ssl/SSLSocketFactory;
    .locals 0

    .line 1
    iget-object p0, p0, LHc/z;->G:Ljavax/net/ssl/SSLSocketFactory;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final A()Ljavax/net/ssl/HostnameVerifier;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->K:Ljavax/net/ssl/HostnameVerifier;

    .line 2
    .line 3
    return-object v0
.end method

.method public final B()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final C()J
    .locals 2

    .line 1
    iget-wide v0, p0, LHc/z;->S:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final D()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->t:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public E()LHc/z$a;
    .locals 1

    .line 1
    new-instance v0, LHc/z$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LHc/z$a;-><init>(LHc/z;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public F(LHc/B;LHc/I;)LHc/H;
    .locals 11

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "listener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, LVc/d;

    .line 12
    .line 13
    sget-object v2, LLc/e;->i:LLc/e;

    .line 14
    .line 15
    new-instance v5, Ljava/util/Random;

    .line 16
    .line 17
    invoke-direct {v5}, Ljava/util/Random;-><init>()V

    .line 18
    .line 19
    .line 20
    iget v0, p0, LHc/z;->R:I

    .line 21
    .line 22
    int-to-long v6, v0

    .line 23
    const/4 v8, 0x0

    .line 24
    iget-wide v9, p0, LHc/z;->S:J

    .line 25
    .line 26
    move-object v3, p1

    .line 27
    move-object v4, p2

    .line 28
    invoke-direct/range {v1 .. v10}, LVc/d;-><init>(LLc/e;LHc/B;LHc/I;Ljava/util/Random;JLVc/e;J)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p0}, LVc/d;->o(LHc/z;)V

    .line 32
    .line 33
    .line 34
    return-object v1
.end method

.method public final G()I
    .locals 1

    .line 1
    iget v0, p0, LHc/z;->R:I

    .line 2
    .line 3
    return v0
.end method

.method public final H()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->J:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final I()Ljava/net/Proxy;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->C:Ljava/net/Proxy;

    .line 2
    .line 3
    return-object v0
.end method

.method public final K()LHc/b;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->E:LHc/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final L()Ljava/net/ProxySelector;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->D:Ljava/net/ProxySelector;

    .line 2
    .line 3
    return-object v0
.end method

.method public final M()I
    .locals 1

    .line 1
    iget v0, p0, LHc/z;->P:I

    .line 2
    .line 3
    return v0
.end method

.method public final N()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LHc/z;->v:Z

    .line 2
    .line 3
    return v0
.end method

.method public final O()Ljavax/net/SocketFactory;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->F:Ljavax/net/SocketFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Q()Ljavax/net/ssl/SSLSocketFactory;
    .locals 2

    .line 1
    iget-object v0, p0, LHc/z;->G:Ljavax/net/ssl/SSLSocketFactory;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "CLEARTEXT-only client"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final S()I
    .locals 1

    .line 1
    iget v0, p0, LHc/z;->Q:I

    .line 2
    .line 3
    return v0
.end method

.method public final T()Ljavax/net/ssl/X509TrustManager;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->H:Ljavax/net/ssl/X509TrustManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(LHc/B;)LHc/e;
    .locals 2

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LMc/e;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, LMc/e;-><init>(LHc/z;LHc/B;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, LHc/z;->N:I

    .line 2
    .line 3
    return v0
.end method

.method public final e()LHc/n;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->z:LHc/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()LHc/p;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->q:LHc/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()LHc/b;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->w:LHc/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()LHc/c;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->A:LHc/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()I
    .locals 1

    .line 1
    iget v0, p0, LHc/z;->N:I

    .line 2
    .line 3
    return v0
.end method

.method public final m()LUc/c;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->M:LUc/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()LHc/g;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->L:LHc/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()I
    .locals 1

    .line 1
    iget v0, p0, LHc/z;->O:I

    .line 2
    .line 3
    return v0
.end method

.method public final p()LHc/k;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->r:LHc/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final q()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->I:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r()LHc/n;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->z:LHc/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final t()LHc/p;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->q:LHc/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final u()LHc/q;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->B:LHc/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v()LHc/r$c;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->u:LHc/r$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LHc/z;->x:Z

    .line 2
    .line 3
    return v0
.end method

.method public final x()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LHc/z;->y:Z

    .line 2
    .line 3
    return v0
.end method

.method public final y()LMc/h;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/z;->T:LMc/h;

    .line 2
    .line 3
    return-object v0
.end method
