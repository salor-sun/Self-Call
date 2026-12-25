.class Lb8/u$c;
.super Lb8/u;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb8/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "c"
.end annotation


# instance fields
.field final transient s:I

.field final transient t:I

.field final synthetic u:Lb8/u;


# direct methods
.method constructor <init>(Lb8/u;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb8/u$c;->u:Lb8/u;

    .line 2
    .line 3
    invoke-direct {p0}, Lb8/u;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lb8/u$c;->s:I

    .line 7
    .line 8
    iput p3, p0, Lb8/u$c;->t:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public O(II)Lb8/u;
    .locals 2

    .line 1
    iget v0, p0, Lb8/u$c;->t:I

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, La8/l;->n(III)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lb8/u$c;->u:Lb8/u;

    .line 7
    .line 8
    iget v1, p0, Lb8/u$c;->s:I

    .line 9
    .line 10
    add-int/2addr p1, v1

    .line 11
    add-int/2addr p2, v1

    .line 12
    invoke-virtual {v0, p1, p2}, Lb8/u;->O(II)Lb8/u;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method f()[Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/u$c;->u:Lb8/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb8/s;->f()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public get(I)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lb8/u$c;->t:I

    .line 2
    .line 3
    invoke-static {p1, v0}, La8/l;->h(II)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lb8/u$c;->u:Lb8/u;

    .line 7
    .line 8
    iget v1, p0, Lb8/u$c;->s:I

    .line 9
    .line 10
    add-int/2addr p1, v1

    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public bridge synthetic iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    invoke-super {p0}, Lb8/u;->p()Lb8/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method j()I
    .locals 2

    .line 1
    iget-object v0, p0, Lb8/u$c;->u:Lb8/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb8/s;->n()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lb8/u$c;->s:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    iget v1, p0, Lb8/u$c;->t:I

    .line 11
    .line 12
    add-int/2addr v0, v1

    .line 13
    return v0
.end method

.method public bridge synthetic listIterator()Ljava/util/ListIterator;
    .locals 1

    .line 1
    invoke-super {p0}, Lb8/u;->C()Lb8/Z;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic listIterator(I)Ljava/util/ListIterator;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lb8/u;->E(I)Lb8/Z;

    move-result-object p1

    return-object p1
.end method

.method n()I
    .locals 2

    .line 1
    iget-object v0, p0, Lb8/u$c;->u:Lb8/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb8/s;->n()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lb8/u$c;->s:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method o()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lb8/u$c;->t:I

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lb8/u$c;->O(II)Lb8/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
