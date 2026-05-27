// StudentController.java
@RestController
@RequestMapping("/api/students")
public class StudentController {

    @PostMapping
    public ResponseEntity<?> createStudent(
            @Valid @RequestBody StudentDTO dto,
            BindingResult result) {

        if (result.hasErrors()) {
            String errorMsg = result.getAllErrors()
                    .stream()
                    .map(DefaultMessageSourceResolvable::getDefaultMessage)
                    .collect(Collectors.joining(", "));
            return ResponseEntity.badRequest().body(errorMsg);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body("Student created");
    }
}