.class Lub/D;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final q:Lub/F;


# direct methods
.method public constructor <init>(Lub/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lub/D;->q:Lub/F;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lub/D;->q:Lub/F;

    .line 2
    .line 3
    check-cast p1, LQb/c;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lub/F;->J0(Lub/F;LQb/c;)Lrb/V;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
