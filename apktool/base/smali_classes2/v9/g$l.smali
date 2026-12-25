.class final Lv9/g$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv9/g;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# static fields
.field public static final q:Lv9/g$l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lv9/g$l;

    .line 2
    .line 3
    invoke-direct {v0}, Lv9/g$l;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lv9/g$l;->q:Lv9/g$l;

    .line 7
    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lexpo/modules/image/ExpoImageViewWrapper;Lexpo/modules/image/records/ContentPosition;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    sget-object p2, Lexpo/modules/image/records/ContentPosition;->Companion:Lexpo/modules/image/records/ContentPosition$a;

    .line 9
    .line 10
    invoke-virtual {p2}, Lexpo/modules/image/records/ContentPosition$a;->a()Lexpo/modules/image/records/ContentPosition;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    :cond_0
    invoke-virtual {p1, p2}, Lexpo/modules/image/ExpoImageViewWrapper;->setContentPosition$expo_image_release(Lexpo/modules/image/records/ContentPosition;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lexpo/modules/image/ExpoImageViewWrapper;

    .line 2
    .line 3
    check-cast p2, Lexpo/modules/image/records/ContentPosition;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lv9/g$l;->a(Lexpo/modules/image/ExpoImageViewWrapper;Lexpo/modules/image/records/ContentPosition;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
