package com.example.finalwhistle;
import android.content.Context;
import android.graphics.*;
import android.view.View;

public class PitchView extends View {
    private final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
    private float ball, keeper; private int target=1, dive=1;
    public PitchView(Context c){super(c);}
    public void prepare(int t,int d){target=t;dive=d;ball=keeper=0;invalidate();}
    public void setBall(float v){ball=v;invalidate();} public void setKeeper(float v){keeper=v;invalidate();}
    private void color(int c){p.setColor(c);p.setStyle(Paint.Style.FILL);}
    private void line(Canvas c,float x,float y,float xx,float yy,int col,float width){color(col);p.setStrokeWidth(width);p.setStrokeCap(Paint.Cap.ROUND);c.drawLine(x,y,xx,yy,p);}
    @Override protected void onDraw(Canvas c){super.onDraw(c);c.save();c.scale(getWidth()/360f,getHeight()/260f);
        for(int i=0;i<8;i++){color(i%2==0?0xff347c4a:0xff398650);c.drawRect(0,i*32.5f,360,(i+1)*32.5f,p);}
        int white=0xffeaf5e9;
        for(int i=0;i<=10;i++)line(c,40+i*28,25,40+i*28,125,0xff8db49b,1);
        for(int i=0;i<=5;i++)line(c,40,25+i*20,320,25+i*20,0xff8db49b,1);
        line(c,40,125,40,25,white,5);line(c,40,25,320,25,white,5);line(c,320,25,320,125,white,5);
        line(c,25,130,335,130,white,2);line(c,25,130,10,185,white,2);line(c,335,130,350,185,white,2);line(c,10,185,350,185,white,2);
        float k=180+(dive-1)*95*keeper; color(0xffc58d60);c.drawCircle(k,68,10,p);
        line(c,k,83,k,112,0xffefbf4b,17);line(c,k-25,88,k+25,88,0xffefbf4b,9);line(c,k,110,k-15,133,0xff142735,9);line(c,k,110,k+15,133,0xff142735,9);
        float x=180+(target-1)*95*ball,y=226-132*ball,r=13-5*ball; color(Color.WHITE);c.drawCircle(x,y,r,p);color(0xff142735);Path pent=new Path();for(int i=0;i<5;i++){double a=-Math.PI/2+i*2*Math.PI/5;float px=x+(float)Math.cos(a)*r*.65f,py=y+(float)Math.sin(a)*r*.65f;if(i==0)pent.moveTo(px,py);else pent.lineTo(px,py);}pent.close();c.drawPath(pent,p);c.restore();
    }
}
