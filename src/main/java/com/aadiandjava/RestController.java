package com.aadiandjava;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
@org.springframework.web.bind.annotation.RestController
public class RestController {
//Rest Controller class is used to create RestAPIS,return response API Response
	//Controller Class is used to return Frontend view....return something "product-form"
	//Api always return response
	//99% api response is return
//we access this api using  using local host:8080/welcome
	//http://www.irtc.com/trainserach?pune -mumbaiIRTC backend->APIS
	//api is created to use business logic
	//Provider->Who Provide the SErviceses 
	//Consumer->who consume the services
	//one application can use the services of another application using apis
	//for this response is return using angular /react
	//Api is use to communicate betwwen two application
	//ex irtc che features makemytrip ghto api dete  makemytrip la makemytrip cha ui ha frontendmake mytrip cha asel pn backend irtc ch ahe
	//when two api communication is done on that time data dransmission ,makemytrip send request with some data to irtc
	//request with data ->post request ex ticket book we need name , or your data
	//request without data->get request  book hotel no data is required
	// irtc process data and give maketrip response that is called data transmission
	//Request Data type->XML/JSON//
	//Response Data Type->XML/JSON//REst is protocoal which define the type of data which is going sent via request and get via response
	//If type of data is json/xml is called rest apis
	//xml->outdeted
	//json->recommended used in market->javascript object notation
	//encase backend is stop server then frontend part id not distrsct because of it having seprate server
	@GetMapping("/welcome")
	public String welcome()
	{
		return "Welcome I am Using Spring Rest APIS";//response JSON 
	}
	@GetMapping("/greet")
	public String greet()
	{
		return "Good Afternoon";
	}
	@GetMapping("/user")
	public Map<String, String> getUser()
	{
	Map<String,String>map= new HashMap<String,String>();
	map.put("ram", "Student");
	map.put("shyam","Devloper");
	return map;
	}
	@GetMapping("/student")
	public Student getStudent()
	{
		Student s1 = new Student(1,"ram",688.8);
		return s1;
	}
//	@GetMapping("/students")
//	public Student[] getStudents()
//	{
//		Student s1 = new Student(1,"ram",688.8);
//		Student s2 = new Student(2,"sam",698.8);
//		Student s3 = new Student(3,"kam",658.8);
//		Student s4 = new Student(4,"vam",648.8);
//		Student[] students=new Student[4];
//		students[0]=s1;
//		students[1]=s2;
//		students[2]=s3;
//		students[3]=s4;
//		return students;
//	}
	@GetMapping("/students")
	public List<Student> getStudents()
	{
	//return	Arrays.asList(new Student(1,"ram",688.8),new Student(2,"sam",698.8), new Student(3,"kam",658.8),new Student(4,"vam",648.8));
	//	Student[] students= {new Student(1,"ram",688.8),new Student(2,"sam",698.8), new Student(3,"kam",658.8),new Student(4,"vam",648.8)};
	return	List.of(new Student(1,"ram",688.8),new Student(2,"sam",698.8), new Student(3,"kam",658.8),new Student(4,"vam",648.8));
	}
	//return students;
	//Status code
	//404 error->Url wrong
	//400-499-> client side error ->consumer side browser is consumer
	//to extract the value in backend we have to use @pathvariable Annotation
	@GetMapping("/students/{id}")
	public Student getStudents(@PathVariable Integer id) throws StudentNotFoundException
	{
	List<Student>students=List.of(new Student(1,"ram",688.8),new Student(2,"sam",698.8), new Student(3,"kam",658.8),new Student(4,"vam",648.8));
	for(Student student : students)
	{
		if(student.getId()==id)
		{
			return student;
		}
	}
	throw new  StudentNotFoundException("Student not found with id :"+id);
	}
		@GetMapping("/javastudents")
		//http:localhost:8080/javastudents?id=1 write this in postman 
		//pathvariable use when very large amount of data 
		//request param used when less amount of data
		
		//public Student getStudents1(@RequestParam Integer id) throws StudentNotFoundException
		public Student getStudents1(@RequestParam ("sid")Integer id) throws StudentNotFoundException
		{
		List<Student>students=List.of(new Student(1,"ram",688.8),new Student(2,"sam",698.8), new Student(3,"kam",658.8),new Student(4,"vam",648.8));
		for(Student student : students)
		{
			if(student.getId()==id)
			{
				return student;
			}
	//400=>Bad Request
	//500=>Internal  server error
	}
		return null;
		}
}
