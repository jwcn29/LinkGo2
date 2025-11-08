package com.linkgo.presentation.app;

import android.Manifest;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.os.Build;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase auxiliar para manejar permisos de micrófono, ubicación y notificaciones
 * de forma moderna (API 33+) y visual (con explicación previa).
 */
public class PermissionHelper {

    private final AppCompatActivity activity;
    private final ActivityResultLauncher<String[]> permissionLauncher;

    public PermissionHelper(AppCompatActivity activity) {
        this.activity = activity;

        // Registrar el launcher para solicitar múltiples permisos
        permissionLauncher = activity.registerForActivityResult(
                new ActivityResultContracts.RequestMultiplePermissions(),
                result -> {
                    boolean allGranted = true;
                    for (Boolean granted : result.values()) {
                        if (!granted) {
                            allGranted = false;
                            break;
                        }
                    }
                    if (allGranted) {
                        Toast.makeText(activity, "✅ Todos los permisos concedidos correctamente", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(activity, "⚠️ Algunos permisos fueron denegados. Es posible que ciertas funciones no estén disponibles.", Toast.LENGTH_LONG).show();
                    }
                }
        );
    }

    /**
     * Verifica y solicita permisos, mostrando un AlertDialog explicativo primero.
     */
    public void checkAndRequestPermissions() {
        List<String> permissionsNeeded = new ArrayList<>();

        // Micrófono
        if (ContextCompat.checkSelfPermission(activity, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            permissionsNeeded.add(Manifest.permission.RECORD_AUDIO);
        }

        // Ubicación
        if (ContextCompat.checkSelfPermission(activity, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            permissionsNeeded.add(Manifest.permission.ACCESS_FINE_LOCATION);
        }

        if (ContextCompat.checkSelfPermission(activity, Manifest.permission.ACCESS_COARSE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            permissionsNeeded.add(Manifest.permission.ACCESS_COARSE_LOCATION);
        }

        // Notificaciones (solo Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(activity, Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {
            permissionsNeeded.add(Manifest.permission.POST_NOTIFICATIONS);
        }

        if (permissionsNeeded.isEmpty()) {
            Toast.makeText(activity, "✅ Todos los permisos ya están concedidos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Mostrar explicación antes de pedirlos
        showPermissionExplanationDialog(permissionsNeeded);
    }

    /**
     * Muestra un AlertDialog con explicación previa antes de lanzar la solicitud de permisos.
     */
    private void showPermissionExplanationDialog(List<String> permissionsNeeded) {
        new AlertDialog.Builder(activity)
                .setTitle("Permisos requeridos")
                .setMessage("Para que LinkGo funcione correctamente, se necesitan estos permisos:\n\n" +
                        "🎙️ Micrófono: para control por voz.\n" +
                        "📍 Ubicación: para mostrar tu posición y viajes.\n" +
                        "🔔 Notificaciones: para avisos de estado del viaje.\n\n" +
                        "¿Deseas concederlos ahora?")
                .setPositiveButton("Conceder", (dialog, which) ->
                        permissionLauncher.launch(permissionsNeeded.toArray(new String[0]))
                )
                .setNegativeButton("Cancelar", (dialog, which) ->
                        Toast.makeText(activity, "Permisos no concedidos", Toast.LENGTH_SHORT).show()
                )
                .setCancelable(false)
                .show();
    }
}
