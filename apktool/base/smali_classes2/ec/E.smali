.class Lec/E;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# instance fields
.field private final q:Lec/K;

.field private final r:LSb/p;

.field private final s:Lec/d;


# direct methods
.method public constructor <init>(Lec/K;LSb/p;Lec/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lec/E;->q:Lec/K;

    .line 5
    .line 6
    iput-object p2, p0, Lec/E;->r:LSb/p;

    .line 7
    .line 8
    iput-object p3, p0, Lec/E;->s:Lec/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lec/E;->q:Lec/K;

    .line 2
    .line 3
    iget-object v1, p0, Lec/E;->r:LSb/p;

    .line 4
    .line 5
    iget-object v2, p0, Lec/E;->s:Lec/d;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lec/K;->c(Lec/K;LSb/p;Lec/d;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
