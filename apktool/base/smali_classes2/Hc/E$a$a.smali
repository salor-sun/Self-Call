.class public final LHc/E$a$a;
.super LHc/E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LHc/E$a;->b(LWc/j;LHc/x;J)LHc/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic r:LHc/x;

.field final synthetic s:J

.field final synthetic t:LWc/j;


# direct methods
.method constructor <init>(LHc/x;JLWc/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LHc/E$a$a;->r:LHc/x;

    .line 2
    .line 3
    iput-wide p2, p0, LHc/E$a$a;->s:J

    .line 4
    .line 5
    iput-object p4, p0, LHc/E$a$a;->t:LWc/j;

    .line 6
    .line 7
    invoke-direct {p0}, LHc/E;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public P0()LWc/j;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/E$a$a;->t:LWc/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()J
    .locals 2

    .line 1
    iget-wide v0, p0, LHc/E$a$a;->s:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public m()LHc/x;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/E$a$a;->r:LHc/x;

    .line 2
    .line 3
    return-object v0
.end method
