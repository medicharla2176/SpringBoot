package com.exception.pratice.controller;

import com.exception.pratice.dto.UserInputDto;
import com.exception.pratice.dto.UserOutput;
import com.exception.pratice.entity.UserEntity;
import com.exception.pratice.service.UserSer;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class User {
  private final UserSer userSer;
  public User (UserSer userSer) {
      this.userSer = userSer;
      // @Autowired UserSer userSer;
  }
@PostMapping("/post")
public ResponseEntity<Map<String, Object>> PostUserDetails( @Valid @RequestBody UserInputDto userInputDto){
    UserEntity userEntity = userSer.PostService(userInputDto);
   return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("status", 201, "Message", "User Details Created Sucesfully"));
}
@GetMapping("/getallusers")
public ResponseEntity<Map<String, Object>> Getallusers(){
    List<UserOutput> userOutputs = userSer.GetUserDetails();
    return ResponseEntity.status(HttpStatus.OK).body(Map.of(
            "status", 200,
            "Message", "User Details Get Successfully",
            "data", userOutputs));
}
@GetMapping("/userid")
public ResponseEntity<Map<String, Object>> getId(@RequestParam Long id){
     UserOutput getuserid = userSer.getuserid(id);
    return ResponseEntity.status(HttpStatus.OK).body(Map.of(
            "status", 200, "message","User Details Featch", "data", getuserid));
}
@PutMapping("/update")
public ResponseEntity<Map<String, Object>> updateUserDetails(@Valid @RequestParam  Long id, @RequestBody UserInputDto userInputDto){
     UserEntity entity= userSer.updateUsersDetais(userInputDto, id);

return ResponseEntity.status(HttpStatus.OK).body((Map.of("status", 200, "message", "User details updated" )));

}
@DeleteMapping("/delete")
    public ResponseEntity<Map<String, Object>> deleteUserId(@Valid @RequestParam Long id){
      userSer.deleteUser(id);
      return ResponseEntity.status(HttpStatus.OK).body(Map.of("status", 200, "message", "User Deleted Sucessfully"));
}
}
