.class final Lp9/m$d;
.super LHc/E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp9/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "d"
.end annotation


# instance fields
.field private final r:LHc/E;

.field private final s:Lp9/m$c;

.field private t:LWc/j;


# direct methods
.method public constructor <init>(LHc/E;Lp9/m$c;)V
    .locals 1

    .line 1
    const-string v0, "progressListener"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LHc/E;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lp9/m$d;->r:LHc/E;

    .line 10
    .line 11
    iput-object p2, p0, Lp9/m$d;->s:Lp9/m$c;

    .line 12
    .line 13
    return-void
.end method

.method public static final synthetic s(Lp9/m$d;)Lp9/m$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lp9/m$d;->s:Lp9/m$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic u(Lp9/m$d;)LHc/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lp9/m$d;->r:LHc/E;

    .line 2
    .line 3
    return-object p0
.end method

.method private final z(LWc/a0;)LWc/a0;
    .locals 1

    .line 1
    new-instance v0, Lp9/m$d$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lp9/m$d$a;-><init>(LWc/a0;Lp9/m$d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public P0()LWc/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lp9/m$d;->t:LWc/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lp9/m$d;->r:LHc/E;

    .line 6
    .line 7
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, LHc/E;->P0()LWc/j;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-direct {p0, v0}, Lp9/m$d;->z(LWc/a0;)LWc/a0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, LWc/K;->d(LWc/a0;)LWc/j;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_0
    return-object v0
.end method

.method public j()J
    .locals 2

    .line 1
    iget-object v0, p0, Lp9/m$d;->r:LHc/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LHc/E;->j()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0

    .line 10
    :cond_0
    const-wide/16 v0, -0x1

    .line 11
    .line 12
    return-wide v0
.end method

.method public m()LHc/x;
    .locals 1

    .line 1
    iget-object v0, p0, Lp9/m$d;->r:LHc/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LHc/E;->m()LHc/x;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method
