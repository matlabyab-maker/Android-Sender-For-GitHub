package com.androidsender.github;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.drawable.Drawable;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int PICK_PROJECT_FOLDER = 101;
    private static final int PICK_REPLACE_FILE = 102;
    private static final int PICK_FILES = 103;
    private TextView status;
    private static final int PALE_YELLOW = Color.rgb(255, 249, 196);
    private static final int BUTTON_YELLOW = Color.rgb(255, 236, 120);
    private static final int PALE_RED = Color.rgb(255, 205, 210);
    private static final int TEXT_DARK = Color.rgb(55, 48, 20);

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(255, 248, 225));
        getWindow().setNavigationBarColor(Color.rgb(255, 248, 225));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.rgb(250, 250, 246));
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(12), dp(14), dp(12), dp(16));
        scroll.addView(page);

        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(10), dp(10), dp(10), dp(12));
        panel.setBackground(round(PALE_YELLOW, dp(12), Color.rgb(245, 220, 120), dp(1)));
        page.addView(panel, new LinearLayout.LayoutParams(-1, -2));

        TextView heading = new TextView(this);
        heading.setText("GitHub Repository");
        heading.setTextColor(TEXT_DARK);
        heading.setTextSize(17);
        heading.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        heading.setGravity(Gravity.CENTER_VERTICAL);
        heading.setPadding(dp(4), 0, dp(4), dp(9));
        panel.addView(heading, new LinearLayout.LayoutParams(-1, -2));

        LinearLayout buttonRow = new LinearLayout(this);
        buttonRow.setOrientation(LinearLayout.HORIZONTAL);
        buttonRow.setGravity(Gravity.CENTER_VERTICAL);
        panel.addView(buttonRow, new LinearLayout.LayoutParams(-1, dp(58)));

        addButton(buttonRow, "Import Project\nFolder", BUTTON_YELLOW, true, v -> pickFolder());
        addButton(buttonRow, "Replace", BUTTON_YELLOW, false, v -> pickReplacement());
        addButton(buttonRow, "Load Files\nand Folders", BUTTON_YELLOW, false, v -> pickFiles());
        addButton(buttonRow, "Paste Cut", BUTTON_YELLOW, false, v -> showMessage("Paste Cut: select a destination in the next step."));
        addButton(buttonRow, "Delete", PALE_RED, false, v -> showMessage("Delete: select repository items first."));

        status = new TextView(this);
        status.setText("Ready");
        status.setTextColor(Color.DKGRAY);
        status.setTextSize(13);
        status.setPadding(dp(5), dp(12), dp(5), 0);
        panel.addView(status);

        setContentView(scroll);
    }

    private void addButton(LinearLayout parent, String label, int color, boolean folderIcon, View.OnClickListener action) {
        Button button = new Button(this);
        button.setAllCaps(false);
        button.setText(label);
        button.setTextSize(10);
        button.setTextColor(TEXT_DARK);
        button.setGravity(Gravity.CENTER);
        button.setCompoundDrawablePadding(dp(1));
        button.setCompoundDrawables(null, new SmallIconDrawable(folderIcon), null, null);
        button.setPadding(dp(2), dp(2), dp(2), dp(2));
        button.setMinWidth(0);
        button.setMinimumWidth(0);
        button.setMinHeight(0);
        button.setMinimumHeight(0);
        button.setStateListAnimator(null);
        button.setBackground(round(color, dp(8), Color.rgb(235, 213, 125), dp(1)));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(50), 1f);
        lp.setMargins(dp(2), 0, dp(2), 0);
        parent.addView(button, lp);
        button.setOnClickListener(v -> {
            button.setBackground(round(Color.rgb(255, 220, 35), dp(8), Color.rgb(230, 180, 20), dp(1)));
            button.postDelayed(() -> button.setBackground(round(color, dp(8), Color.rgb(235, 213, 125), dp(1))), 420);
            action.onClick(v);
        });
    }


    private class SmallIconDrawable extends Drawable {
        private final boolean folder;
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        SmallIconDrawable(boolean folder) {
            this.folder = folder;
        }

        @Override
        public void draw(Canvas canvas) {
            android.graphics.Rect b = getBounds();
            float sx = b.width() / 24f;
            float sy = b.height() / 24f;
            int save = canvas.save();
            canvas.translate(b.left, b.top);
            canvas.scale(sx, sy);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(folder ? Color.rgb(218, 160, 35) : Color.rgb(255, 255, 245));
            Path shape = new Path();
            if (folder) {
                shape.moveTo(2, 6); shape.lineTo(9, 6); shape.lineTo(11, 9);
                shape.lineTo(22, 9); shape.lineTo(20, 20); shape.lineTo(3, 20);
                shape.close();
            } else {
                shape.moveTo(6, 2); shape.lineTo(15, 2); shape.lineTo(20, 7);
                shape.lineTo(20, 22); shape.lineTo(6, 22); shape.close();
            }
            canvas.drawPath(shape, paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(1.5f);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(Color.rgb(92, 73, 28));
            canvas.drawPath(shape, paint);
            if (folder) {
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(1.2f);
                canvas.drawLine(3, 10, 21, 10, paint);
            } else {
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(1.2f);
                canvas.drawLine(9, 12, 17, 12, paint);
                canvas.drawLine(9, 15, 17, 15, paint);
                canvas.drawLine(9, 18, 15, 18, paint);
                canvas.drawLine(15, 2, 15, 7, paint);
                canvas.drawLine(15, 7, 20, 7, paint);
            }
            canvas.restoreToCount(save);
        }

        @Override public void setAlpha(int alpha) { paint.setAlpha(alpha); }
        @Override public void setColorFilter(android.graphics.ColorFilter filter) { paint.setColorFilter(filter); }
        @Override public int getOpacity() { return PixelFormat.TRANSLUCENT; }
        @Override public int getIntrinsicWidth() { return dp(17); }
        @Override public int getIntrinsicHeight() { return dp(17); }
    }

    private void pickFolder() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        startActivityForResult(intent, PICK_PROJECT_FOLDER);
    }

    private void pickReplacement() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("*/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(intent, PICK_REPLACE_FILE);
    }

    private void pickFiles() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("*/*");
        intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(intent, PICK_FILES);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK || data == null) return;
        Uri uri = data.getData();
        if (requestCode == PICK_PROJECT_FOLDER && uri != null) {
            getContentResolver().takePersistableUriPermission(uri, data.getFlags() & (Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION));
            showMessage("Project folder selected.");
        } else if (requestCode == PICK_REPLACE_FILE && uri != null) {
            showMessage("Replacement file selected.");
        } else if (requestCode == PICK_FILES) {
            int count = data.getClipData() == null ? (uri == null ? 0 : 1) : data.getClipData().getItemCount();
            showMessage(count + " item(s) selected.");
        }
    }

    private void showMessage(String message) {
        if (status != null) status.setText(message);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private GradientDrawable round(int color, int radius, int strokeColor, int strokeWidth) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radius);
        drawable.setStroke(strokeWidth, strokeColor);
        return drawable;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
