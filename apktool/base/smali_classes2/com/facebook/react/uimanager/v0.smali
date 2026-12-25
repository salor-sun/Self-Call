.class public Lcom/facebook/react/uimanager/v0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/uimanager/v0$i;,
        Lcom/facebook/react/uimanager/v0$n;,
        Lcom/facebook/react/uimanager/v0$c;,
        Lcom/facebook/react/uimanager/v0$f;,
        Lcom/facebook/react/uimanager/v0$h;,
        Lcom/facebook/react/uimanager/v0$u;,
        Lcom/facebook/react/uimanager/v0$e;,
        Lcom/facebook/react/uimanager/v0$t;,
        Lcom/facebook/react/uimanager/v0$s;,
        Lcom/facebook/react/uimanager/v0$k;,
        Lcom/facebook/react/uimanager/v0$p;,
        Lcom/facebook/react/uimanager/v0$d;,
        Lcom/facebook/react/uimanager/v0$m;,
        Lcom/facebook/react/uimanager/v0$l;,
        Lcom/facebook/react/uimanager/v0$j;,
        Lcom/facebook/react/uimanager/v0$o;,
        Lcom/facebook/react/uimanager/v0$q;,
        Lcom/facebook/react/uimanager/v0$g;,
        Lcom/facebook/react/uimanager/v0$v;,
        Lcom/facebook/react/uimanager/v0$r;
    }
.end annotation


# static fields
.field private static final A:Ljava/lang/String;


# instance fields
.field private final a:[I

.field private final b:Lcom/facebook/react/uimanager/F;

.field private final c:Ljava/lang/Object;

.field private final d:Ljava/lang/Object;

.field private final e:Lcom/facebook/react/uimanager/v0$i;

.field private final f:Lcom/facebook/react/bridge/ReactApplicationContext;

.field private g:Ljava/util/ArrayList;

.field private h:Ljava/util/ArrayList;

.field private i:Ljava/util/ArrayList;

.field private j:Ljava/util/ArrayDeque;

.field private k:Ln6/a;

.field private l:Z

.field private m:Z

.field private n:Z

.field private o:J

.field private p:J

.field private q:J

.field private r:J

.field private s:J

.field private t:J

.field private u:J

.field private v:J

.field private w:J

.field private x:J

.field private y:J

.field private z:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "UIViewOperationQueue"

    .line 2
    .line 3
    sget-object v1, LG5/a;->r:LG5/a;

    .line 4
    .line 5
    invoke-static {v0, v1}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 6
    .line 7
    .line 8
    const-class v0, Lcom/facebook/react/uimanager/v0;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/facebook/react/uimanager/v0;->A:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/uimanager/F;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    new-array v0, v0, [I

    .line 6
    .line 7
    iput-object v0, p0, Lcom/facebook/react/uimanager/v0;->a:[I

    .line 8
    .line 9
    new-instance v0, Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/facebook/react/uimanager/v0;->c:Ljava/lang/Object;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/Object;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/facebook/react/uimanager/v0;->d:Ljava/lang/Object;

    .line 22
    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/facebook/react/uimanager/v0;->g:Ljava/util/ArrayList;

    .line 29
    .line 30
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 36
    .line 37
    new-instance v0, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lcom/facebook/react/uimanager/v0;->i:Ljava/util/ArrayList;

    .line 43
    .line 44
    new-instance v0, Ljava/util/ArrayDeque;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lcom/facebook/react/uimanager/v0;->j:Ljava/util/ArrayDeque;

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    iput-boolean v0, p0, Lcom/facebook/react/uimanager/v0;->l:Z

    .line 53
    .line 54
    iput-boolean v0, p0, Lcom/facebook/react/uimanager/v0;->m:Z

    .line 55
    .line 56
    iput-boolean v0, p0, Lcom/facebook/react/uimanager/v0;->n:Z

    .line 57
    .line 58
    iput-object p2, p0, Lcom/facebook/react/uimanager/v0;->b:Lcom/facebook/react/uimanager/F;

    .line 59
    .line 60
    new-instance p2, Lcom/facebook/react/uimanager/v0$i;

    .line 61
    .line 62
    const/4 v0, -0x1

    .line 63
    if-ne p3, v0, :cond_0

    .line 64
    .line 65
    const/16 p3, 0x8

    .line 66
    .line 67
    :cond_0
    const/4 v0, 0x0

    .line 68
    invoke-direct {p2, p0, p1, p3, v0}, Lcom/facebook/react/uimanager/v0$i;-><init>(Lcom/facebook/react/uimanager/v0;Lcom/facebook/react/bridge/ReactContext;ILcom/facebook/react/uimanager/w0;)V

    .line 69
    .line 70
    .line 71
    iput-object p2, p0, Lcom/facebook/react/uimanager/v0;->e:Lcom/facebook/react/uimanager/v0$i;

    .line 72
    .line 73
    iput-object p1, p0, Lcom/facebook/react/uimanager/v0;->f:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 74
    .line 75
    return-void
.end method

.method private R()V
    .locals 11

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/uimanager/v0;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "ReactNative"

    .line 6
    .line 7
    const-string v1, "Not flushing pending UI operations because of previously thrown Exception"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v1, p0, Lcom/facebook/react/uimanager/v0;->c:Ljava/lang/Object;

    .line 14
    .line 15
    monitor-enter v1

    .line 16
    :try_start_0
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->i:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_3

    .line 23
    .line 24
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->i:Ljava/util/ArrayList;

    .line 25
    .line 26
    new-instance v2, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, Lcom/facebook/react/uimanager/v0;->i:Ljava/util/ArrayList;

    .line 32
    .line 33
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Ljava/lang/Runnable;

    .line 53
    .line 54
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-boolean v0, p0, Lcom/facebook/react/uimanager/v0;->n:Z

    .line 59
    .line 60
    const-wide/16 v3, 0x0

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 65
    .line 66
    .line 67
    move-result-wide v5

    .line 68
    sub-long/2addr v5, v1

    .line 69
    iput-wide v5, p0, Lcom/facebook/react/uimanager/v0;->v:J

    .line 70
    .line 71
    iget-wide v5, p0, Lcom/facebook/react/uimanager/v0;->o:J

    .line 72
    .line 73
    iput-wide v5, p0, Lcom/facebook/react/uimanager/v0;->w:J

    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    iput-boolean v0, p0, Lcom/facebook/react/uimanager/v0;->n:Z

    .line 77
    .line 78
    const-string v7, "batchedExecutionTime"

    .line 79
    .line 80
    const-wide/32 v5, 0xf4240

    .line 81
    .line 82
    .line 83
    mul-long v9, v1, v5

    .line 84
    .line 85
    const-wide/16 v5, 0x0

    .line 86
    .line 87
    const/4 v8, 0x0

    .line 88
    invoke-static/range {v5 .. v10}, LE6/a;->b(JLjava/lang/String;IJ)V

    .line 89
    .line 90
    .line 91
    const-string v1, "batchedExecutionTime"

    .line 92
    .line 93
    invoke-static {v3, v4, v1, v0}, LE6/a;->g(JLjava/lang/String;I)V

    .line 94
    .line 95
    .line 96
    :cond_2
    iput-wide v3, p0, Lcom/facebook/react/uimanager/v0;->o:J

    .line 97
    .line 98
    return-void

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    :try_start_1
    monitor-exit v1

    .line 102
    return-void

    .line 103
    :goto_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 104
    throw v0
.end method

.method static bridge synthetic a(Lcom/facebook/react/uimanager/v0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/react/uimanager/v0;->m:Z

    return p0
.end method

.method static bridge synthetic b(Lcom/facebook/react/uimanager/v0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/react/uimanager/v0;->n:Z

    return p0
.end method

.method static bridge synthetic c(Lcom/facebook/react/uimanager/v0;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/uimanager/v0;->a:[I

    return-object p0
.end method

.method static bridge synthetic d(Lcom/facebook/react/uimanager/v0;)Lcom/facebook/react/uimanager/F;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/uimanager/v0;->b:Lcom/facebook/react/uimanager/F;

    return-object p0
.end method

.method static bridge synthetic e(Lcom/facebook/react/uimanager/v0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/uimanager/v0;->o:J

    return-wide v0
.end method

.method static bridge synthetic f(Lcom/facebook/react/uimanager/v0;)Ljava/util/ArrayDeque;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/uimanager/v0;->j:Ljava/util/ArrayDeque;

    return-object p0
.end method

.method static bridge synthetic g(Lcom/facebook/react/uimanager/v0;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/uimanager/v0;->d:Ljava/lang/Object;

    return-object p0
.end method

.method static bridge synthetic h(Lcom/facebook/react/uimanager/v0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/uimanager/v0;->q:J

    return-wide v0
.end method

.method static bridge synthetic i(Lcom/facebook/react/uimanager/v0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/uimanager/v0;->p:J

    return-wide v0
.end method

.method static bridge synthetic j(Lcom/facebook/react/uimanager/v0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/uimanager/v0;->s:J

    return-wide v0
.end method

.method static bridge synthetic k(Lcom/facebook/react/uimanager/v0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/uimanager/v0;->t:J

    return-wide v0
.end method

.method static bridge synthetic l(Lcom/facebook/react/uimanager/v0;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/uimanager/v0;->g:Ljava/util/ArrayList;

    return-object p0
.end method

.method static bridge synthetic m(Lcom/facebook/react/uimanager/v0;)Ln6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/uimanager/v0;->k:Ln6/a;

    return-object p0
.end method

.method static bridge synthetic n(Lcom/facebook/react/uimanager/v0;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/react/uimanager/v0;->m:Z

    return-void
.end method

.method static bridge synthetic o(Lcom/facebook/react/uimanager/v0;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/react/uimanager/v0;->o:J

    return-void
.end method

.method static bridge synthetic p(Lcom/facebook/react/uimanager/v0;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/react/uimanager/v0;->q:J

    return-void
.end method

.method static bridge synthetic q(Lcom/facebook/react/uimanager/v0;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/react/uimanager/v0;->p:J

    return-void
.end method

.method static bridge synthetic r(Lcom/facebook/react/uimanager/v0;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/react/uimanager/v0;->s:J

    return-void
.end method

.method static bridge synthetic s(Lcom/facebook/react/uimanager/v0;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/react/uimanager/v0;->r:J

    return-void
.end method

.method static bridge synthetic t(Lcom/facebook/react/uimanager/v0;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/react/uimanager/v0;->u:J

    return-void
.end method

.method static bridge synthetic u(Lcom/facebook/react/uimanager/v0;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/react/uimanager/v0;->t:J

    return-void
.end method

.method static bridge synthetic v(Lcom/facebook/react/uimanager/v0;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/react/uimanager/v0;->x:J

    return-void
.end method

.method static bridge synthetic w(Lcom/facebook/react/uimanager/v0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/v0;->R()V

    return-void
.end method

.method static bridge synthetic x()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/react/uimanager/v0;->A:Ljava/lang/String;

    return-object v0
.end method


# virtual methods
.method public A()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$c;

    .line 4
    .line 5
    const/4 v5, 0x1

    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v2, p0

    .line 10
    invoke-direct/range {v1 .. v6}, Lcom/facebook/react/uimanager/v0$c;-><init>(Lcom/facebook/react/uimanager/v0;IIZZ)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public B(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$d;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/facebook/react/uimanager/v0$d;-><init>(Lcom/facebook/react/uimanager/v0;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;Lcom/facebook/react/uimanager/w0;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public C(Lcom/facebook/react/uimanager/m0;ILjava/lang/String;Lcom/facebook/react/uimanager/Z;)V
    .locals 8

    .line 1
    iget-object v1, p0, Lcom/facebook/react/uimanager/v0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-wide v2, p0, Lcom/facebook/react/uimanager/v0;->y:J

    .line 5
    .line 6
    const-wide/16 v4, 0x1

    .line 7
    .line 8
    add-long/2addr v2, v4

    .line 9
    iput-wide v2, p0, Lcom/facebook/react/uimanager/v0;->y:J

    .line 10
    .line 11
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->j:Ljava/util/ArrayDeque;

    .line 12
    .line 13
    new-instance v2, Lcom/facebook/react/uimanager/v0$e;

    .line 14
    .line 15
    move-object v3, p0

    .line 16
    move-object v4, p1

    .line 17
    move v5, p2

    .line 18
    move-object v6, p3

    .line 19
    move-object v7, p4

    .line 20
    invoke-direct/range {v2 .. v7}, Lcom/facebook/react/uimanager/v0$e;-><init>(Lcom/facebook/react/uimanager/v0;Lcom/facebook/react/uimanager/m0;ILjava/lang/String;Lcom/facebook/react/uimanager/Z;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    monitor-exit v1

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    move-object p1, v0

    .line 30
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1
.end method

.method public D(IILcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/uimanager/v0$f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/facebook/react/uimanager/v0$f;-><init>(Lcom/facebook/react/uimanager/v0;IILcom/facebook/react/bridge/ReadableArray;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/facebook/react/uimanager/v0;->g:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public E(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/uimanager/v0$h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/facebook/react/uimanager/v0$h;-><init>(Lcom/facebook/react/uimanager/v0;ILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/facebook/react/uimanager/v0;->g:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public F(IFFLcom/facebook/react/bridge/Callback;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$j;

    .line 4
    .line 5
    const/4 v7, 0x0

    .line 6
    move-object v2, p0

    .line 7
    move v3, p1

    .line 8
    move v4, p2

    .line 9
    move v5, p3

    .line 10
    move-object v6, p4

    .line 11
    invoke-direct/range {v1 .. v7}, Lcom/facebook/react/uimanager/v0$j;-><init>(Lcom/facebook/react/uimanager/v0;IFFLcom/facebook/react/bridge/Callback;Lcom/facebook/react/uimanager/w0;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public G(I[I[Lcom/facebook/react/uimanager/y0;[I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$k;

    .line 4
    .line 5
    move-object v2, p0

    .line 6
    move v3, p1

    .line 7
    move-object v4, p2

    .line 8
    move-object v5, p3

    .line 9
    move-object v6, p4

    .line 10
    invoke-direct/range {v1 .. v6}, Lcom/facebook/react/uimanager/v0$k;-><init>(Lcom/facebook/react/uimanager/v0;I[I[Lcom/facebook/react/uimanager/y0;[I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public H(ILcom/facebook/react/bridge/Callback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$m;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/facebook/react/uimanager/v0$m;-><init>(Lcom/facebook/react/uimanager/v0;ILcom/facebook/react/bridge/Callback;Lcom/facebook/react/uimanager/w0;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public I(ILcom/facebook/react/bridge/Callback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$l;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/facebook/react/uimanager/v0$l;-><init>(Lcom/facebook/react/uimanager/v0;ILcom/facebook/react/bridge/Callback;Lcom/facebook/react/uimanager/w0;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public J(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$n;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/facebook/react/uimanager/v0$n;-><init>(Lcom/facebook/react/uimanager/v0;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public K(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$o;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/facebook/react/uimanager/v0$o;-><init>(Lcom/facebook/react/uimanager/v0;IILcom/facebook/react/uimanager/w0;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public L(IIZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$c;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v2, p0

    .line 7
    move v3, p1

    .line 8
    move v4, p2

    .line 9
    move v6, p3

    .line 10
    invoke-direct/range {v1 .. v6}, Lcom/facebook/react/uimanager/v0$c;-><init>(Lcom/facebook/react/uimanager/v0;IIZZ)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public M(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$p;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, v2}, Lcom/facebook/react/uimanager/v0$p;-><init>(Lcom/facebook/react/uimanager/v0;ZLcom/facebook/react/uimanager/w0;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public N(Lcom/facebook/react/uimanager/o0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$q;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/facebook/react/uimanager/v0$q;-><init>(Lcom/facebook/react/uimanager/v0;Lcom/facebook/react/uimanager/o0;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public O(ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$u;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lcom/facebook/react/uimanager/v0$u;-><init>(Lcom/facebook/react/uimanager/v0;ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public P(IIIIIILcom/facebook/yoga/h;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$s;

    .line 4
    .line 5
    move-object v2, p0

    .line 6
    move v3, p1

    .line 7
    move v4, p2

    .line 8
    move v5, p3

    .line 9
    move v6, p4

    .line 10
    move v7, p5

    .line 11
    move/from16 v8, p6

    .line 12
    .line 13
    move-object/from16 v9, p7

    .line 14
    .line 15
    invoke-direct/range {v1 .. v9}, Lcom/facebook/react/uimanager/v0$s;-><init>(Lcom/facebook/react/uimanager/v0;IIIIIILcom/facebook/yoga/h;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public Q(ILjava/lang/String;Lcom/facebook/react/uimanager/Z;)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/uimanager/v0;->z:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    add-long/2addr v0, v2

    .line 6
    iput-wide v0, p0, Lcom/facebook/react/uimanager/v0;->z:J

    .line 7
    .line 8
    iget-object p2, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 9
    .line 10
    new-instance v0, Lcom/facebook/react/uimanager/v0$t;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, p1, p3, v1}, Lcom/facebook/react/uimanager/v0$t;-><init>(Lcom/facebook/react/uimanager/v0;ILcom/facebook/react/uimanager/Z;Lcom/facebook/react/uimanager/w0;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method S()Lcom/facebook/react/uimanager/F;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->b:Lcom/facebook/react/uimanager/F;

    .line 2
    .line 3
    return-object v0
.end method

.method public T()Ljava/util/Map;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->p:J

    .line 7
    .line 8
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "CommitStartTime"

    .line 13
    .line 14
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->q:J

    .line 18
    .line 19
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "CommitEndTime"

    .line 24
    .line 25
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->r:J

    .line 29
    .line 30
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-string v2, "LayoutTime"

    .line 35
    .line 36
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->s:J

    .line 40
    .line 41
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const-string v2, "DispatchViewUpdatesTime"

    .line 46
    .line 47
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->t:J

    .line 51
    .line 52
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v2, "RunStartTime"

    .line 57
    .line 58
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->u:J

    .line 62
    .line 63
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const-string v2, "RunEndTime"

    .line 68
    .line 69
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->v:J

    .line 73
    .line 74
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const-string v2, "BatchedExecutionTime"

    .line 79
    .line 80
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->w:J

    .line 84
    .line 85
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    const-string v2, "NonBatchedExecutionTime"

    .line 90
    .line 91
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->x:J

    .line 95
    .line 96
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    const-string v2, "NativeModulesThreadCpuTime"

    .line 101
    .line 102
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->y:J

    .line 106
    .line 107
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    const-string v2, "CreateViewCount"

    .line 112
    .line 113
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    iget-wide v1, p0, Lcom/facebook/react/uimanager/v0;->z:J

    .line 117
    .line 118
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    const-string v2, "UpdatePropsCount"

    .line 123
    .line 124
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    return-object v0
.end method

.method public U()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->g:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method V()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/facebook/react/uimanager/v0;->l:Z

    .line 3
    .line 4
    invoke-static {}, Lcom/facebook/react/modules/core/b;->h()Lcom/facebook/react/modules/core/b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Lcom/facebook/react/modules/core/b$a;->s:Lcom/facebook/react/modules/core/b$a;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/facebook/react/uimanager/v0;->e:Lcom/facebook/react/uimanager/v0$i;

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/modules/core/b;->n(Lcom/facebook/react/modules/core/b$a;Landroid/view/Choreographer$FrameCallback;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/facebook/react/uimanager/v0;->R()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public W(Lcom/facebook/react/uimanager/o0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/uimanager/v0$q;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/facebook/react/uimanager/v0$q;-><init>(Lcom/facebook/react/uimanager/v0;Lcom/facebook/react/uimanager/o0;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {v0, p1, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public X()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/facebook/react/uimanager/v0;->n:Z

    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/facebook/react/uimanager/v0;->p:J

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/facebook/react/uimanager/v0;->y:J

    .line 9
    .line 10
    iput-wide v0, p0, Lcom/facebook/react/uimanager/v0;->z:J

    .line 11
    .line 12
    return-void
.end method

.method Y()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/facebook/react/uimanager/v0;->l:Z

    .line 3
    .line 4
    invoke-static {}, Lcom/facebook/react/modules/core/b;->h()Lcom/facebook/react/modules/core/b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Lcom/facebook/react/modules/core/b$a;->s:Lcom/facebook/react/modules/core/b$a;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/facebook/react/uimanager/v0;->e:Lcom/facebook/react/uimanager/v0$i;

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/modules/core/b;->k(Lcom/facebook/react/modules/core/b$a;Landroid/view/Choreographer$FrameCallback;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public Z(Ln6/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/uimanager/v0;->k:Ln6/a;

    .line 2
    .line 3
    return-void
.end method

.method public y(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0;->b:Lcom/facebook/react/uimanager/F;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/F;->addRootView(ILandroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(IJJ)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    const-string v0, "UIViewOperationQueue.dispatchViewUpdates"

    .line 6
    .line 7
    const-wide/16 v14, 0x0

    .line 8
    .line 9
    invoke-static {v14, v15, v0}, LE6/b;->a(JLjava/lang/String;)LE6/b$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v3, "batchId"

    .line 14
    .line 15
    invoke-virtual {v0, v3, v2}, LE6/b$a;->a(Ljava/lang/String;I)LE6/b$a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LE6/b$a;->c()V

    .line 20
    .line 21
    .line 22
    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v10

    .line 26
    invoke-static {}, Landroid/os/SystemClock;->currentThreadTimeMillis()J

    .line 27
    .line 28
    .line 29
    move-result-wide v12

    .line 30
    iget-object v0, v1, Lcom/facebook/react/uimanager/v0;->g:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/4 v3, 0x0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    iget-object v0, v1, Lcom/facebook/react/uimanager/v0;->g:Ljava/util/ArrayList;

    .line 40
    .line 41
    new-instance v4, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v4, v1, Lcom/facebook/react/uimanager/v0;->g:Ljava/util/ArrayList;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :cond_0
    move-object v0, v3

    .line 53
    :goto_0
    iget-object v4, v1, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-nez v4, :cond_1

    .line 60
    .line 61
    iget-object v4, v1, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 62
    .line 63
    new-instance v5, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object v5, v1, Lcom/facebook/react/uimanager/v0;->h:Ljava/util/ArrayList;

    .line 69
    .line 70
    move-object v5, v4

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    move-object v5, v3

    .line 73
    :goto_1
    iget-object v4, v1, Lcom/facebook/react/uimanager/v0;->d:Ljava/lang/Object;

    .line 74
    .line 75
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    :try_start_1
    iget-object v6, v1, Lcom/facebook/react/uimanager/v0;->j:Ljava/util/ArrayDeque;

    .line 77
    .line 78
    invoke-virtual {v6}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    if-nez v6, :cond_2

    .line 83
    .line 84
    iget-object v3, v1, Lcom/facebook/react/uimanager/v0;->j:Ljava/util/ArrayDeque;

    .line 85
    .line 86
    new-instance v6, Ljava/util/ArrayDeque;

    .line 87
    .line 88
    invoke-direct {v6}, Ljava/util/ArrayDeque;-><init>()V

    .line 89
    .line 90
    .line 91
    iput-object v6, v1, Lcom/facebook/react/uimanager/v0;->j:Ljava/util/ArrayDeque;

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :catchall_1
    move-exception v0

    .line 95
    goto :goto_3

    .line 96
    :cond_2
    :goto_2
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 97
    :try_start_2
    iget-object v4, v1, Lcom/facebook/react/uimanager/v0;->k:Ln6/a;

    .line 98
    .line 99
    if-eqz v4, :cond_3

    .line 100
    .line 101
    invoke-interface {v4}, Ln6/a;->b()V

    .line 102
    .line 103
    .line 104
    :cond_3
    move-object v4, v3

    .line 105
    move-object v3, v0

    .line 106
    new-instance v0, Lcom/facebook/react/uimanager/v0$a;

    .line 107
    .line 108
    move-wide/from16 v6, p2

    .line 109
    .line 110
    move-wide/from16 v8, p4

    .line 111
    .line 112
    invoke-direct/range {v0 .. v13}, Lcom/facebook/react/uimanager/v0$a;-><init>(Lcom/facebook/react/uimanager/v0;ILjava/util/ArrayList;Ljava/util/ArrayDeque;Ljava/util/ArrayList;JJJJ)V

    .line 113
    .line 114
    .line 115
    const-string v3, "acquiring mDispatchRunnablesLock"

    .line 116
    .line 117
    invoke-static {v14, v15, v3}, LE6/b;->a(JLjava/lang/String;)LE6/b$a;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    const-string v4, "batchId"

    .line 122
    .line 123
    invoke-virtual {v3, v4, v2}, LE6/b$a;->a(Ljava/lang/String;I)LE6/b$a;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v2}, LE6/b$a;->c()V

    .line 128
    .line 129
    .line 130
    iget-object v2, v1, Lcom/facebook/react/uimanager/v0;->c:Ljava/lang/Object;

    .line 131
    .line 132
    monitor-enter v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 133
    :try_start_3
    invoke-static {v14, v15}, LE6/a;->i(J)V

    .line 134
    .line 135
    .line 136
    iget-object v3, v1, Lcom/facebook/react/uimanager/v0;->i:Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 142
    :try_start_4
    iget-boolean v0, v1, Lcom/facebook/react/uimanager/v0;->l:Z

    .line 143
    .line 144
    if-nez v0, :cond_4

    .line 145
    .line 146
    new-instance v0, Lcom/facebook/react/uimanager/v0$b;

    .line 147
    .line 148
    iget-object v2, v1, Lcom/facebook/react/uimanager/v0;->f:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 149
    .line 150
    invoke-direct {v0, v1, v2}, Lcom/facebook/react/uimanager/v0$b;-><init>(Lcom/facebook/react/uimanager/v0;Lcom/facebook/react/bridge/ReactContext;)V

    .line 151
    .line 152
    .line 153
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 154
    .line 155
    .line 156
    :cond_4
    invoke-static {v14, v15}, LE6/a;->i(J)V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :catchall_2
    move-exception v0

    .line 161
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 162
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 163
    :goto_3
    :try_start_7
    monitor-exit v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 164
    :try_start_8
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 165
    :goto_4
    invoke-static {v14, v15}, LE6/a;->i(J)V

    .line 166
    .line 167
    .line 168
    throw v0
.end method
