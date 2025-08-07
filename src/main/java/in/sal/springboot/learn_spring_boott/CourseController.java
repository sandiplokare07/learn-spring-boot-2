package in.sal.springboot.learn_spring_boott;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController
{
	@RequestMapping("/courses")
	public List<Course> retrieveAllCourses()
	{
		return Arrays.asList(new Course(1,"Learn java","in28min"),
				new Course(2,"Learn CPP","in28min"));
	}

}
