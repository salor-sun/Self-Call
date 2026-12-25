.class Llb/I0;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# instance fields
.field private final q:Llb/K0;


# direct methods
.method public constructor <init>(Llb/K0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Llb/I0;->q:Llb/K0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Llb/I0;->q:Llb/K0;

    .line 2
    .line 3
    invoke-static {v0}, Llb/K0;->l0(Llb/K0;)Ljava/lang/reflect/Field;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
