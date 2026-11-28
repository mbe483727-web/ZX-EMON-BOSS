package com.zxemonboss.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final String[] names = {"General", "Red Dot", "2X Scope", "4X Scope", "Sniper Scope", "Free Look"};
    private final int[] defaults = {95, 90, 85, 80, 50, 75};
    private SeekBar[] bars = new SeekBar[6];
    private TextView[] values = new TextView[6];
    private LinearLayout root;
    private final int gold = Color.rgb(245,197,66);
    private final int panel = Color.rgb(25,25,25);

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(8,8,8));
        getWindow().setNavigationBarColor(Color.rgb(8,8,8));
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(22), dp(18), dp(24)); root.setBackgroundColor(Color.rgb(9,9,9));
        scroll.addView(root); setContentView(scroll);

        TextView title = text("亗 ZX EMON BOSS 亗", 27, gold, true);
        title.setGravity(Gravity.CENTER); root.addView(title);
        TextView sub = text("HEADSHOT SETTINGS", 12, Color.LTGRAY, true);
        sub.setGravity(Gravity.CENTER); root.addView(sub);
        TextView tag = text("FREE FIRE • SENSITIVITY PROFILE", 11, gold, true);
        tag.setGravity(Gravity.CENTER); tag.setPadding(0,dp(14),0,dp(18)); root.addView(tag);

        addCardTitle("DEVICE PROFILE");
        Spinner device = new Spinner(this);
        String[] devices = {"Realme C51", "Custom / Other Android"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, devices);
        device.setAdapter(adapter); root.addView(device);
        device.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            public void onNothingSelected(android.widget.AdapterView<?> p) {}
            public void onItemSelected(android.widget.AdapterView<?> p, View v, int pos, long id) {
                if (pos == 0) apply(new int[]{95,90,85,80,50,75});
            }
        });

        addCardTitle("SENSITIVITY SETTINGS");
        for (int i=0;i<names.length;i++) {
            final int index=i;
            LinearLayout line = new LinearLayout(this);
            line.setOrientation(LinearLayout.HORIZONTAL); line.setGravity(Gravity.CENTER_VERTICAL);
            TextView label=text(names[i],15,Color.WHITE,false);
            values[i]=text(String.valueOf(defaults[i]),15,gold,true);
            line.addView(label,new LinearLayout.LayoutParams(0,dp(38),1));
            line.addView(values[i]); root.addView(line);
            bars[i]=new SeekBar(this); bars[i].setMax(200); bars[i].setProgress(defaults[i]);
            bars[i].setProgressTintList(android.content.res.ColorStateList.valueOf(gold));
            bars[i].setThumbTintList(android.content.res.ColorStateList.valueOf(gold));
            bars[i].setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
                public void onProgressChanged(SeekBar s,int p,boolean u){values[index].setText(String.valueOf(p));}
                public void onStartTrackingTouch(SeekBar s){}
                public void onStopTrackingTouch(SeekBar s){}
            });
            root.addView(bars[i]);
        }
        Button balanced=button("BALANCED PRESET"); root.addView(balanced);
        balanced.setOnClickListener(v->apply(new int[]{90,85,80,75,45,70}));
        Button drag=button("DRAG HEADSHOT PRESET"); root.addView(drag);
        drag.setOnClickListener(v->apply(new int[]{100,92,86,78,45,70}));
        Button copy=button("COPY ALL SETTINGS"); root.addView(copy);
        copy.setOnClickListener(v->copySettings());

        addCardTitle("HOW TO USE");
        TextView note=text("1. Choose a preset.\\n2. Copy the values.\\n3. Open Free Fire > Settings > Sensitivity and enter them manually.\\n4. Test in Training Ground and adjust to your control.",13,Color.LTGRAY,false);
        root.addView(note);
        TextView disclaimer=text("\\nNote: This app does not change Free Fire internally, modify aim, or guarantee headshots. It only helps you manage sensitivity values.",12,Color.GRAY,false);
        root.addView(disclaimer);
    }
    private void addCardTitle(String s) {
        TextView t=text(s,16,gold,true); t.setPadding(0,dp(22),0,dp(10)); root.addView(t);
    }
    private TextView text(String s,int size,int color,boolean bold) {
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        return t;
    }
    private Button button(String s) {
        Button b=new Button(this); b.setText(s); b.setTextColor(Color.BLACK);
        b.setTextSize(13); b.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(gold));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,dp(52)); p.topMargin=dp(9); root.addView(b,p);
        return b;
    }
    private void apply(int[] a) { for(int i=0;i<6;i++){bars[i].setProgress(a[i]);values[i].setText(String.valueOf(a[i]));} }
    private void copySettings() {
        StringBuilder s=new StringBuilder();
        for(int i=0;i<6;i++) s.append(names[i]).append(": ").append(bars[i].getProgress()).append("\\n");
        ClipboardManager cm=(ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("ZX EMON BOSS settings",s.toString()));
        Toast.makeText(this,"Settings copied",Toast.LENGTH_SHORT).show();
    }
    private int dp(int v){return (int)(v*getResources().getDisplayMetrics().density+0.5f);}
}
