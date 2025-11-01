package com.ejemplo.registrousuarios;


import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder> {

    private Context context;
    private List<Usuario> listaUsuarios;

    public UsuarioAdapter(Context context, List<Usuario> listaUsuarios) {
        this.context = context;
        this.listaUsuarios = listaUsuarios;
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_usuario, parent, false);
        return new UsuarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        Usuario usuario = listaUsuarios.get(position);

        holder.tvNombre.setText(usuario.getNombreCompleto());
        holder.tvCorreo.setText("📧 " + usuario.getCorreo());
        holder.tvTelefono.setText("📱 " + usuario.getTelefono());
        holder.tvGenero.setText("👤 " + usuario.getGenero());

        holder.btnVerDetalles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mostrarDetalles(usuario);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaUsuarios.size();
    }

    private void mostrarDetalles(Usuario usuario) {
        String mensaje = "Nombre: " + usuario.getNombreCompleto() + "\n\n" +
                "Correo: " + usuario.getCorreo() + "\n\n" +
                "Teléfono: " + usuario.getTelefono() + "\n\n" +
                "Género: " + usuario.getGenero();

        new AlertDialog.Builder(context)
                .setTitle("Detalles del Usuario")
                .setMessage(mensaje)
                .setPositiveButton("Cerrar", null)
                .show();
    }

    public static class UsuarioViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvCorreo, tvTelefono, tvGenero;
        Button btnVerDetalles;

        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvCorreo = itemView.findViewById(R.id.tvCorreo);
            tvTelefono = itemView.findViewById(R.id.tvTelefono);
            tvGenero = itemView.findViewById(R.id.tvGenero);
            btnVerDetalles = itemView.findViewById(R.id.btnVerDetalles);
        }
    }
}