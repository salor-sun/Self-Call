.class LIb/x;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final q:LJb/F;


# direct methods
.method public constructor <init>(LJb/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIb/x;->q:LJb/F;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LIb/x;->q:LJb/F;

    .line 2
    .line 3
    check-cast p1, LIb/n0$a$a;

    .line 4
    .line 5
    invoke-static {v0, p1}, LIb/f0;->T(LJb/F;LIb/n0$a$a;)LMa/D;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
