.class Lgc/K;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# instance fields
.field private final q:Lgc/w$c;

.field private final r:Lgc/w;


# direct methods
.method public constructor <init>(Lgc/w$c;Lgc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgc/K;->q:Lgc/w$c;

    .line 5
    .line 6
    iput-object p2, p0, Lgc/K;->r:Lgc/w;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lgc/K;->q:Lgc/w$c;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/K;->r:Lgc/w;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lgc/w$c;->k(Lgc/w$c;Lgc/w;)Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
