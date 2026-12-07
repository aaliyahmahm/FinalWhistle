package com.example.finalwhistle;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.widget.*;
import android.view.Gravity;

public class ResultsActivity extends Activity {
    @Override public void onCreate(Bundle state){super.onCreate(state);String player=getIntent().getStringExtra("player");int goals=getIntent().getIntExtra("goals",0),best=getIntent().getIntExtra("best",0);boolean win=goals>=3;
        ScrollView scroll=new ScrollView(this);LinearLayout layout=new LinearLayout(this);layout.setOrientation(1);layout.setGravity(Gravity.CENTER_HORIZONTAL);int pad=(int)(24*getResources().getDisplayMetrics().density);layout.setPadding(pad,pad,pad,pad);layout.setBackgroundColor(MainActivity.BG);scroll.addView(layout);setContentView(scroll);
        add(layout,"FINAL WHISTLE",24);add(layout,win?"YOU WIN!":"FULL TIME — TRY AGAIN",30);add(layout,player,22);add(layout,goals+" / 5 goals",36);add(layout,"Personal best: "+best+" / 5",18);
        Button share=new Button(this);share.setText("Share score");layout.addView(share);share.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_SEND);i.setType("text/plain");i.putExtra(Intent.EXTRA_TEXT,player+" scored "+goals+"/5 in Final Whistle! "+(win?"Victory!":"Rematch needed!"));startActivity(Intent.createChooser(i,"Share your score"));});
        Button again=new Button(this);again.setText("Play again");layout.addView(again);again.setOnClickListener(v->{setResult(RESULT_OK);finish();});
    }
    private void add(LinearLayout l,String s,int size){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(Color.WHITE);t.setGravity(Gravity.CENTER);t.setPadding(0,12,0,12);l.addView(t);}
}
