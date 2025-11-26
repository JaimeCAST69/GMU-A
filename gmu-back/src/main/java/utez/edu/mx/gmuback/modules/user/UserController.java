
@RestController
@RequestMapping("/gmu-api/user")
//alarga
public class UserController{

    private final UserService userService;

    @GetMapping("")
    public ResponseEntity<APIResponse> findAll(){
        return userService.findAll();
    }
    @GetMapping("")
    public ResponseEntity<APIResponse> findById(@PathVariable("id") Long id){

        return userService.findById(id);
    }

    @PostMapping("")
    public ResponseEntity<APIResponse> saveUser(@RequestBody UserStudentDTO dto)
    return userService.saveUser(dto);
}
    
}
