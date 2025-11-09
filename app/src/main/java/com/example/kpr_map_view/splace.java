package com.example.kpr_map_view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.widget.RelativeLayout;
import android.widget.VideoView;

public class splace extends AppCompatActivity {



    private static final String VIDEO_PATH = "android.resource://com.example.kpr_map_view/" + R.raw.splacee;

            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_splace);
                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
                VideoView videoView = findViewById(R.id.videoView);
                videoView.setVideoURI(Uri.parse(VIDEO_PATH));

                DisplayMetrics displayMetrics = new DisplayMetrics();
                getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);

                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(
                        displayMetrics.widthPixels,
                        displayMetrics.heightPixels
                );
                videoView.setLayoutParams(layoutParams);
                videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mediaPlayer) {
                        startMainActivity();
                    }
                });


                videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                    @Override
                    public boolean onError(MediaPlayer mediaPlayer, int what, int extra) {
                        Log.e("VideoView", "Error: " + what + "," + extra);
                        return false;
                    }
                });

                videoView.start();
            }

            private void startMainActivity() {
                Intent intent = new Intent(this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        }

