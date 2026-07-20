package com.techlab.verduleria;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.techlab.verduleria.model.Categoria;
import com.techlab.verduleria.model.Producto;
import com.techlab.verduleria.service.CategoriaService;
import com.techlab.verduleria.service.ProductoService;

@SpringBootApplication
public class VerduleriaApplication {

	public static void main(String[] args) {
		SpringApplication.run(VerduleriaApplication.class, args);
	}

	@Bean
    CommandLineRunner cargarDatos(CategoriaService categoriaService,ProductoService productoService) {
        return args -> {
            if (categoriaService.obtenerTodo().isEmpty()) {
				Categoria verduras = categoriaService.crear(new Categoria(null, "Verduras", "Verduras frescas de estación"));
                Categoria frutas = categoriaService.crear(new Categoria(null, "Frutas", "Frutas frescas y de temporada"));

                productoService.crear(new Producto(null, "Papa (kg)", 2200, 100, verduras));
                productoService.crear(new Producto(null, "Batata (kg)", 2500, 70, verduras));
                productoService.crear(new Producto(null, "Zanahoria (kg)", 2400, 30, verduras));
                productoService.crear(new Producto(null, "Zucchini (kg)", 2300, 90, verduras));

                productoService.crear(new Producto(null, "Manzana (kg)", 4800, 60, frutas));
                productoService.crear(new Producto(null, "Banana (kg)", 3300, 65, frutas));
                productoService.crear(new Producto(null, "Naranja (kg)", 3700, 50, frutas));
                productoService.crear(new Producto(null, "Frutilla (bandeja 500g)", 6500, 30, frutas));
            }
        };
    }

}
