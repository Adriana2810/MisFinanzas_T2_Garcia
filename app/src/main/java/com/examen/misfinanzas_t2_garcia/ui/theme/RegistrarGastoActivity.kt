package com.examen.misfinanzas_t2_garcia.ui.theme

class RegistrarGastoActivity : AppCompatActivity() {
    private lateinit var viewModel: GastoViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrar_gasto)

        viewModel = ViewModelProvider(this)[GastoViewModel::class.java]

        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        btnGuardar.setOnClickListener {
            val monto = findViewById<EditText>(R.id.etMonto).text.toString().toDoubleOrNull()
            val descripcion = findViewById<EditText>(R.id.etDescripcion).text.toString()
            val fecha = findViewById<TextView>(R.id.tvFecha).text.toString()
            val categoria = findViewById<Spinner>(R.id.spCategoria).selectedItem.toString()

            if (monto == null || monto <= 0) {
                AlertDialog.Builder(this).setMessage("Monto inválido").show()
                return@setOnClickListener
            }

            if (categoria.isEmpty()) {
                AlertDialog.Builder(this).setMessage("Seleccione una categoría").show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                viewModel.insertar(Gasto(monto = monto, descripcion = descripcion, fecha = fecha, categoria = categoria))
                Snackbar.make(btnGuardar, "Gasto guardado correctamente", Snackbar.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
