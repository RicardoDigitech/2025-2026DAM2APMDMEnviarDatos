package ricardosornosa.a2025_2026dam2apmdmenviardatos;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ricardosornosa.a2025_2026dam2apmdmenviardatos.models.DireccionModel;
import ricardosornosa.a2025_2026dam2apmdmenviardatos.models.UsuarioModel;

public class MainActivity extends AppCompatActivity {
    private EditText txtEmail;
    private EditText txtPassword;
    private Button btnDesencriptar;
    private Button btnCrearDireccion;

    private ActivityResultLauncher<Intent> launcherDirecciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarVistas();
        inicializarLaunchers();

        btnDesencriptar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = txtEmail.getText().toString();
                String password = txtPassword.getText().toString();
                UsuarioModel miUsuario = new UsuarioModel(
                        email, password
                );

                Intent intent = new Intent(
                        MainActivity.this,
                        DesencriptarActivity.class
                );

                Bundle bundle = new Bundle();
                //bundle.putString("MAIL", email);
                //bundle.putString("PASS", password);
                bundle.putSerializable("USER", miUsuario);
                intent.putExtras(bundle);

                startActivity(intent);
            }
        });

        btnCrearDireccion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(
                        MainActivity.this,
                        CrearDireccionActivity.class
                );
                launcherDirecciones.launch(intent);
            }
        });
    }

    private void inicializarLaunchers() {
        launcherDirecciones = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult o) {
                if (o.getResultCode() == RESULT_OK) {
                    if (o.getData() != null) {
                        Bundle bundle = o.getData().getExtras();
                        DireccionModel miDireccion =
                                (DireccionModel) bundle.getSerializable("DIR");
                        Toast.makeText(
                                MainActivity.this,
                                miDireccion.toString(),
                                Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(
                                MainActivity.this,
                                "No había coche",
                                Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(
                            MainActivity.this,
                            "La otra actividad explotó sin permiso",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void inicializarVistas() {
        txtEmail = findViewById(R.id.txtEmailMain);
        txtPassword = findViewById(R.id.txtPasswordMain);
        btnDesencriptar = findViewById(R.id.btnDesencriptarMain);
        btnCrearDireccion = findViewById(R.id.btnCrearDireccionMain);
    }
}