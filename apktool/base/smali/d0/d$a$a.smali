.class final Ld0/d$a$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld0/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# static fields
.field public static final r:Ld0/d$a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ld0/d$a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ld0/d$a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ld0/d$a$a;->r:Ld0/d$a$a;

    .line 7
    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lbb/p;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Lc0/f;)V
    .locals 14

    .line 1
    sget-object v0, La0/Z;->b:La0/Z$a;

    .line 2
    .line 3
    invoke-virtual {v0}, La0/Z$a;->d()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    const/16 v12, 0x7e

    .line 8
    .line 9
    const/4 v13, 0x0

    .line 10
    const-wide/16 v4, 0x0

    .line 11
    .line 12
    const-wide/16 v6, 0x0

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v10, 0x0

    .line 17
    const/4 v11, 0x0

    .line 18
    move-object v1, p1

    .line 19
    invoke-static/range {v1 .. v13}, Lc0/f;->h1(Lc0/f;JJJFLc0/g;La0/a0;IILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc0/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ld0/d$a$a;->a(Lc0/f;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
