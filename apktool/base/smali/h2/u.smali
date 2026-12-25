.class public interface abstract Lh2/u;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lh2/u;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lh2/t;

    .line 2
    .line 3
    invoke-direct {v0}, Lh2/t;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lh2/u;->a:Lh2/u;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic e()[Lh2/p;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lh2/p;

    .line 3
    .line 4
    return-object v0
.end method


# virtual methods
.method public a(LE2/r$a;)Lh2/u;
    .locals 0

    .line 1
    return-object p0
.end method

.method public b(Z)Lh2/u;
    .locals 0

    .line 1
    return-object p0
.end method

.method public c(I)Lh2/u;
    .locals 0

    .line 1
    return-object p0
.end method

.method public d(Landroid/net/Uri;Ljava/util/Map;)[Lh2/p;
    .locals 0

    .line 1
    invoke-interface {p0}, Lh2/u;->f()[Lh2/p;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract f()[Lh2/p;
.end method
