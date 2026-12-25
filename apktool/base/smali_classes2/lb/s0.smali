.class Llb/s0;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# instance fields
.field private final q:Llb/v0$a;

.field private final r:Llb/v0;


# direct methods
.method public constructor <init>(Llb/v0$a;Llb/v0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Llb/s0;->q:Llb/v0$a;

    .line 5
    .line 6
    iput-object p2, p0, Llb/s0;->r:Llb/v0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Llb/s0;->q:Llb/v0$a;

    .line 2
    .line 3
    iget-object v1, p0, Llb/s0;->r:Llb/v0;

    .line 4
    .line 5
    invoke-static {v0, v1}, Llb/v0$a;->f(Llb/v0$a;Llb/v0;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
