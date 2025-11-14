package Deserialization;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserlombokDeserialization {
	
	private int id;
	private String name;
	private String email;
	private String gender;
	private String status;
	
}
