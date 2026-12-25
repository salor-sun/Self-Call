.class public abstract LK1/g;
.super LK1/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK1/g$a;
    }
.end annotation


# instance fields
.field public r:J

.field public s:I

.field public t:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LK1/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public l()V
    .locals 2

    .line 1
    invoke-super {p0}, LK1/a;->l()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, LK1/g;->r:J

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, LK1/g;->s:I

    .line 10
    .line 11
    iput-boolean v0, p0, LK1/g;->t:Z

    .line 12
    .line 13
    return-void
.end method

.method public abstract x()V
.end method
