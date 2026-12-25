.class public abstract LZ1/p0;
.super LZ1/h;
.source "SourceFile"


# static fields
.field private static final B:Ljava/lang/Void;


# instance fields
.field protected final A:LZ1/D;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method protected constructor <init>(LZ1/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ1/h;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ1/p0;->A:LZ1/D;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected final E(LI1/B;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, LZ1/h;->E(LI1/B;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LZ1/p0;->W()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method protected bridge synthetic I(Ljava/lang/Object;LZ1/D$b;)LZ1/D$b;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LZ1/p0;->O(Ljava/lang/Void;LZ1/D$b;)LZ1/D$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method protected bridge synthetic J(Ljava/lang/Object;JLZ1/D$b;)J
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LZ1/p0;->Q(Ljava/lang/Void;JLZ1/D$b;)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method protected bridge synthetic K(Ljava/lang/Object;I)I
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LZ1/p0;->S(Ljava/lang/Void;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected bridge synthetic L(Ljava/lang/Object;LZ1/D;LD1/V;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LZ1/p0;->U(Ljava/lang/Void;LZ1/D;LD1/V;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected N(LZ1/D$b;)LZ1/D$b;
    .locals 0

    .line 1
    return-object p1
.end method

.method protected final O(Ljava/lang/Void;LZ1/D$b;)LZ1/D$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, LZ1/p0;->N(LZ1/D$b;)LZ1/D$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected P(JLZ1/D$b;)J
    .locals 0

    .line 1
    return-wide p1
.end method

.method protected final Q(Ljava/lang/Void;JLZ1/D$b;)J
    .locals 0

    .line 1
    invoke-virtual {p0, p2, p3, p4}, LZ1/p0;->P(JLZ1/D$b;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method protected R(I)I
    .locals 0

    .line 1
    return p1
.end method

.method protected final S(Ljava/lang/Void;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, LZ1/p0;->R(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method protected abstract T(LD1/V;)V
.end method

.method protected final U(Ljava/lang/Void;LZ1/D;LD1/V;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p3}, LZ1/p0;->T(LD1/V;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method protected final V()V
    .locals 2

    .line 1
    sget-object v0, LZ1/p0;->B:Ljava/lang/Void;

    .line 2
    .line 3
    iget-object v1, p0, LZ1/p0;->A:LZ1/D;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, LZ1/h;->M(Ljava/lang/Object;LZ1/D;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method protected W()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LZ1/p0;->V()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b(LD1/A;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/p0;->A:LZ1/D;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LZ1/D;->b(LD1/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f()LD1/A;
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/p0;->A:LZ1/D;

    .line 2
    .line 3
    invoke-interface {v0}, LZ1/D;->f()LD1/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/p0;->A:LZ1/D;

    .line 2
    .line 3
    invoke-interface {v0}, LZ1/D;->m()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public o()LD1/V;
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/p0;->A:LZ1/D;

    .line 2
    .line 3
    invoke-interface {v0}, LZ1/D;->o()LD1/V;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
