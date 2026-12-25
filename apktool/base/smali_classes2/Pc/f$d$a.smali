.class public final LPc/f$d$a;
.super LLc/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LPc/f$d;->o(ZLPc/m;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic e:LPc/f;

.field final synthetic f:Lbb/D;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLPc/f;Lbb/D;)V
    .locals 0

    .line 1
    iput-object p3, p0, LPc/f$d$a;->e:LPc/f;

    .line 2
    .line 3
    iput-object p4, p0, LPc/f$d$a;->f:Lbb/D;

    .line 4
    .line 5
    invoke-direct {p0, p1, p2}, LLc/a;-><init>(Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public f()J
    .locals 3

    .line 1
    iget-object v0, p0, LPc/f$d$a;->e:LPc/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LPc/f;->r0()LPc/f$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LPc/f$d$a;->e:LPc/f;

    .line 8
    .line 9
    iget-object v2, p0, LPc/f$d$a;->f:Lbb/D;

    .line 10
    .line 11
    iget-object v2, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, LPc/m;

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, LPc/f$c;->a(LPc/f;LPc/m;)V

    .line 16
    .line 17
    .line 18
    const-wide/16 v0, -0x1

    .line 19
    .line 20
    return-wide v0
.end method
