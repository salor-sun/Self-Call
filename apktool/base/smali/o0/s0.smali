.class final Lo0/s0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/o0;


# instance fields
.field private q:Lm0/t;

.field private final r:Lo0/S;


# direct methods
.method public constructor <init>(Lm0/t;Lo0/S;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo0/s0;->q:Lm0/t;

    .line 5
    .line 6
    iput-object p2, p0, Lo0/s0;->r:Lo0/S;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Lo0/S;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/s0;->r:Lo0/S;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lm0/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/s0;->q:Lm0/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c(Lm0/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/s0;->q:Lm0/t;

    .line 2
    .line 3
    return-void
.end method

.method public y0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/s0;->r:Lo0/S;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/S;->v()Lm0/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lm0/i;->a()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method
