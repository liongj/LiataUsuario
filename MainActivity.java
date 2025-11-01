package com.ejemplo.registrousuarios;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNombreCompleto, etCorreo, etTelefono, etContrasena;
    private RadioGroup rgGenero;
    private CheckBox cbTerminos;
    private Button btnRegistrar, btnVerUsuarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar vistas
        etNombreCompleto = findViewById(R.id.etNombreCompleto);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        etContrasena = findViewById(R.id.etContrasena);
        rgGenero = findViewById(R.id.rgGenero);
        cbTerminos = findViewById(R.id.cbTerminos);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnVerUsuarios = findViewById(R.id.btnVerUsuarios);

        // Configurar botón registrar
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrarUsuario();
            }
        });

        // Configurar botón ver usuarios
        btnVerUsuarios.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(intent);
            }

        });
    }

    private void registrarUsuario() {
        String nombre = etNombreCompleto.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        String contrasena = etContrasena.getText().toString().trim();

        // Validaciones
        if (nombre.isEmpty()) {
            etNombreCompleto.setError("Ingrese su nombre completo");
            etNombreCompleto.requestFocus();
            return;
        }

        if (correo.isEmpty()) {
            etCorreo.setError("Ingrese su correo");
            etCorreo.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError("Ingrese un correo válido");
            etCorreo.requestFocus();
            return;
        }

        if (telefono.isEmpty()) {
            etTelefono.setError("Ingrese su teléfono");
            etTelefono.requestFocus();
            return;
        }

        if (contrasena.isEmpty()) {
            etContrasena.setError("Ingrese una contraseña");
            etContrasena.requestFocus();
            return;
        }

        if (contrasena.length() < 6) {
            etContrasena.setError("La contraseña debe tener al menos 6 caracteres");
            etContrasena.requestFocus();
            return;
        }

        int selectedGeneroId = rgGenero.getCheckedRadioButtonId();
        if (selectedGeneroId == -1) {
            Toast.makeText(this, "Seleccione un género", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!cbTerminos.isChecked()) {
            Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_SHORT).show();
            return;
        }

        // Obtener género seleccionado
        RadioButton rbSeleccionado = findViewById(selectedGeneroId);
        String genero = rbSeleccionado.getText().toString();

        // Crear y registrar usuario
        Usuario nuevoUsuario = new Usuario(nombre, correo, telefono, contrasena, genero);
        UsuarioManager.getInstance().agregarUsuario(nuevoUsuario);

        Toast.makeText(this, "Usuario " + nombre + " registrado exitosamente", Toast.LENGTH_LONG).show();

        // Limpiar campos
        limpiarCampos();
    }

    private void limpiarCampos() {
        etNombreCompleto.setText("");
        etCorreo.setText("");
        etTelefono.setText("");
        etContrasena.setText("");
        rgGenero.clearCheck();
        cbTerminos.setChecked(false);
    }
}