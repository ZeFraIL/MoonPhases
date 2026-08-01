package zeev.fraiman.moonphases;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

public class MoonView extends View {

    private Paint moonPaint;
    private Paint shadowPaint;
    private float phase = 0.0f; // 0.0 to 1.0 (0=New, 0.5=Full, 1.0=New)
    private final RectF oval = new RectF();
    private final RectF phaseOval = new RectF();

    public MoonView(Context context) {
        super(context);
        init(context);
    }

    public MoonView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private void init(Context context) {
        moonPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        moonPaint.setColor(ContextCompat.getColor(context, R.color.moon_white));
        moonPaint.setStyle(Paint.Style.FILL);

        shadowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        shadowPaint.setColor(ContextCompat.getColor(context, R.color.moon_shadow));
        shadowPaint.setStyle(Paint.Style.FILL);
    }

    public void setPhase(float phase) {
        this.phase = phase;
        invalidate();
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        float width = getWidth();
        float height = getHeight();
        float radius = Math.min(width, height) / 2.5f;
        float cx = width / 2;
        float cy = height / 2;

        // 1. Draw background (dark moon)
        canvas.drawCircle(cx, cy, radius, shadowPaint);

        // 2. Calculate terminator position
        // T varies from -R to R as phase goes from 0 to 1
        // We use cos to get R at phase 0 (New), 0 at phase 0.25, -R at phase 0.5 (Full)
        // Wait, for 0 to be New (Dark), terminator should cover everything at 0.
        // Let's use phase directly: 
        // 0.0: New Moon (Dark)
        // 0.25: First Quarter (Right half lit)
        // 0.5: Full Moon (All lit)
        // 0.75: Last Quarter (Left half lit)
        
        float terminatorX = (float) Math.cos(2 * Math.PI * phase) * radius;
        oval.set(cx - radius, cy - radius, cx + radius, cy + radius);

        if (phase < 0.5) {
            // Waxing: Light is on the right side
            // Draw the right semi-circle (lit)
            canvas.drawArc(oval, -90, 180, true, moonPaint);
            
            // Draw the terminator ellipse
            phaseOval.set(cx - Math.abs(terminatorX), cy - radius, cx + Math.abs(terminatorX), cy + radius);
            if (phase < 0.25) {
                // Crescent: terminator is dark, covering inner part of right half
                canvas.drawOval(phaseOval, shadowPaint);
            } else {
                // Gibbous: terminator is light, covering inner part of left half
                canvas.drawOval(phaseOval, moonPaint);
            }
        } else {
            // Waning: Light is on the left side
            // Draw the left semi-circle (lit)
            canvas.drawArc(oval, 90, 180, true, moonPaint);
            
            // Draw the terminator ellipse
            phaseOval.set(cx - Math.abs(terminatorX), cy - radius, cx + Math.abs(terminatorX), cy + radius);
            if (phase < 0.75) {
                // Gibbous: terminator is light
                canvas.drawOval(phaseOval, moonPaint);
            } else {
                // Crescent: terminator is dark
                canvas.drawOval(phaseOval, shadowPaint);
            }
        }
    }
}
