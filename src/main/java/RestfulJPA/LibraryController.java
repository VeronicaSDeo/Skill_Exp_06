package RestfulJPA;

import java.util.*;

import org.springframework.web.bind.annotation.*;

@RestController

public class LibraryController {

List<Book> books=new ArrayList<>();

@GetMapping("/welcome")

public String welcome(){

return "Welcome to Library";

}

@GetMapping("/count")

public int count(){

return 120;

}

@GetMapping("/price")

public double price(){

return 499.50;

}

@GetMapping("/books")

public List<String> getBooks(){

return Arrays.asList("Java","Spring","Python");

}

@GetMapping("/books/{id}")

public String bookById(@PathVariable int id){

return "Book id is "+id;

}

@GetMapping("/search")

public String search(@RequestParam String title){

return "Book searched : "+title;

}

@GetMapping("/author/{name}")

public String author(@PathVariable String name){

return "Books written by "+name;

}

@PostMapping("/addbook")

public String addBook(@RequestBody Book b){

books.add(b);

return "Book added";

}

@GetMapping("/viewbooks")

public List<Book> view(){

return books;

}

}
