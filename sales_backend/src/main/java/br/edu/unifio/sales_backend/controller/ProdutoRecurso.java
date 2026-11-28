// package br.edu.unifio.sales_backend.product;

// import java.util.List;
// import java.util.Optional;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Sort;
// import org.springframework.http.HttpStatus;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.ResponseStatus;
// import org.springframework.web.bind.annotation.RestController;

// import br.edu.unifio.sales_backend.entity.Produto;

// @RestController 
// @RequestMapping ("produtos")
// public class Product {
//     @Autowired 
//     private br.edu.unifio.ecommerce.repositorios.ProductRepository produtoRepositorio;

//     @GetMapping 
//     public List<Produto> listar () {
//         return produtoRepositorio.findAll(Sort.by("nome"));
//     }

//     @GetMapping ("{id}")
//     public Optional<Produto> buscarPorId (@PathVariable Integer id) {
//         return produtoRepositorio.findById(id);
//     }

//     @PostMapping 
//     @ResponseStatus (HttpStatus.CREATED)
//     public Produto salvar (@RequestBody Produto produto) {
//         return produtoRepositorio.save(produto);
//     }

//     @DeleteMapping ("{id}")
//     @ResponseStatus (HttpStatus.NO_CONTENT)
//     public void excluirPorId (@PathVariable Integer id) {
//         produtoRepositorio.deleteById(id);
//     }
// }
