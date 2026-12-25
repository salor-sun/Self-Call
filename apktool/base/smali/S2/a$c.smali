.class LS2/a$c;
.super LS2/a$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS2/a$c$a;
    }
.end annotation


# direct methods
.method constructor <init>(Landroid/media/AudioAttributes;)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-direct {p0, p1, v0}, LS2/a$b;-><init>(Landroid/media/AudioAttributes;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
