.class final Lexpo/modules/medialibrary/next/objects/album/Album$d;
.super LSa/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/medialibrary/next/objects/album/Album;->o0(LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field synthetic t:Ljava/lang/Object;

.field final synthetic u:Lexpo/modules/medialibrary/next/objects/album/Album;

.field v:I


# direct methods
.method constructor <init>(Lexpo/modules/medialibrary/next/objects/album/Album;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$d;->u:Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LSa/d;-><init>(LQa/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$d;->t:Ljava/lang/Object;

    iget p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$d;->v:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$d;->v:I

    iget-object p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$d;->u:Lexpo/modules/medialibrary/next/objects/album/Album;

    invoke-virtual {p1, p0}, Lexpo/modules/medialibrary/next/objects/album/Album;->o0(LQa/e;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, LAa/b;->a(Ljava/lang/String;)LAa/b;

    move-result-object p1

    return-object p1
.end method
