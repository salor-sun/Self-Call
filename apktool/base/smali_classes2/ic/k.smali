.class Lic/k;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final q:Lic/p;


# direct methods
.method public constructor <init>(Lic/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lic/k;->q:Lic/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lic/k;->q:Lic/p;

    .line 2
    .line 3
    check-cast p1, Lic/v0;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lic/p;->i(Lic/p;Lic/v0;)Ljava/lang/Iterable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
