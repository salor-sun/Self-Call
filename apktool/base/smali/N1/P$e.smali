.class public interface abstract LN1/P$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN1/P;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "e"
.end annotation


# static fields
.field public static final a:LN1/P$e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LN1/W$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN1/W$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LN1/W$a;->h()LN1/W;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LN1/P$e;->a:LN1/P$e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public abstract a(IIIIIID)I
.end method
