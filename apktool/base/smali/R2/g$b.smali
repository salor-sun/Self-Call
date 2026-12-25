.class final LR2/g$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR2/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LR2/N6;

.field public final c:Ljava/util/Deque;

.field public d:LR2/P6;

.field public e:LD1/N$b;

.field public f:LD1/N$b;

.field public g:Z

.field public h:LD1/N$b;

.field public i:LD1/L;

.field public j:LR2/H6;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LR2/N6;LR2/P6;LD1/N$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR2/g$b;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LR2/g$b;->b:LR2/N6;

    .line 7
    .line 8
    iput-object p3, p0, LR2/g$b;->d:LR2/P6;

    .line 9
    .line 10
    iput-object p4, p0, LR2/g$b;->e:LD1/N$b;

    .line 11
    .line 12
    new-instance p1, Ljava/util/ArrayDeque;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LR2/g$b;->c:Ljava/util/Deque;

    .line 18
    .line 19
    sget-object p1, LD1/N$b;->b:LD1/N$b;

    .line 20
    .line 21
    iput-object p1, p0, LR2/g$b;->h:LD1/N$b;

    .line 22
    .line 23
    return-void
.end method
