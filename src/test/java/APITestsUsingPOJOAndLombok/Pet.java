package APITestsUsingPOJOAndLombok;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Pet {
	
	private Integer id;
	private String name;
	private String status;
	private Category category;
	private List<Tags> tags;
	private List<String> photoUrls;
	
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	@Builder
	
	public static class Category {
		
		private Integer id;
		private String name;
	}
	
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	@Builder
	
	public static class Tags {
		
		private Integer id;
		private String name;
	}

}
