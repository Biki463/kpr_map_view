package com.example.kpr_map_view;
import androidx.appcompat.app.AppCompatActivity;

import android.content.pm.ActivityInfo;
import android.os.Bundle;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;


import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;


public class MainActivity extends AppCompatActivity {
    private ImageView cseImageView, libraryImageView, civilImageView;
    private boolean isLayoutVisible = false;
    private LinearLayout youtubeContainer,youtubeContainercivil,youtubeContainerlib;
    private YouTubePlayerView youTubePlayerView,youTubePlayerViewcivil,youTubePlayerViewlib;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cseImageView = findViewById(R.id.cse);
        libraryImageView = findViewById(R.id.Library);
        civilImageView = findViewById(R.id.Civil);

        youtubeContainer = findViewById(R.id.youtube_container);
        youTubePlayerView = findViewById(R.id.youtube_player_view);
        youtubeContainercivil = findViewById(R.id.youtube_containercivil);
        youTubePlayerViewcivil = findViewById(R.id.youtube_player_viewcivil);
        youtubeContainerlib = findViewById(R.id.youtube_containerlib);
        youTubePlayerViewlib = findViewById(R.id.youtube_player_viewlib);

        cseImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                youTubePlayerView.getYouTubePlayerWhenReady(youTubePlayer -> {
                    youTubePlayer.loadVideo("QJkGbZIWzck", 0);
                    youTubePlayer.play();
                });


                if (isLayoutVisible) {
                    // If layout is visible, hide it
                    youtubeContainer.animate().translationY(youtubeContainer.getHeight()).setDuration(300).withEndAction(() -> {
                        youtubeContainer.setVisibility(View.GONE);
                    }).start();

                } else {
                    // If layout is hidden, show it
                    youtubeContainer.setVisibility(View.VISIBLE);
                    youtubeContainer.animate().translationY(0).setDuration(300).start();
                }

                // Toggle the flag
                isLayoutVisible = !isLayoutVisible;
            }
        });




        libraryImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                youTubePlayerViewlib.getYouTubePlayerWhenReady(youTubePlayer -> {
                    youTubePlayer.loadVideo("UJYdOVBNu6w", 0);
                    youTubePlayer.play();
                });

                if (isLayoutVisible) {
                    // If layout is visible, hide it
                    youtubeContainerlib.animate().translationY(youtubeContainerlib.getHeight()).setDuration(300).withEndAction(() -> {
                        youtubeContainerlib.setVisibility(View.GONE);
                    }).start();
                } else {
                    // If layout is hidden, show it
                    youtubeContainerlib.setVisibility(View.VISIBLE);
                    youtubeContainerlib.animate().translationY(0).setDuration(300).start();
                }

                // Toggle the flag
                isLayoutVisible = !isLayoutVisible;
            }
        });

        civilImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                youTubePlayerViewcivil.getYouTubePlayerWhenReady(youTubePlayer -> {
                    youTubePlayer.loadVideo("jB2mSo6tgHw", 0);
                    youTubePlayer.play();
                    youTubePlayerViewcivil.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));

                });

                if (isLayoutVisible) {
                    // If layout is visible, hide it
                    youtubeContainercivil.animate().translationY(youtubeContainercivil.getHeight()).setDuration(300).withEndAction(() -> {
                        youtubeContainercivil.setVisibility(View.GONE);
                    }).start();
                } else {
                    // If layout is hidden, show it
                    youtubeContainercivil.setVisibility(View.VISIBLE);
                    youtubeContainercivil.animate().translationY(0).setDuration(300).start();
                }

                // Toggle the flag
                isLayoutVisible = !isLayoutVisible;
            }

        });
    }


}