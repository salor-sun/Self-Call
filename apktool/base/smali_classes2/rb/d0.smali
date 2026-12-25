.class Lrb/d0;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# instance fields
.field private final q:Lrb/f0;


# direct methods
.method public constructor <init>(Lrb/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lrb/d0;->q:Lrb/f0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lrb/d0;->q:Lrb/f0;

    .line 2
    .line 3
    invoke-static {v0}, Lrb/f0;->a(Lrb/f0;)Lbc/k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
