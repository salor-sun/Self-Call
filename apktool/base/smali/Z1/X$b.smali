.class public final LZ1/X$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ1/M;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ1/X;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final c:LI1/f$a;

.field private d:LZ1/Q$a;

.field private e:LQ1/w;

.field private f:Ld2/k;

.field private g:I

.field private h:La8/q;

.field private i:I

.field private j:LD1/v;


# direct methods
.method public constructor <init>(LI1/f$a;)V
    .locals 1

    .line 1
    new-instance v0, Lh2/m;

    invoke-direct {v0}, Lh2/m;-><init>()V

    invoke-direct {p0, p1, v0}, LZ1/X$b;-><init>(LI1/f$a;Lh2/u;)V

    return-void
.end method

.method public constructor <init>(LI1/f$a;LZ1/Q$a;)V
    .locals 6

    .line 3
    new-instance v3, LQ1/l;

    invoke-direct {v3}, LQ1/l;-><init>()V

    new-instance v4, Ld2/j;

    invoke-direct {v4}, Ld2/j;-><init>()V

    const/high16 v5, 0x100000

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, LZ1/X$b;-><init>(LI1/f$a;LZ1/Q$a;LQ1/w;Ld2/k;I)V

    return-void
.end method

.method public constructor <init>(LI1/f$a;LZ1/Q$a;LQ1/w;Ld2/k;I)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LZ1/X$b;->c:LI1/f$a;

    .line 6
    iput-object p2, p0, LZ1/X$b;->d:LZ1/Q$a;

    .line 7
    iput-object p3, p0, LZ1/X$b;->e:LQ1/w;

    .line 8
    iput-object p4, p0, LZ1/X$b;->f:Ld2/k;

    .line 9
    iput p5, p0, LZ1/X$b;->g:I

    return-void
.end method

.method public constructor <init>(LI1/f$a;Lh2/u;)V
    .locals 1

    .line 2
    new-instance v0, LZ1/Y;

    invoke-direct {v0, p2}, LZ1/Y;-><init>(Lh2/u;)V

    invoke-direct {p0, p1, v0}, LZ1/X$b;-><init>(LI1/f$a;LZ1/Q$a;)V

    return-void
.end method

.method public static synthetic g(Lh2/u;LM1/K1;)LZ1/Q;
    .locals 0

    .line 1
    new-instance p1, LZ1/d;

    .line 2
    .line 3
    invoke-direct {p1, p0}, LZ1/d;-><init>(Lh2/u;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method


# virtual methods
.method public bridge synthetic d(LQ1/w;)LZ1/D$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ1/X$b;->j(LQ1/w;)LZ1/X$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(Ld2/k;)LZ1/D$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ1/X$b;->k(Ld2/k;)LZ1/X$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic f(LD1/A;)LZ1/D;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ1/X$b;->h(LD1/A;)LZ1/X;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public h(LD1/A;)LZ1/X;
    .locals 12

    .line 1
    iget-object v0, p1, LD1/A;->b:LD1/A$h;

    .line 2
    .line 3
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v1, LZ1/X;

    .line 7
    .line 8
    iget-object v3, p0, LZ1/X$b;->c:LI1/f$a;

    .line 9
    .line 10
    iget-object v4, p0, LZ1/X$b;->d:LZ1/Q$a;

    .line 11
    .line 12
    iget-object v0, p0, LZ1/X$b;->e:LQ1/w;

    .line 13
    .line 14
    invoke-interface {v0, p1}, LQ1/w;->a(LD1/A;)LQ1/u;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    iget-object v6, p0, LZ1/X$b;->f:Ld2/k;

    .line 19
    .line 20
    iget v7, p0, LZ1/X$b;->g:I

    .line 21
    .line 22
    iget v8, p0, LZ1/X$b;->i:I

    .line 23
    .line 24
    iget-object v9, p0, LZ1/X$b;->j:LD1/v;

    .line 25
    .line 26
    iget-object v10, p0, LZ1/X$b;->h:La8/q;

    .line 27
    .line 28
    const/4 v11, 0x0

    .line 29
    move-object v2, p1

    .line 30
    invoke-direct/range {v1 .. v11}, LZ1/X;-><init>(LD1/A;LI1/f$a;LZ1/Q$a;LQ1/u;Ld2/k;IILD1/v;La8/q;LZ1/X$a;)V

    .line 31
    .line 32
    .line 33
    return-object v1
.end method

.method i(ILD1/v;)LZ1/X$b;
    .locals 0

    .line 1
    iput p1, p0, LZ1/X$b;->i:I

    .line 2
    .line 3
    invoke-static {p2}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LD1/v;

    .line 8
    .line 9
    iput-object p1, p0, LZ1/X$b;->j:LD1/v;

    .line 10
    .line 11
    return-object p0
.end method

.method public j(LQ1/w;)LZ1/X$b;
    .locals 1

    .line 1
    const-string v0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."

    .line 2
    .line 3
    invoke-static {p1, v0}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LQ1/w;

    .line 8
    .line 9
    iput-object p1, p0, LZ1/X$b;->e:LQ1/w;

    .line 10
    .line 11
    return-object p0
.end method

.method public k(Ld2/k;)LZ1/X$b;
    .locals 1

    .line 1
    const-string v0, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior."

    .line 2
    .line 3
    invoke-static {p1, v0}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ld2/k;

    .line 8
    .line 9
    iput-object p1, p0, LZ1/X$b;->f:Ld2/k;

    .line 10
    .line 11
    return-object p0
.end method
