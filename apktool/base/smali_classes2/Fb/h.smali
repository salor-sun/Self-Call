.class LFb/h;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final q:Lrb/e;

.field private final r:LFb/i;

.field private final s:Lic/d0;

.field private final t:LFb/a;


# direct methods
.method public constructor <init>(Lrb/e;LFb/i;Lic/d0;LFb/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LFb/h;->q:Lrb/e;

    .line 5
    .line 6
    iput-object p2, p0, LFb/h;->r:LFb/i;

    .line 7
    .line 8
    iput-object p3, p0, LFb/h;->s:Lic/d0;

    .line 9
    .line 10
    iput-object p4, p0, LFb/h;->t:LFb/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LFb/h;->q:Lrb/e;

    .line 2
    .line 3
    iget-object v1, p0, LFb/h;->r:LFb/i;

    .line 4
    .line 5
    iget-object v2, p0, LFb/h;->s:Lic/d0;

    .line 6
    .line 7
    iget-object v3, p0, LFb/h;->t:LFb/a;

    .line 8
    .line 9
    check-cast p1, Ljc/g;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, p1}, LFb/i;->i(Lrb/e;LFb/i;Lic/d0;LFb/a;Ljc/g;)Lic/d0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
