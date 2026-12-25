.class public interface abstract LN1/P$f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN1/P;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "f"
.end annotation


# static fields
.field public static final a:LN1/P$f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LN1/Z;

    .line 2
    .line 3
    invoke-direct {v0}, LN1/Z;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LN1/P$f;->a:LN1/P$f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract a(LN1/z$a;LD1/b;ILandroid/content/Context;)Landroid/media/AudioTrack;
.end method

.method public b(I)I
    .locals 0

    .line 1
    invoke-static {p1}, LG1/Y;->P(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
