package com.example.albadiabetes;

import android.os.Bundle;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class ConsejosActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Asegúrate de que este nombre coincida con tu archivo XML
        setContentView(R.layout.activity_consejos2);

        // --- CONFIGURACIÓN DEL VIDEO ---

        VideoView videoView = findViewById(R.id.videobienestar);

        // Esta línea busca el video que guardaste en res/raw
        String path = "android.resource://" + getPackageName() + "/" + R.raw.videobienestar;
        videoView.setVideoPath(path);

        // Esto pone los controles (play/pausa) automáticamente
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        // Inicia el video automáticamente al abrir la pantalla
        videoView.start();


        // --- CONFIGURACIÓN DEL BOTÓN VOLVER ---

        Button btnVolver = findViewById(R.id.btnVolver);

        btnVolver.setOnClickListener(v -> {
            // Si el video se está reproduciendo, lo detiene antes de salir
            if (videoView.isPlaying()) {
                videoView.stopPlayback();
            }
            finish();
        });
    }

    // Opcional: Esto ayuda a que el video se detenga si sales de la app
    // para que no siga sonando el audio de fondo.
    @Override
    protected void onPause() {
        super.onPause();
        VideoView videoView = findViewById(R.id.videobienestar);
        if (videoView != null && videoView.isPlaying()) {
            videoView.pause();
        }
    }
}