package com.example.ventadeherramientas.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.ventadeherramientas.model.CartItem;
import com.example.ventadeherramientas.model.Cliente;
import com.example.ventadeherramientas.model.DetalleVenta;
import com.example.ventadeherramientas.model.MovimientoInventario;
import com.example.ventadeherramientas.model.Producto;
import com.example.ventadeherramientas.model.Proveedor;
import com.example.ventadeherramientas.model.Venta;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "CovelsaFerreteria.db";
    private static final int DATABASE_VERSION = 1;

    // Tabla Productos
    public static final String TABLE_PRODUCTOS = "productos";
    public static final String COL_PROD_ID = "id";
    public static final String COL_PROD_CODIGO = "codigo";
    public static final String COL_PROD_BARRAS = "codigo_barras";
    public static final String COL_PROD_NOMBRE = "nombre";
    public static final String COL_PROD_CATEGORIA = "categoria";
    public static final String COL_PROD_DESCRIPCION = "descripcion";
    public static final String COL_PROD_PRECIO_COMPRA = "precio_compra";
    public static final String COL_PROD_PRECIO_VENTA = "precio_venta";
    public static final String COL_PROD_STOCK_ACTUAL = "stock_actual";
    public static final String COL_PROD_STOCK_MINIMO = "stock_minimo";
    public static final String COL_PROD_IMAGEN_URI = "imagen_uri";

    // Tabla Clientes
    public static final String TABLE_CLIENTES = "clientes";
    public static final String COL_CLI_ID = "id";
    public static final String COL_CLI_DNI_RUC = "dni_ruc";
    public static final String COL_CLI_NOMBRE = "nombre";
    public static final String COL_CLI_TELEFONO = "telefono";
    public static final String COL_CLI_EMAIL = "email";
    public static final String COL_CLI_DIRECCION = "direccion";

    // Tabla Proveedores
    public static final String TABLE_PROVEEDORES = "proveedores";
    public static final String COL_PROV_ID = "id";
    public static final String COL_PROV_RUC = "ruc";
    public static final String COL_PROV_NOMBRE_EMPRESA = "nombre_empresa";
    public static final String COL_PROV_TELEFONO = "telefono";
    public static final String COL_PROV_DIRECCION = "direccion";
    public static final String COL_PROV_PRODUCTOS = "productos_suministrados";

    // Tabla Ventas
    public static final String TABLE_VENTAS = "ventas";
    public static final String COL_VEN_ID = "id";
    public static final String COL_VEN_CODIGO = "codigo_venta";
    public static final String COL_VEN_FECHA = "fecha";
    public static final String COL_VEN_ID_CLIENTE = "id_cliente";
    public static final String COL_VEN_CLIENTE_NOMBRE = "cliente_nombre";
    public static final String COL_VEN_SUBTOTAL = "subtotal";
    public static final String COL_VEN_IGV = "igv";
    public static final String COL_VEN_TOTAL = "total";
    public static final String COL_VEN_METODO_PAGO = "metodo_pago";
    public static final String COL_VEN_ESTADO = "estado";

    // Tabla Detalle Ventas
    public static final String TABLE_DETALLE_VENTAS = "detalle_ventas";
    public static final String COL_DET_ID = "id";
    public static final String COL_DET_ID_VENTA = "id_venta";
    public static final String COL_DET_ID_PRODUCTO = "id_producto";
    public static final String COL_DET_PROD_NOMBRE = "producto_nombre";
    public static final String COL_DET_CANTIDAD = "cantidad";
    public static final String COL_DET_PRECIO_UNIT = "precio_unitario";
    public static final String COL_DET_SUBTOTAL = "subtotal";

    // Tabla Movimientos Inventario
    public static final String TABLE_MOVIMIENTOS = "movimientos_inventario";
    public static final String COL_MOV_ID = "id";
    public static final String COL_MOV_TIPO = "tipo"; // ENTRADA / SALIDA
    public static final String COL_MOV_ID_PRODUCTO = "id_producto";
    public static final String COL_MOV_PROD_NOMBRE = "producto_nombre";
    public static final String COL_MOV_CANTIDAD = "cantidad";
    public static final String COL_MOV_FECHA = "fecha";
    public static final String COL_MOV_MOTIVO = "motivo_proveedor";
    public static final String COL_MOV_STOCK_RESULT = "stock_resultante";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Crear Tablas
        String CREATE_PRODUCTOS = "CREATE TABLE " + TABLE_PRODUCTOS + " (" +
                COL_PROD_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_PROD_CODIGO + " TEXT UNIQUE, " +
                COL_PROD_BARRAS + " TEXT, " +
                COL_PROD_NOMBRE + " TEXT, " +
                COL_PROD_CATEGORIA + " TEXT, " +
                COL_PROD_DESCRIPCION + " TEXT, " +
                COL_PROD_PRECIO_COMPRA + " REAL, " +
                COL_PROD_PRECIO_VENTA + " REAL, " +
                COL_PROD_STOCK_ACTUAL + " INTEGER, " +
                COL_PROD_STOCK_MINIMO + " INTEGER, " +
                COL_PROD_IMAGEN_URI + " TEXT)";

        String CREATE_CLIENTES = "CREATE TABLE " + TABLE_CLIENTES + " (" +
                COL_CLI_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_CLI_DNI_RUC + " TEXT UNIQUE, " +
                COL_CLI_NOMBRE + " TEXT, " +
                COL_CLI_TELEFONO + " TEXT, " +
                COL_CLI_EMAIL + " TEXT, " +
                COL_CLI_DIRECCION + " TEXT)";

        String CREATE_PROVEEDORES = "CREATE TABLE " + TABLE_PROVEEDORES + " (" +
                COL_PROV_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_PROV_RUC + " TEXT UNIQUE, " +
                COL_PROV_NOMBRE_EMPRESA + " TEXT, " +
                COL_PROV_TELEFONO + " TEXT, " +
                COL_PROV_DIRECCION + " TEXT, " +
                COL_PROV_PRODUCTOS + " TEXT)";

        String CREATE_VENTAS = "CREATE TABLE " + TABLE_VENTAS + " (" +
                COL_VEN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_VEN_CODIGO + " TEXT UNIQUE, " +
                COL_VEN_FECHA + " TEXT, " +
                COL_VEN_ID_CLIENTE + " INTEGER, " +
                COL_VEN_CLIENTE_NOMBRE + " TEXT, " +
                COL_VEN_SUBTOTAL + " REAL, " +
                COL_VEN_IGV + " REAL, " +
                COL_VEN_TOTAL + " REAL, " +
                COL_VEN_METODO_PAGO + " TEXT, " +
                COL_VEN_ESTADO + " TEXT)";

        String CREATE_DETALLE = "CREATE TABLE " + TABLE_DETALLE_VENTAS + " (" +
                COL_DET_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_DET_ID_VENTA + " INTEGER, " +
                COL_DET_ID_PRODUCTO + " INTEGER, " +
                COL_DET_PROD_NOMBRE + " TEXT, " +
                COL_DET_CANTIDAD + " INTEGER, " +
                COL_DET_PRECIO_UNIT + " REAL, " +
                COL_DET_SUBTOTAL + " REAL)";

        String CREATE_MOVIMIENTOS = "CREATE TABLE " + TABLE_MOVIMIENTOS + " (" +
                COL_MOV_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_MOV_TIPO + " TEXT, " +
                COL_MOV_ID_PRODUCTO + " INTEGER, " +
                COL_MOV_PROD_NOMBRE + " TEXT, " +
                COL_MOV_CANTIDAD + " INTEGER, " +
                COL_MOV_FECHA + " TEXT, " +
                COL_MOV_MOTIVO + " TEXT, " +
                COL_MOV_STOCK_RESULT + " INTEGER)";

        db.execSQL(CREATE_PRODUCTOS);
        db.execSQL(CREATE_CLIENTES);
        db.execSQL(CREATE_PROVEEDORES);
        db.execSQL(CREATE_VENTAS);
        db.execSQL(CREATE_DETALLE);
        db.execSQL(CREATE_MOVIMIENTOS);

        // Poblar datos de demostración
        insertSeedData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CLIENTES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROVEEDORES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_VENTAS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DETALLE_VENTAS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MOVIMIENTOS);
        onCreate(db);
    }

    private void insertSeedData(SQLiteDatabase db) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        String fechaActual = sdf.format(new Date());

        // 1. Productos Iniciales
        Object[][] prods = {
                {"PRD-001", "7750011001", "Martillo de Uña 16oz Truper Pro", "Herramientas", "Martillo de acero forjado con mango de fibra de vidrio anti-vibración", 25.00, 39.90, 25, 5, ""},
                {"PRD-002", "7750011002", "Taladro Percutor Bosch GSB 550W", "Herramientas", "Taladro con percusión de 550W, mandril 13mm, velocidad variable", 160.00, 239.00, 4, 5, ""}, // Stock Bajo
                {"PRD-003", "7750011003", "Juego Llaves Combinadas Stanley 12pzs", "Herramientas", "Juego de 12 llaves métricas de cromo vanadio de alta resistencia", 55.00, 89.00, 15, 4, ""},
                {"PRD-004", "7750011004", "Pintura Látex Lavable Vencedor 1 Galón", "Pinturas", "Pintura látex súper lavable para interiores y exteriores, acabado mate", 38.00, 58.50, 30, 8, ""},
                {"PRD-005", "7750011005", "Tubo PVC 4\" Agua Pavco Clase 10 (3m)", "Gasitería/PVC", "Tubo de PVC pesado para instalaciones de agua potable a presión", 22.00, 34.00, 3, 10, ""}, // Stock Bajo
                {"PRD-006", "7750011006", "Caja Tornillos Autorroscantes 100u", "Tornillería", "Tornillos para drywall y madera 6x1 5/8 con punta fina", 8.50, 14.50, 45, 10, ""},
                {"PRD-007", "7750011007", "Saco Cemento Sol Type I 42.5kg", "Construcción", "Cemento portland tipo I para obras estructurales y albañilería", 26.50, 31.50, 120, 20, ""},
                {"PRD-008", "7750011008", "Cable Eléctrico Indeco 14 AWG (100m)", "Electricidad", "Rollos de cable unipolar de cobre recubierto PVC resistente al fuego", 85.00, 129.00, 12, 5, ""},
                {"PRD-009", "7750011009", "Disco de Corte para Metal 7\" Dewalt", "Tornillería", "Disco de corte fino 7x1/16x7/8 para acero inoxidable y metales", 5.00, 9.50, 2, 8, ""}, // Stock Bajo
                {"PRD-010", "7750011010", "Cinta Métrica Flexómetro Stanley 5m", "Herramientas", "Cinta métrica de 5 metros con carcasa de caucho resistente a impactos", 14.00, 24.90, 18, 5, ""}
        };

        for (Object[] p : prods) {
            ContentValues cv = new ContentValues();
            cv.put(COL_PROD_CODIGO, (String) p[0]);
            cv.put(COL_PROD_BARRAS, (String) p[1]);
            cv.put(COL_PROD_NOMBRE, (String) p[2]);
            cv.put(COL_PROD_CATEGORIA, (String) p[3]);
            cv.put(COL_PROD_DESCRIPCION, (String) p[4]);
            cv.put(COL_PROD_PRECIO_COMPRA, (Double) p[5]);
            cv.put(COL_PROD_PRECIO_VENTA, (Double) p[6]);
            cv.put(COL_PROD_STOCK_ACTUAL, (Integer) p[7]);
            cv.put(COL_PROD_STOCK_MINIMO, (Integer) p[8]);
            cv.put(COL_PROD_IMAGEN_URI, (String) p[9]);
            db.insert(TABLE_PRODUCTOS, null, cv);
        }

        // 2. Clientes Iniciales
        Object[][] clientes = {
                {"20601234567", "Constructora Los Andes S.A.C.", "987654321", "contacto@losandes.pe", "Av. Industrial 450, Lima"},
                {"10456789012", "Juan Carlos Pérez Gómez", "912345678", "juan.perez@gmail.com", "Jr. Las Flores 123, Lince"},
                {"10789012345", "María Fernanda Rodríguez", "934567890", "mrodriguez@outlook.com", "Calle Los Olivos 560, Surco"},
                {"20554433221", "Inversiones San Martín E.I.R.L.", "955443322", "ventas@sanmartin.com", "Av. Perú 890, San Martín"}
        };

        for (Object[] c : clientes) {
            ContentValues cv = new ContentValues();
            cv.put(COL_CLI_DNI_RUC, (String) c[0]);
            cv.put(COL_CLI_NOMBRE, (String) c[1]);
            cv.put(COL_CLI_TELEFONO, (String) c[2]);
            cv.put(COL_CLI_EMAIL, (String) c[3]);
            cv.put(COL_CLI_DIRECCION, (String) c[4]);
            db.insert(TABLE_CLIENTES, null, cv);
        }

        // 3. Proveedores Iniciales
        Object[][] provs = {
                {"20100112233", "Truper Perú S.A.", "01-4455667", "Av. Argentina 1200, Callao", "Herramientas manuales, carpintería, seguridad"},
                {"20255667788", "Bosch Herramientas Perú", "01-7108000", "Av. Primavera 1780, Surco", "Taladros, amoladoras, herramientas eléctricas"},
                {"20334455667", "Pavco Wavin Perú", "01-6140000", "Autopista Ramírez 45, Lurín", "Tubos PVC, conexiones, tanques de agua"},
                {"20445566778", "Cementos Pacasmayo / Sol", "01-3176000", "Av. Víctor Andrés Belaúnde 147, San Isidro", "Sacos de cemento, agregados, aditivos"}
        };

        for (Object[] pv : provs) {
            ContentValues cv = new ContentValues();
            cv.put(COL_PROV_RUC, (String) pv[0]);
            cv.put(COL_PROV_NOMBRE_EMPRESA, (String) pv[1]);
            cv.put(COL_PROV_TELEFONO, (String) pv[2]);
            cv.put(COL_PROV_DIRECCION, (String) pv[3]);
            cv.put(COL_PROV_PRODUCTOS, (String) pv[4]);
            db.insert(TABLE_PROVEEDORES, null, cv);
        }

        // 4. Ventas Iniciales de Ejemplo
        ContentValues v1 = new ContentValues();
        v1.put(COL_VEN_CODIGO, "V-001");
        v1.put(COL_VEN_FECHA, fechaActual);
        v1.put(COL_VEN_ID_CLIENTE, 1);
        v1.put(COL_VEN_CLIENTE_NOMBRE, "Constructora Los Andes S.A.C.");
        v1.put(COL_VEN_SUBTOTAL, 524.58);
        v1.put(COL_VEN_IGV, 94.42);
        v1.put(COL_VEN_TOTAL, 619.00);
        v1.put(COL_VEN_METODO_PAGO, "Tarjeta de Crédito");
        v1.put(COL_VEN_ESTADO, "COMPLETADA");
        long idVenta1 = db.insert(TABLE_VENTAS, null, v1);

        ContentValues d1 = new ContentValues();
        d1.put(COL_DET_ID_VENTA, idVenta1);
        d1.put(COL_DET_ID_PRODUCTO, 2);
        d1.put(COL_DET_PROD_NOMBRE, "Taladro Percutor Bosch GSB 550W");
        d1.put(COL_DET_CANTIDAD, 2);
        d1.put(COL_DET_PRECIO_UNIT, 239.00);
        d1.put(COL_DET_SUBTOTAL, 478.00);
        db.insert(TABLE_DETALLE_VENTAS, null, d1);

        ContentValues d2 = new ContentValues();
        d2.put(COL_DET_ID_VENTA, idVenta1);
        d2.put(COL_DET_ID_PRODUCTO, 6);
        d2.put(COL_DET_PROD_NOMBRE, "Caja Tornillos Autorroscantes 100u");
        d2.put(COL_DET_CANTIDAD, 10);
        d2.put(COL_DET_PRECIO_UNIT, 14.10);
        d2.put(COL_DET_SUBTOTAL, 141.00);
        db.insert(TABLE_DETALLE_VENTAS, null, d2);

        // Movimientos Iniciales
        ContentValues m1 = new ContentValues();
        m1.put(COL_MOV_TIPO, "ENTRADA");
        m1.put(COL_MOV_ID_PRODUCTO, 1);
        m1.put(COL_MOV_PROD_NOMBRE, "Martillo de Uña 16oz Truper Pro");
        m1.put(COL_MOV_CANTIDAD, 30);
        m1.put(COL_MOV_FECHA, fechaActual);
        m1.put(COL_MOV_MOTIVO, "Ingreso de Lote Inicial - Truper Perú");
        m1.put(COL_MOV_STOCK_RESULT, 30);
        db.insert(TABLE_MOVIMIENTOS, null, m1);
    }

    // ==========================================
    // MÉTODOS CRUD: PRODUCTOS
    // ==========================================

    public long insertProducto(Producto producto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PROD_CODIGO, producto.getCodigo());
        cv.put(COL_PROD_BARRAS, producto.getCodigoBarras());
        cv.put(COL_PROD_NOMBRE, producto.getNombre());
        cv.put(COL_PROD_CATEGORIA, producto.getCategoria());
        cv.put(COL_PROD_DESCRIPCION, producto.getDescripcion());
        cv.put(COL_PROD_PRECIO_COMPRA, producto.getPrecioCompra());
        cv.put(COL_PROD_PRECIO_VENTA, producto.getPrecioVenta());
        cv.put(COL_PROD_STOCK_ACTUAL, producto.getStockActual());
        cv.put(COL_PROD_STOCK_MINIMO, producto.getStockMinimo());
        cv.put(COL_PROD_IMAGEN_URI, producto.getImagenUri() != null ? producto.getImagenUri() : "");
        return db.insert(TABLE_PRODUCTOS, null, cv);
    }

    public boolean updateProducto(Producto producto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PROD_CODIGO, producto.getCodigo());
        cv.put(COL_PROD_BARRAS, producto.getCodigoBarras());
        cv.put(COL_PROD_NOMBRE, producto.getNombre());
        cv.put(COL_PROD_CATEGORIA, producto.getCategoria());
        cv.put(COL_PROD_DESCRIPCION, producto.getDescripcion());
        cv.put(COL_PROD_PRECIO_COMPRA, producto.getPrecioCompra());
        cv.put(COL_PROD_PRECIO_VENTA, producto.getPrecioVenta());
        cv.put(COL_PROD_STOCK_ACTUAL, producto.getStockActual());
        cv.put(COL_PROD_STOCK_MINIMO, producto.getStockMinimo());
        cv.put(COL_PROD_IMAGEN_URI, producto.getImagenUri() != null ? producto.getImagenUri() : "");
        int rows = db.update(TABLE_PRODUCTOS, cv, COL_PROD_ID + "=?", new String[]{String.valueOf(producto.getId())});
        return rows > 0;
    }

    public boolean deleteProducto(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_PRODUCTOS, COL_PROD_ID + "=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public List<Producto> getAllProductos() {
        List<Producto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTOS + " ORDER BY " + COL_PROD_NOMBRE + " ASC", null);
        if (c.moveToFirst()) {
            do {
                lista.add(cursorToProducto(c));
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    public List<Producto> searchProductos(String query, String categoria) {
        List<Producto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        StringBuilder sql = new StringBuilder("SELECT * FROM " + TABLE_PRODUCTOS + " WHERE 1=1");
        List<String> args = new ArrayList<>();

        if (query != null && !query.trim().isEmpty()) {
            sql.append(" AND (").append(COL_PROD_NOMBRE).append(" LIKE ? OR ")
                    .append(COL_PROD_CODIGO).append(" LIKE ? OR ")
                    .append(COL_PROD_BARRAS).append(" LIKE ?)");
            String q = "%" + query.trim() + "%";
            args.add(q);
            args.add(q);
            args.add(q);
        }

        if (categoria != null && !categoria.trim().isEmpty() && !categoria.equalsIgnoreCase("Todas")) {
            sql.append(" AND ").append(COL_PROD_CATEGORIA).append(" = ?");
            args.add(categoria);
        }

        sql.append(" ORDER BY ").append(COL_PROD_NOMBRE).append(" ASC");

        Cursor c = db.rawQuery(sql.toString(), args.toArray(new String[0]));
        if (c.moveToFirst()) {
            do {
                lista.add(cursorToProducto(c));
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    public List<Producto> getProductosLowStock() {
        List<Producto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTOS + " WHERE " + COL_PROD_STOCK_ACTUAL + " <= " + COL_PROD_STOCK_MINIMO + " ORDER BY " + COL_PROD_STOCK_ACTUAL + " ASC", null);
        if (c.moveToFirst()) {
            do {
                lista.add(cursorToProducto(c));
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    public Producto getProductoById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTOS + " WHERE " + COL_PROD_ID + "=?", new String[]{String.valueOf(id)});
        Producto p = null;
        if (c.moveToFirst()) {
            p = cursorToProducto(c);
        }
        c.close();
        return p;
    }

    public int getProductosCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_PRODUCTOS, null);
        int count = 0;
        if (c.moveToFirst()) {
            count = c.getInt(0);
        }
        c.close();
        return count;
    }

    public int getLowStockCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_PRODUCTOS + " WHERE " + COL_PROD_STOCK_ACTUAL + " <= " + COL_PROD_STOCK_MINIMO, null);
        int count = 0;
        if (c.moveToFirst()) {
            count = c.getInt(0);
        }
        c.close();
        return count;
    }

    public double getTotalInventoryValue() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT SUM(" + COL_PROD_STOCK_ACTUAL + " * " + COL_PROD_PRECIO_VENTA + ") FROM " + TABLE_PRODUCTOS, null);
        double total = 0;
        if (c.moveToFirst()) {
            total = c.getDouble(0);
        }
        c.close();
        return total;
    }

    private Producto cursorToProducto(Cursor c) {
        Producto p = new Producto();
        p.setId(c.getInt(c.getColumnIndexOrThrow(COL_PROD_ID)));
        p.setCodigo(c.getString(c.getColumnIndexOrThrow(COL_PROD_CODIGO)));
        p.setCodigoBarras(c.getString(c.getColumnIndexOrThrow(COL_PROD_BARRAS)));
        p.setNombre(c.getString(c.getColumnIndexOrThrow(COL_PROD_NOMBRE)));
        p.setCategoria(c.getString(c.getColumnIndexOrThrow(COL_PROD_CATEGORIA)));
        p.setDescripcion(c.getString(c.getColumnIndexOrThrow(COL_PROD_DESCRIPCION)));
        p.setPrecioCompra(c.getDouble(c.getColumnIndexOrThrow(COL_PROD_PRECIO_COMPRA)));
        p.setPrecioVenta(c.getDouble(c.getColumnIndexOrThrow(COL_PROD_PRECIO_VENTA)));
        p.setStockActual(c.getInt(c.getColumnIndexOrThrow(COL_PROD_STOCK_ACTUAL)));
        p.setStockMinimo(c.getInt(c.getColumnIndexOrThrow(COL_PROD_STOCK_MINIMO)));
        p.setImagenUri(c.getString(c.getColumnIndexOrThrow(COL_PROD_IMAGEN_URI)));
        return p;
    }

    // ==========================================
    // MÉTODOS CRUD: CLIENTES
    // ==========================================

    public long insertCliente(Cliente cliente) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_CLI_DNI_RUC, cliente.getDniRuc());
        cv.put(COL_CLI_NOMBRE, cliente.getNombre());
        cv.put(COL_CLI_TELEFONO, cliente.getTelefono());
        cv.put(COL_CLI_EMAIL, cliente.getEmail());
        cv.put(COL_CLI_DIRECCION, cliente.getDireccion());
        return db.insert(TABLE_CLIENTES, null, cv);
    }

    public boolean updateCliente(Cliente cliente) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_CLI_DNI_RUC, cliente.getDniRuc());
        cv.put(COL_CLI_NOMBRE, cliente.getNombre());
        cv.put(COL_CLI_TELEFONO, cliente.getTelefono());
        cv.put(COL_CLI_EMAIL, cliente.getEmail());
        cv.put(COL_CLI_DIRECCION, cliente.getDireccion());
        return db.update(TABLE_CLIENTES, cv, COL_CLI_ID + "=?", new String[]{String.valueOf(cliente.getId())}) > 0;
    }

    public boolean deleteCliente(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_CLIENTES, COL_CLI_ID + "=?", new String[]{String.valueOf(id)}) > 0;
    }

    public List<Cliente> getAllClientes() {
        List<Cliente> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_CLIENTES + " ORDER BY " + COL_CLI_NOMBRE + " ASC", null);
        if (c.moveToFirst()) {
            do {
                Cliente cli = new Cliente();
                cli.setId(c.getInt(c.getColumnIndexOrThrow(COL_CLI_ID)));
                cli.setDniRuc(c.getString(c.getColumnIndexOrThrow(COL_CLI_DNI_RUC)));
                cli.setNombre(c.getString(c.getColumnIndexOrThrow(COL_CLI_NOMBRE)));
                cli.setTelefono(c.getString(c.getColumnIndexOrThrow(COL_CLI_TELEFONO)));
                cli.setEmail(c.getString(c.getColumnIndexOrThrow(COL_CLI_EMAIL)));
                cli.setDireccion(c.getString(c.getColumnIndexOrThrow(COL_CLI_DIRECCION)));
                lista.add(cli);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    public List<Cliente> searchClientes(String query) {
        List<Cliente> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String q = "%" + query.trim() + "%";
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_CLIENTES + " WHERE " + COL_CLI_NOMBRE + " LIKE ? OR " + COL_CLI_DNI_RUC + " LIKE ? ORDER BY " + COL_CLI_NOMBRE + " ASC", new String[]{q, q});
        if (c.moveToFirst()) {
            do {
                Cliente cli = new Cliente();
                cli.setId(c.getInt(c.getColumnIndexOrThrow(COL_CLI_ID)));
                cli.setDniRuc(c.getString(c.getColumnIndexOrThrow(COL_CLI_DNI_RUC)));
                cli.setNombre(c.getString(c.getColumnIndexOrThrow(COL_CLI_NOMBRE)));
                cli.setTelefono(c.getString(c.getColumnIndexOrThrow(COL_CLI_TELEFONO)));
                cli.setEmail(c.getString(c.getColumnIndexOrThrow(COL_CLI_EMAIL)));
                cli.setDireccion(c.getString(c.getColumnIndexOrThrow(COL_CLI_DIRECCION)));
                lista.add(cli);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    // ==========================================
    // MÉTODOS CRUD: PROVEEDORES
    // ==========================================

    public long insertProveedor(Proveedor proveedor) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PROV_RUC, proveedor.getRuc());
        cv.put(COL_PROV_NOMBRE_EMPRESA, proveedor.getNombreEmpresa());
        cv.put(COL_PROV_TELEFONO, proveedor.getTelefono());
        cv.put(COL_PROV_DIRECCION, proveedor.getDireccion());
        cv.put(COL_PROV_PRODUCTOS, proveedor.getProductosSuministrados());
        return db.insert(TABLE_PROVEEDORES, null, cv);
    }

    public boolean updateProveedor(Proveedor proveedor) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_PROV_RUC, proveedor.getRuc());
        cv.put(COL_PROV_NOMBRE_EMPRESA, proveedor.getNombreEmpresa());
        cv.put(COL_PROV_TELEFONO, proveedor.getTelefono());
        cv.put(COL_PROV_DIRECCION, proveedor.getDireccion());
        cv.put(COL_PROV_PRODUCTOS, proveedor.getProductosSuministrados());
        return db.update(TABLE_PROVEEDORES, cv, COL_PROV_ID + "=?", new String[]{String.valueOf(proveedor.getId())}) > 0;
    }

    public boolean deleteProveedor(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_PROVEEDORES, COL_PROV_ID + "=?", new String[]{String.valueOf(id)}) > 0;
    }

    public List<Proveedor> getAllProveedores() {
        List<Proveedor> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_PROVEEDORES + " ORDER BY " + COL_PROV_NOMBRE_EMPRESA + " ASC", null);
        if (c.moveToFirst()) {
            do {
                Proveedor pv = new Proveedor();
                pv.setId(c.getInt(c.getColumnIndexOrThrow(COL_PROV_ID)));
                pv.setRuc(c.getString(c.getColumnIndexOrThrow(COL_PROV_RUC)));
                pv.setNombreEmpresa(c.getString(c.getColumnIndexOrThrow(COL_PROV_NOMBRE_EMPRESA)));
                pv.setTelefono(c.getString(c.getColumnIndexOrThrow(COL_PROV_TELEFONO)));
                pv.setDireccion(c.getString(c.getColumnIndexOrThrow(COL_PROV_DIRECCION)));
                pv.setProductosSuministrados(c.getString(c.getColumnIndexOrThrow(COL_PROV_PRODUCTOS)));
                lista.add(pv);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    public List<Proveedor> searchProveedores(String query) {
        List<Proveedor> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String q = "%" + query.trim() + "%";
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_PROVEEDORES + " WHERE " + COL_PROV_NOMBRE_EMPRESA + " LIKE ? OR " + COL_PROV_RUC + " LIKE ? ORDER BY " + COL_PROV_NOMBRE_EMPRESA + " ASC", new String[]{q, q});
        if (c.moveToFirst()) {
            do {
                Proveedor pv = new Proveedor();
                pv.setId(c.getInt(c.getColumnIndexOrThrow(COL_PROV_ID)));
                pv.setRuc(c.getString(c.getColumnIndexOrThrow(COL_PROV_RUC)));
                pv.setNombreEmpresa(c.getString(c.getColumnIndexOrThrow(COL_PROV_NOMBRE_EMPRESA)));
                pv.setTelefono(c.getString(c.getColumnIndexOrThrow(COL_PROV_TELEFONO)));
                pv.setDireccion(c.getString(c.getColumnIndexOrThrow(COL_PROV_DIRECCION)));
                pv.setProductosSuministrados(c.getString(c.getColumnIndexOrThrow(COL_PROV_PRODUCTOS)));
                lista.add(pv);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    // ==========================================
    // MÉTODOS DE REGISTRO DE MOVIMIENTOS INVENTARIO
    // ==========================================

    public boolean registrarMovimiento(MovimientoInventario mov) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            // 1. Obtener producto actual
            Cursor c = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTOS + " WHERE " + COL_PROD_ID + "=?", new String[]{String.valueOf(mov.getIdProducto())});
            if (!c.moveToFirst()) {
                c.close();
                return false;
            }
            int stockActual = c.getInt(c.getColumnIndexOrThrow(COL_PROD_STOCK_ACTUAL));
            c.close();

            int nuevoStock;
            if ("ENTRADA".equalsIgnoreCase(mov.getTipo())) {
                nuevoStock = stockActual + mov.getCantidad();
            } else {
                // Validación no permitir salida superior a stock
                if (mov.getCantidad() > stockActual) {
                    return false;
                }
                nuevoStock = stockActual - mov.getCantidad();
            }

            // 2. Actualizar stock en tabla productos
            ContentValues cvProd = new ContentValues();
            cvProd.put(COL_PROD_STOCK_ACTUAL, nuevoStock);
            db.update(TABLE_PRODUCTOS, cvProd, COL_PROD_ID + "=?", new String[]{String.valueOf(mov.getIdProducto())});

            // 3. Registrar movimiento
            ContentValues cvMov = new ContentValues();
            cvMov.put(COL_MOV_TIPO, mov.getTipo().toUpperCase());
            cvMov.put(COL_MOV_ID_PRODUCTO, mov.getIdProducto());
            cvMov.put(COL_MOV_PROD_NOMBRE, mov.getProductoNombre());
            cvMov.put(COL_MOV_CANTIDAD, mov.getCantidad());
            cvMov.put(COL_MOV_FECHA, mov.getFecha());
            cvMov.put(COL_MOV_MOTIVO, mov.getMotivoProveedor());
            cvMov.put(COL_MOV_STOCK_RESULT, nuevoStock);

            db.insert(TABLE_MOVIMIENTOS, null, cvMov);

            db.setTransactionSuccessful();
            return true;
        } finally {
            db.endTransaction();
        }
    }

    public List<MovimientoInventario> getAllMovimientos() {
        List<MovimientoInventario> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_MOVIMIENTOS + " ORDER BY " + COL_MOV_ID + " DESC", null);
        if (c.moveToFirst()) {
            do {
                MovimientoInventario m = new MovimientoInventario();
                m.setId(c.getInt(c.getColumnIndexOrThrow(COL_MOV_ID)));
                m.setTipo(c.getString(c.getColumnIndexOrThrow(COL_MOV_TIPO)));
                m.setIdProducto(c.getInt(c.getColumnIndexOrThrow(COL_MOV_ID_PRODUCTO)));
                m.setProductoNombre(c.getString(c.getColumnIndexOrThrow(COL_MOV_PROD_NOMBRE)));
                m.setCantidad(c.getInt(c.getColumnIndexOrThrow(COL_MOV_CANTIDAD)));
                m.setFecha(c.getString(c.getColumnIndexOrThrow(COL_MOV_FECHA)));
                m.setMotivoProveedor(c.getString(c.getColumnIndexOrThrow(COL_MOV_MOTIVO)));
                m.setStockResultante(c.getInt(c.getColumnIndexOrThrow(COL_MOV_STOCK_RESULT)));
                lista.add(m);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    // ==========================================
    // MÉTODOS DE VENTAS & POS
    // ==========================================

    public long registrarVenta(Venta venta, List<CartItem> items) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            // 1. Insertar Venta
            ContentValues cvVenta = new ContentValues();
            cvVenta.put(COL_VEN_CODIGO, venta.getCodigoVenta());
            cvVenta.put(COL_VEN_FECHA, venta.getFecha());
            cvVenta.put(COL_VEN_ID_CLIENTE, venta.getIdCliente());
            cvVenta.put(COL_VEN_CLIENTE_NOMBRE, venta.getClienteNombre());
            cvVenta.put(COL_VEN_SUBTOTAL, venta.getSubtotal());
            cvVenta.put(COL_VEN_IGV, venta.getIgv());
            cvVenta.put(COL_VEN_TOTAL, venta.getTotal());
            cvVenta.put(COL_VEN_METODO_PAGO, venta.getMetodoPago());
            cvVenta.put(COL_VEN_ESTADO, "COMPLETADA");

            long idVenta = db.insert(TABLE_VENTAS, null, cvVenta);
            if (idVenta <= 0) return -1;

            // 2. Insertar Detalle y Descontar Stock
            for (CartItem item : items) {
                Producto prod = item.getProducto();

                ContentValues cvDet = new ContentValues();
                cvDet.put(COL_DET_ID_VENTA, idVenta);
                cvDet.put(COL_DET_ID_PRODUCTO, prod.getId());
                cvDet.put(COL_DET_PROD_NOMBRE, prod.getNombre());
                cvDet.put(COL_DET_CANTIDAD, item.getCantidad());
                cvDet.put(COL_DET_PRECIO_UNIT, prod.getPrecioVenta());
                cvDet.put(COL_DET_SUBTOTAL, item.getSubtotal());
                db.insert(TABLE_DETALLE_VENTAS, null, cvDet);

                // Descontar Stock
                int nuevoStock = prod.getStockActual() - item.getCantidad();
                ContentValues cvStock = new ContentValues();
                cvStock.put(COL_PROD_STOCK_ACTUAL, Math.max(0, nuevoStock));
                db.update(TABLE_PRODUCTOS, cvStock, COL_PROD_ID + "=?", new String[]{String.valueOf(prod.getId())});

                // Registrar Salida de Inventario por Venta
                ContentValues cvMov = new ContentValues();
                cvMov.put(COL_MOV_TIPO, "SALIDA");
                cvMov.put(COL_MOV_ID_PRODUCTO, prod.getId());
                cvMov.put(COL_MOV_PROD_NOMBRE, prod.getNombre());
                cvMov.put(COL_MOV_CANTIDAD, item.getCantidad());
                cvMov.put(COL_MOV_FECHA, venta.getFecha());
                cvMov.put(COL_MOV_MOTIVO, "Venta POS " + venta.getCodigoVenta());
                cvMov.put(COL_MOV_STOCK_RESULT, Math.max(0, nuevoStock));
                db.insert(TABLE_MOVIMIENTOS, null, cvMov);
            }

            db.setTransactionSuccessful();
            return idVenta;
        } finally {
            db.endTransaction();
        }
    }

    public List<Venta> getAllVentas() {
        List<Venta> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_VENTAS + " ORDER BY " + COL_VEN_ID + " DESC", null);
        if (c.moveToFirst()) {
            do {
                Venta v = new Venta();
                v.setId(c.getInt(c.getColumnIndexOrThrow(COL_VEN_ID)));
                v.setCodigoVenta(c.getString(c.getColumnIndexOrThrow(COL_VEN_CODIGO)));
                v.setFecha(c.getString(c.getColumnIndexOrThrow(COL_VEN_FECHA)));
                v.setIdCliente(c.getInt(c.getColumnIndexOrThrow(COL_VEN_ID_CLIENTE)));
                v.setClienteNombre(c.getString(c.getColumnIndexOrThrow(COL_VEN_CLIENTE_NOMBRE)));
                v.setSubtotal(c.getDouble(c.getColumnIndexOrThrow(COL_VEN_SUBTOTAL)));
                v.setIgv(c.getDouble(c.getColumnIndexOrThrow(COL_VEN_IGV)));
                v.setTotal(c.getDouble(c.getColumnIndexOrThrow(COL_VEN_TOTAL)));
                v.setMetodoPago(c.getString(c.getColumnIndexOrThrow(COL_VEN_METODO_PAGO)));
                v.setEstado(c.getString(c.getColumnIndexOrThrow(COL_VEN_ESTADO)));
                lista.add(v);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    public List<DetalleVenta> getDetallesVenta(int idVenta) {
        List<DetalleVenta> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_DETALLE_VENTAS + " WHERE " + COL_DET_ID_VENTA + "=?", new String[]{String.valueOf(idVenta)});
        if (c.moveToFirst()) {
            do {
                DetalleVenta d = new DetalleVenta();
                d.setId(c.getInt(c.getColumnIndexOrThrow(COL_DET_ID)));
                d.setIdVenta(c.getInt(c.getColumnIndexOrThrow(COL_DET_ID_VENTA)));
                d.setIdProducto(c.getInt(c.getColumnIndexOrThrow(COL_DET_ID_PRODUCTO)));
                d.setProductoNombre(c.getString(c.getColumnIndexOrThrow(COL_DET_PROD_NOMBRE)));
                d.setCantidad(c.getInt(c.getColumnIndexOrThrow(COL_DET_CANTIDAD)));
                d.setPrecioUnitario(c.getDouble(c.getColumnIndexOrThrow(COL_DET_PRECIO_UNIT)));
                d.setSubtotal(c.getDouble(c.getColumnIndexOrThrow(COL_DET_SUBTOTAL)));
                lista.add(d);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    // ==========================================
    // REPORTES & ESTADÍSTICAS
    // ==========================================

    public double getVentasHoyTotal() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String hoy = sdf.format(new Date());
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT SUM(" + COL_VEN_TOTAL + ") FROM " + TABLE_VENTAS + " WHERE " + COL_VEN_FECHA + " LIKE ?", new String[]{hoy + "%"});
        double total = 0;
        if (c.moveToFirst()) {
            total = c.getDouble(0);
        }
        c.close();
        return total;
    }

    public double getVentasMesTotal() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM", Locale.getDefault());
        String mesActual = sdf.format(new Date());
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT SUM(" + COL_VEN_TOTAL + ") FROM " + TABLE_VENTAS + " WHERE " + COL_VEN_FECHA + " LIKE ?", new String[]{mesActual + "%"});
        double total = 0;
        if (c.moveToFirst()) {
            total = c.getDouble(0);
        }
        c.close();
        return total;
    }

    public double getGananciasEstimadas() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT SUM(d." + COL_DET_CANTIDAD + " * (d." + COL_DET_PRECIO_UNIT + " - p." + COL_PROD_PRECIO_COMPRA + ")) " +
                "FROM " + TABLE_DETALLE_VENTAS + " d " +
                "INNER JOIN " + TABLE_PRODUCTOS + " p ON d." + COL_DET_ID_PRODUCTO + " = p." + COL_PROD_ID;
        Cursor c = db.rawQuery(query, null);
        double ganancias = 0;
        if (c.moveToFirst()) {
            ganancias = c.getDouble(0);
        }
        c.close();
        return ganancias;
    }

    public Map<String, Integer> getTopProductosVendidos() {
        Map<String, Integer> top = new HashMap<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + COL_DET_PROD_NOMBRE + ", SUM(" + COL_DET_CANTIDAD + ") as total_vendido " +
                "FROM " + TABLE_DETALLE_VENTAS + " GROUP BY " + COL_DET_PROD_NOMBRE + " " +
                "ORDER BY total_vendido DESC LIMIT 5";
        Cursor c = db.rawQuery(query, null);
        if (c.moveToFirst()) {
            do {
                top.put(c.getString(0), c.getInt(1));
            } while (c.moveToNext());
        }
        c.close();
        return top;
    }

    public String generarSiguienteCodigoVenta() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_VENTAS, null);
        int nextId = 1;
        if (c.moveToFirst()) {
            nextId = c.getInt(0) + 1;
        }
        c.close();
        return String.format(Locale.getDefault(), "V-%04d", nextId);
    }

    public String generarSiguienteCodigoProducto() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_PRODUCTOS, null);
        int nextId = 1;
        if (c.moveToFirst()) {
            nextId = c.getInt(0) + 1;
        }
        c.close();
        return String.format(Locale.getDefault(), "PRD-%03d", nextId);
    }
}