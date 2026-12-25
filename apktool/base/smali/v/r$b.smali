.class public final Lv/r$b;
.super Lv/r;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Li0/C;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Li0/C;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lv/r;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lv/r$b;->a:Li0/C;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Li0/C;
    .locals 1

    .line 1
    iget-object v0, p0, Lv/r$b;->a:Li0/C;

    .line 2
    .line 3
    return-object v0
.end method
