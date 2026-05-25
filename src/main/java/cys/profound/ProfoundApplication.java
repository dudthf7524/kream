package cys.profound;

import cys.profound.domain.Category;
import cys.profound.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
@RequiredArgsConstructor
public class ProfoundApplication implements CommandLineRunner {
	private final CategoryRepository categoryRepository;
	public static void main(String[] args) {

		SpringApplication.run(ProfoundApplication.class, args);
	}

	@Override
	public void run(String... args) {

		List<Category> categories = List.of(
				new Category("101", "outer"),
				new Category("102", "top"),
				new Category("103", "bottom"),
				new Category("104", "shoes")
		);
		for (Category category : categories) {
			if (!categoryRepository.existsByCategoryCode(category.getCategoryCode())) {
				categoryRepository.save(category);
			}
		}
	}
}
