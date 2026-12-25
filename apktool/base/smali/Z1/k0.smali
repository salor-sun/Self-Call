.class public final LZ1/k0;
.super LZ1/w;
.source "SourceFile"


# instance fields
.field private final f:LD1/A;


# direct methods
.method public constructor <init>(LD1/V;LD1/A;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LZ1/w;-><init>(LD1/V;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LZ1/k0;->f:LD1/A;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public s(ILD1/V$d;J)LD1/V$d;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, LZ1/w;->s(ILD1/V$d;J)LD1/V$d;

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LZ1/k0;->f:LD1/A;

    .line 5
    .line 6
    iput-object p1, p2, LD1/V$d;->c:LD1/A;

    .line 7
    .line 8
    iget-object p1, p1, LD1/A;->b:LD1/A$h;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p1, LD1/A$h;->i:Ljava/lang/Object;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    iput-object p1, p2, LD1/V$d;->b:Ljava/lang/Object;

    .line 17
    .line 18
    return-object p2
.end method
