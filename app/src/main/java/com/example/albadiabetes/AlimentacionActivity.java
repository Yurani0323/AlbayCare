package com.example.albadiabetes;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;

public class AlimentacionActivity extends AppCompatActivity {

    private static final int REQUEST_IMAGE_CAPTURE = 101;
    private static final int CAMERA_PERMISSION_CODE = 102;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alimentacion);

        // --- BOTÓN VOLVER ---
        Button btnVolver = findViewById(R.id.btnVolverAlimentacion);
        if (btnVolver != null) btnVolver.setOnClickListener(v -> finish());

        // --- BOTÓN CÁMARA (AHORA USA TU CÁMARA REAL) ---
        MaterialCardView cardCamara = findViewById(R.id.cardCamaraIA);
        if (cardCamara != null) {
            cardCamara.setOnClickListener(v -> {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
                } else {
                    abrirCamara(); // 👈 AQUÍ ESTÁ LA SOLUCIÓN
                }
            });
        }

        // --- CARRUSEL (NO SE TOCA) ---
        ViewPager2 viewPager = findViewById(R.id.viewPagerComidas);
        if (viewPager != null) {
            List<ComidaItem> lista = new ArrayList<>();
            lista.add(new ComidaItem("🥣", "Desayuno Vital", "Avena con nueces y canela.", "Importante: La fibra ralentiza la absorción de glucosa."));
            lista.add(new ComidaItem("🥗", "Almuerzo Verde", "Ensalada de espinaca con salmón.", "Importante: El omega-3 mejora la respuesta a la insulina."));
            lista.add(new ComidaItem("🥦", "Cena Ligera", "Pollo al vapor con brócoli.", "Importante: Proteína magra para evitar picos nocturnos."));
            lista.add(new ComidaItem("🥜", "Snack Saludable", "Yogurt griego natural con almendras.", "Importante: Mantiene niveles estables entre comidas."));

            ComidaAdapter adapter = new ComidaAdapter(lista);
            viewPager.setAdapter(adapter);

            viewPager.setClipToPadding(false);
            viewPager.setClipChildren(false);
            viewPager.setOffscreenPageLimit(3);
        }
    }

    // --- ABRIR CÁMARA ---
    private void abrirCamara() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(intent, REQUEST_IMAGE_CAPTURE);
        } else {
            Toast.makeText(this, "No se encontró cámara", Toast.LENGTH_SHORT).show();
        }
    }

    // --- PERMISOS ---
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CAMERA_PERMISSION_CODE && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            abrirCamara();
        }
    }

    // --- RESULTADO DE LA FOTO ---
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK && data != null) {

            Bitmap imageBitmap = (Bitmap) data.getExtras().get("data");

            if (imageBitmap != null) {
                AlertDialog dialog = mostrarDialogo();
                analizarComida(imageBitmap, dialog);
            }
        }
    }

    // --- ANÁLISIS SIMULADO ---
    private void analizarComida(Bitmap bitmap, AlertDialog dialog) {

        int width = bitmap.getWidth();
        int height = bitmap.getHeight();

        int totalPixels = width * height;

        int blancos = 0;
        int verdes = 0;
        int marrones = 0;

        for (int x = 0; x < width; x += 10) {
            for (int y = 0; y < height; y += 10) {

                int pixel = bitmap.getPixel(x, y);

                int r = (pixel >> 16) & 0xFF;
                int g = (pixel >> 8) & 0xFF;
                int b = pixel & 0xFF;

                // Blanco (arroz/pan/azúcar)
                if (r > 200 && g > 200 && b > 200) {
                    blancos++;
                }

                // Verde (ensalada)
                else if (g > r && g > b) {
                    verdes++;
                }

                // Marrón (carne/frito)
                else if (r > 100 && g < 100 && b < 100) {
                    marrones++;
                }
            }
        }

        String resultado;

        if (blancos > verdes && blancos > marrones) {
            resultado = "🔴 Alto en carbohidratos (pan/arroz/azúcar)\nEvitar o reducir consumo.";
        }
        else if (verdes > blancos && verdes > marrones) {
            resultado = "🟢 Buena opción (verduras)\nRecomendado para diabetes.";
        }
        else if (marrones > blancos && marrones > verdes) {
            resultado = "🟡 Moderado (carne/frito)\nControlar porciones.";
        }
        else {
            resultado = "⚪ No se pudo identificar claramente";
        }

        runOnUiThread(() -> {
            TextView v = dialog.findViewById(R.id.txtVeredictoIA);
            TextView d = dialog.findViewById(R.id.txtDetallePlato);

            if (v != null) v.setText("ANÁLISIS DEL PLATO");
            if (d != null) d.setText(resultado);
        });
    }

    // --- DIÁLOGO ---
    private AlertDialog mostrarDialogo() {
        View view = getLayoutInflater().inflate(R.layout.dialog_resultado, null);
        AlertDialog dialog = new AlertDialog.Builder(this).setView(view).setCancelable(false).create();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        }

        dialog.show();

        Button btnCerrar = view.findViewById(R.id.btnCerrarDialog);
        if (btnCerrar != null) btnCerrar.setOnClickListener(v -> dialog.dismiss());

        return dialog;
    }

    // --- CARRUSEL (NO SE TOCA) ---
    public static class ComidaItem {
        String emoji, titulo, descripcion, recomendacion;

        public ComidaItem(String e, String t, String d, String r) {
            this.emoji = e;
            this.titulo = t;
            this.descripcion = d;
            this.recomendacion = r;
        }
    }

    public static class ComidaAdapter extends RecyclerView.Adapter<ComidaAdapter.ViewHolder> {

        List<ComidaItem> items;

        public ComidaAdapter(List<ComidaItem> items) {
            this.items = items;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup p, int vt) {
            View v = LayoutInflater.from(p.getContext()).inflate(R.layout.item_comida, p, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
            ComidaItem item = items.get(pos);
            h.emoji.setText(item.emoji);
            h.titulo.setText(item.titulo);
            h.desc.setText(item.descripcion);
            h.recom.setText(item.recomendacion);
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        public static class ViewHolder extends RecyclerView.ViewHolder {

            TextView emoji, titulo, desc, recom;

            public ViewHolder(View v) {
                super(v);
                emoji = v.findViewById(R.id.tvEmoji);
                titulo = v.findViewById(R.id.tvTitulo);
                desc = v.findViewById(R.id.tvDescripcion);
                recom = v.findViewById(R.id.tvRecomendacion);
            }
        }
    }
}