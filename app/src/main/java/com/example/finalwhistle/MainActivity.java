package com.example.finalwhistle;

import android.app.*;
import android.os.Bundle;
import android.content.Intent;
import android.animation.*;
import android.view.*;
import android.widget.*;
import android.graphics.Color;
import java.util.Random;

public class MainActivity extends Activity {
    private final Random random = new Random();
    private final String[] outcomes = new String[5];
    private int attempts, goals;
    private String player = "Player", message = "Choose where to shoot!";
    private boolean busy;
    private AnimatorSet animation;
    private TextView score, status, history, best;
    private EditText name;
    private PitchView pitch;
    private Button[] shots = new Button[3];
    private Button results;
    static final int GREEN = Color.rgb(188,232,155), BG = Color.rgb(18,43,41);
    int dp(float n) { return (int)(n * getResources().getDisplayMetrics().density + .5f); }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        if(state != null) {
            attempts=state.getInt("attempts"); goals=state.getInt("goals");
            player=state.getString("player","Player"); message=state.getString("message",message);
            String[] saved=state.getStringArray("outcomes"); if(saved!=null) System.arraycopy(saved,0,outcomes,0,5);
        }
        LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setBackgroundColor(BG);
        Toolbar bar=new Toolbar(this); bar.setTitle("Final Whistle"); bar.setTitleTextColor(Color.WHITE);
        bar.getMenu().add("Help").setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        bar.getMenu().add("Restart"); bar.setOnMenuItemClickListener(item -> { if(item.getTitle().equals("Help")) new AlertDialog.Builder(this).setTitle("How to play").setMessage("Enter your name and choose a direction. Score at least 3 of 5 penalties to win. The keeper chooses a random direction.").setPositiveButton("OK",null).show(); else restart(); return true; });
        root.addView(bar,new LinearLayout.LayoutParams(-1,dp(56)));
        ScrollView scroll=new ScrollView(this); root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout content=new LinearLayout(this); content.setOrientation(1); content.setPadding(dp(16),dp(8),dp(16),dp(20)); scroll.addView(content);
        content.addView(text("PENALTY SHOOTOUT",24));
        name=new EditText(this); name.setSingleLine(true); name.setHint("Enter player name"); name.setTextColor(Color.WHITE); name.setHintTextColor(0xffb5c9c0); name.setText(state==null?"":state.getString("draft","")); content.addView(name);
        score=text("",22); content.addView(score); best=text("",14); content.addView(best);
        pitch=new PitchView(this); pitch.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO); content.addView(pitch,new LinearLayout.LayoutParams(-1,dp(260)));
        status=text("",18); status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE); content.addView(status);
        LinearLayout row=new LinearLayout(this); content.addView(row); String[] directions={"Left","Center","Right"};
        for(int i=0;i<3;i++){ final int direction=i; shots[i]=button(directions[i]); row.addView(shots[i],new LinearLayout.LayoutParams(0,dp(52),1)); shots[i].setOnClickListener(v->shoot(direction)); }
        history=text("",16); content.addView(history);
        results=button("View results"); content.addView(results); results.setOnClickListener(v->showResults());
        Button reset=button("Restart game"); content.addView(reset); reset.setOnClickListener(v->restart());
        setContentView(root); render();
    }
    private TextView text(String s,int size){ TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(Color.WHITE); t.setPadding(0,dp(7),0,dp(7)); return t; }
    private Button button(String s){ Button b=new Button(this); b.setText(s); b.setTextColor(BG); b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(GREEN)); return b; }
    private void shoot(int direction){
        if(busy || attempts>=5)return;
        if(attempts==0){ player=name.getText().toString().trim(); if(player.isEmpty())player="Player"; }
        int keeper=random.nextInt(3); if(player.equalsIgnoreCase("GoldenBoot")) keeper=(direction+1)%3;
        boolean goal=direction!=keeper; attempts++; if(goal)goals++;
        outcomes[attempts-1]=goal?"GOAL":"SAVED";
        message=goal?"GOAL! Great finish, "+player+"!":"Saved by the goalkeeper!";
        if(attempts==5){ message+=(goals>=3?" You win!":" You lose."); int old=getPreferences(0).getInt("best",0); if(goals>old)getPreferences(0).edit().putInt("best",goals).apply(); }
        busy=true; pitch.prepare(direction,keeper); render();
        ValueAnimator ball=ValueAnimator.ofFloat(0,1); ball.setDuration(650); ball.addUpdateListener(a->pitch.setBall((float)a.getAnimatedValue()));
        ValueAnimator dive=ValueAnimator.ofFloat(0,1); dive.setDuration(500); dive.addUpdateListener(a->pitch.setKeeper((float)a.getAnimatedValue()));
        animation=new AnimatorSet(); animation.playTogether(ball,dive); animation.addListener(new AnimatorListenerAdapter(){ @Override public void onAnimationEnd(Animator a){busy=false; render();} }); animation.start();
    }
    private void render(){ score.setText("Goals: "+goals+" / 5   |   Shots: "+attempts+" / 5"); best.setText("Personal best: "+getPreferences(0).getInt("best",0)); status.setText(busy?"Taking the shot…":message); StringBuilder h=new StringBuilder("Shot history: "); for(int i=0;i<5;i++){ if(i>0)h.append(" • "); h.append(outcomes[i]==null?"—":outcomes[i]); } history.setText(h); for(Button b:shots)b.setEnabled(!busy&&attempts<5); name.setEnabled(attempts==0); results.setVisibility(attempts==5&&!busy?View.VISIBLE:View.GONE); }
    private void restart(){ if(animation!=null){animation.removeAllListeners();animation.cancel();animation=null;} busy=false; attempts=goals=0; java.util.Arrays.fill(outcomes,null); message="Choose where to shoot!"; pitch.prepare(1,1); render(); }
    private void showResults(){ Intent i=new Intent(this,ResultsActivity.class); i.putExtra("player",player); i.putExtra("goals",goals); i.putExtra("best",getPreferences(0).getInt("best",0)); startActivityForResult(i,10); }
    @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);if(request==10&&result==RESULT_OK)restart();}
    @Override protected void onSaveInstanceState(Bundle out){super.onSaveInstanceState(out);out.putInt("attempts",attempts);out.putInt("goals",goals);out.putString("player",player);out.putString("message",message);out.putStringArray("outcomes",outcomes);out.putString("draft",name.getText().toString());}
    @Override protected void onDestroy(){if(animation!=null){animation.removeAllListeners();animation.cancel();}super.onDestroy();}
}
