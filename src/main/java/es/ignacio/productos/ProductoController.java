package es.ignacio.productos;
import io.swagger.v3.oas.annotations.Operation; import io.swagger.v3.oas.annotations.responses.ApiResponse; import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid; import jakarta.validation.constraints.*;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal; import java.util.*; import java.util.concurrent.ConcurrentHashMap; import java.util.concurrent.atomic.AtomicLong;
@RestController @RequestMapping("/api/productos") @Tag(name="Productos", description="CRUD mínimo de productos para practicar OpenAPI")
public class ProductoController {
    private final Map<Long,Producto> productos = new ConcurrentHashMap<>();
    private final AtomicLong secuencia = new AtomicLong();
    public ProductoController(){ guardar(new Producto(null,"Teclado mecánico",new BigDecimal("59.99"),12)); guardar(new Producto(null,"Ratón inalámbrico",new BigDecimal("29.99"),30)); }
    @GetMapping @Operation(summary="Listar productos")
    public List<Producto> listar(){ return productos.values().stream().sorted(Comparator.comparing(Producto::id)).toList(); }
    @GetMapping("/{id}") @Operation(summary="Buscar un producto por id")
    @ApiResponse(responseCode="404", description="No existe ese producto")
    public ResponseEntity<Producto> buscar(@PathVariable Long id){
        Producto p = productos.get(id); return p == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(p);
    }
    @PostMapping @Operation(summary="Crear un producto")
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto nuevo){
        Producto guardado = guardar(new Producto(null,nuevo.nombre(),nuevo.precio(),nuevo.stock()));
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }
    private Producto guardar(Producto p){ long id=secuencia.incrementAndGet(); Producto conId=new Producto(id,p.nombre(),p.precio(),p.stock()); productos.put(id,conId); return conId; }
    public record Producto(Long id, @NotBlank String nombre, @NotNull @Positive BigDecimal precio, @Min(0) int stock) {}
}
