package dev.gdirect.lite.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.content.res.ColorStateList;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;

/** Theme-aware surfaces: selection stays separate from navigation and action colors. */
public final class BrowserSurfaces {
    private final Context context;
    public BrowserSurfaces(Context context) { this.context=context; }
    private int dp(int value) { return Math.round(value*context.getResources().getDisplayMetrics().density); }
    private int color(int attr) { return MaterialColors.getColor(context,attr,Color.TRANSPARENT); }
    public Drawable selection(boolean selected) {
        GradientDrawable shape=new GradientDrawable();shape.setCornerRadius(dp(12));
        shape.setColor(selected?context.getColor(dev.gdirect.lite.R.color.drive_selection_surface):Color.TRANSPARENT);
        if(selected)shape.setStroke(dp(1),color(R.attr.colorOutlineVariant));
        GradientDrawable mask=new GradientDrawable();mask.setCornerRadius(dp(12));mask.setColor(Color.WHITE);
        return new RippleDrawable(ColorStateList.valueOf(color(android.R.attr.colorControlHighlight)),
            new InsetDrawable(shape,dp(8),dp(3),dp(8),dp(3)),
            new InsetDrawable(mask,dp(8),dp(3),dp(8),dp(3)));
    }
    public Drawable dock() {
        GradientDrawable shape=new GradientDrawable();shape.setCornerRadius(dp(16));
        shape.setColor(color(R.attr.colorSurface));shape.setStroke(dp(1),color(R.attr.colorOutlineVariant));
        return new InsetDrawable(shape,dp(8),dp(2),dp(8),dp(2));
    }
}
