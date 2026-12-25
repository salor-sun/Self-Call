.class public final Le6/h;
.super LHc/E;
.source "SourceFile"


# instance fields
.field private final r:LHc/E;

.field private final s:Le6/f;

.field private t:LWc/j;

.field private u:J


# direct methods
.method public constructor <init>(LHc/E;Le6/f;)V
    .locals 1

    .line 1
    const-string v0, "responseBody"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "progressListener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, LHc/E;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Le6/h;->r:LHc/E;

    .line 15
    .line 16
    iput-object p2, p0, Le6/h;->s:Le6/f;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic B(Le6/h;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Le6/h;->u:J

    .line 2
    .line 3
    return-void
.end method

.method private final E(LWc/a0;)LWc/a0;
    .locals 1

    .line 1
    new-instance v0, Le6/h$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Le6/h$a;-><init>(LWc/a0;Le6/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final synthetic s(Le6/h;)Le6/f;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/h;->s:Le6/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic u(Le6/h;)LHc/E;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/h;->r:LHc/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic z(Le6/h;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Le6/h;->u:J

    .line 2
    .line 3
    return-wide v0
.end method


# virtual methods
.method public final J()J
    .locals 2

    .line 1
    iget-wide v0, p0, Le6/h;->u:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public P0()LWc/j;
    .locals 2

    .line 1
    iget-object v0, p0, Le6/h;->t:LWc/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LWc/c;->a()LWc/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Le6/h;->r:LHc/E;

    .line 10
    .line 11
    invoke-virtual {v1}, LHc/E;->P0()LWc/j;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {p0, v1}, Le6/h;->E(LWc/a0;)LWc/a0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, LWc/b;->b(LWc/a0;)LWc/j;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Le6/h;->t:LWc/j;

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Le6/h;->t:LWc/j;

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    const-string v0, "bufferedSource"

    .line 30
    .line 31
    invoke-static {v0}, Lbb/n;->t(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    :cond_1
    return-object v0
.end method

.method public j()J
    .locals 2

    .line 1
    iget-object v0, p0, Le6/h;->r:LHc/E;

    .line 2
    .line 3
    invoke-virtual {v0}, LHc/E;->j()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public m()LHc/x;
    .locals 1

    .line 1
    iget-object v0, p0, Le6/h;->r:LHc/E;

    .line 2
    .line 3
    invoke-virtual {v0}, LHc/E;->m()LHc/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
