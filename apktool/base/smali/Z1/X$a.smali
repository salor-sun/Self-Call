.class LZ1/X$a;
.super LZ1/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ1/X;->I()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic f:LZ1/X;


# direct methods
.method constructor <init>(LZ1/X;LD1/V;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ1/X$a;->f:LZ1/X;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LZ1/w;-><init>(LD1/V;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public k(ILD1/V$b;Z)LD1/V$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, LZ1/w;->k(ILD1/V$b;Z)LD1/V$b;

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p2, LD1/V$b;->f:Z

    .line 6
    .line 7
    return-object p2
.end method

.method public s(ILD1/V$d;J)LD1/V$d;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, LZ1/w;->s(ILD1/V$d;J)LD1/V$d;

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p2, LD1/V$d;->k:Z

    .line 6
    .line 7
    return-object p2
.end method
