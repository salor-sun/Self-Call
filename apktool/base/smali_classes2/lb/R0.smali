.class Llb/R0;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# instance fields
.field private final q:Llb/U0;

.field private final r:Lab/a;


# direct methods
.method public constructor <init>(Llb/U0;Lab/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Llb/R0;->q:Llb/U0;

    .line 5
    .line 6
    iput-object p2, p0, Llb/R0;->r:Lab/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Llb/R0;->q:Llb/U0;

    .line 2
    .line 3
    iget-object v1, p0, Llb/R0;->r:Lab/a;

    .line 4
    .line 5
    invoke-static {v0, v1}, Llb/U0;->g(Llb/U0;Lab/a;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
