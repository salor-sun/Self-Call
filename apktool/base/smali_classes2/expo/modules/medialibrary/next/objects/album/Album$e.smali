.class final Lexpo/modules/medialibrary/next/objects/album/Album$e;
.super LSa/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/medialibrary/next/objects/album/Album;->p0(LQa/e;)Ljava/lang/Object;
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
    iput-object p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$e;->u:Lexpo/modules/medialibrary/next/objects/album/Album;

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
    iput-object p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$e;->t:Ljava/lang/Object;

    iget p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$e;->v:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$e;->v:I

    iget-object p1, p0, Lexpo/modules/medialibrary/next/objects/album/Album$e;->u:Lexpo/modules/medialibrary/next/objects/album/Album;

    invoke-virtual {p1, p0}, Lexpo/modules/medialibrary/next/objects/album/Album;->p0(LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
