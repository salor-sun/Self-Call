.class Lqb/q;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# instance fields
.field private final q:LEb/n;

.field private final r:Lrb/e;


# direct methods
.method public constructor <init>(LEb/n;Lrb/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqb/q;->q:LEb/n;

    .line 5
    .line 6
    iput-object p2, p0, Lqb/q;->r:Lrb/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lqb/q;->q:LEb/n;

    .line 2
    .line 3
    iget-object v1, p0, Lqb/q;->r:Lrb/e;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lqb/u;->k(LEb/n;Lrb/e;)Lrb/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
