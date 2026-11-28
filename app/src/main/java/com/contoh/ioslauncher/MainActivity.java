package com.contoh.ioslauncher;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Outline;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    List<ResolveInfo> apps = new ArrayList<>();

    int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        final PackageManager pm = getPackageManager();
        Intent i = new Intent(Intent.ACTION_MAIN);
        i.addCategory(Intent.CATEGORY_LAUNCHER);
        apps = pm.queryIntentActivities(i, 0);
        Collections.sort(apps, new ResolveInfo.DisplayNameComparator(pm));

        GridView grid = new GridView(this);
        grid.setNumColumns(4);
        grid.setPadding(dp(12), dp(48), dp(12), dp(16));
        grid.setVerticalSpacing(dp(20));

        grid.setAdapter(new BaseAdapter() {
            public int getCount() { return apps.size(); }
            public Object getItem(int p) { return apps.get(p); }
            public long getItemId(int p) { return p; }

            public View getView(int p, View v, ViewGroup parent) {
                ResolveInfo r = apps.get(p);
                LinearLayout box = new LinearLayout(MainActivity.this);
                box.setOrientation(LinearLayout.VERTICAL);
                box.setGravity(Gravity.CENTER);

                ImageView icon = new ImageView(MainActivity.this);
                icon.setImageDrawable(r.loadIcon(pm));
                icon.setLayoutParams(new LinearLayout.LayoutParams(dp(56), dp(56)));
                icon.setOutlineProvider(new ViewOutlineProvider() {
                    public void getOutline(View view, Outline o) {
                        o.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dp(14));
                    }
                });
                icon.setClipToOutline(true);

                TextView tv = new TextView(MainActivity.this);
                tv.setText(r.loadLabel(pm));
                tv.setTextColor(Color.WHITE);
                tv.setTextSize(11);
                tv.setSingleLine(true);
                tv.setGravity(Gravity.CENTER);
                tv.setShadowLayer(3, 0, 0, Color.BLACK);

                box.addView(icon);
                box.addView(tv);
                return box;
            }
        });

        grid.setOnItemClickListener((parent, v, pos, id) -> {
            Intent l = pm.getLaunchIntentForPackage(apps.get(pos).activityInfo.packageName);
            if (l != null) startActivity(l);
        });

        setContentView(grid);
    }

    @Override
    public void onBackPressed() { /* launcher tidak boleh keluar */ }
          }
