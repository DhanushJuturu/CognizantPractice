//package demo_component.controller;
//
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
// 
//@RestController
//@RequestMapping("/api")
//public class TestController {
// 
//	@GetMapping("/admin")
//    @PreAuthorize("hasRole('ADMIN')")
//    public String adminEndpoint() {
//        return "Welcome Admin!";
//    }
//	
//	 @GetMapping("/user")
//	    @PreAuthorize("hasRole('USER')")
//	    public String userEndpoint() {
//	        return "Welcome User!";
//	    }
//	
//	 @GetMapping("/common")
//	    public String commonEndpoint() {
//	        return "This endpoint is open to all authenticated users.";
//	    }
// 
//}
// 