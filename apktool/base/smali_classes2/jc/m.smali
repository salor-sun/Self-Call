.class Ljc/m;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# instance fields
.field private final q:Ljc/n;

.field private final r:Ljc/g;


# direct methods
.method public constructor <init>(Ljc/n;Ljc/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljc/m;->q:Ljc/n;

    .line 5
    .line 6
    iput-object p2, p0, Ljc/m;->r:Ljc/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ljc/m;->q:Ljc/n;

    .line 2
    .line 3
    iget-object v1, p0, Ljc/m;->r:Ljc/g;

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljc/n;->h(Ljc/n;Ljc/g;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
