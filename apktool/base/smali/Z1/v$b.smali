.class public final LZ1/v$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ1/D$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ1/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final c:J


# direct methods
.method public constructor <init>(JLZ1/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LZ1/v$b;->c:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d(LQ1/w;)LZ1/D$a;
    .locals 0

    .line 1
    return-object p0
.end method

.method public e(Ld2/k;)LZ1/D$a;
    .locals 0

    .line 1
    return-object p0
.end method

.method public bridge synthetic f(LD1/A;)LZ1/D;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ1/v$b;->g(LD1/A;)LZ1/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public g(LD1/A;)LZ1/v;
    .locals 6

    .line 1
    new-instance v0, LZ1/v;

    .line 2
    .line 3
    iget-wide v2, p0, LZ1/v$b;->c:J

    .line 4
    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x0

    .line 7
    move-object v1, p1

    .line 8
    invoke-direct/range {v0 .. v5}, LZ1/v;-><init>(LD1/A;JLZ1/t;LZ1/v$a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
