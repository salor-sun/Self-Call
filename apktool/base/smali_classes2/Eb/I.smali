.class LEb/I;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# instance fields
.field private final q:LEb/U;

.field private final r:LHb/n;

.field private final s:Lbb/D;


# direct methods
.method public constructor <init>(LEb/U;LHb/n;Lbb/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LEb/I;->q:LEb/U;

    .line 5
    .line 6
    iput-object p2, p0, LEb/I;->r:LHb/n;

    .line 7
    .line 8
    iput-object p3, p0, LEb/I;->s:Lbb/D;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LEb/I;->q:LEb/U;

    .line 2
    .line 3
    iget-object v1, p0, LEb/I;->r:LHb/n;

    .line 4
    .line 5
    iget-object v2, p0, LEb/I;->s:Lbb/D;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, LEb/U;->j(LEb/U;LHb/n;Lbb/D;)Lhc/j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
