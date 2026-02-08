package com.exception.pratice.service;

import com.exception.pratice.dto.UserInputDto;
import com.exception.pratice.dto.UserOutput;
import com.exception.pratice.entity.UserEntity;
import com.exception.pratice.exception.UserAlreadyExistException;
import com.exception.pratice.exception.UserNotFoundException;
import com.exception.pratice.repository.UserRepo;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserSer {
    private final UserRepo userRepo;
    public UserSer (UserRepo userRepo){
        this.userRepo=userRepo;
    }
    public UserEntity PostService(UserInputDto userInputDto) {
        if (userRepo.existsByUserName(userInputDto.getUserName())) {
        throw new UserAlreadyExistException("user name already exist please signin");
    }
        UserEntity usere=new UserEntity();
      usere.setUserName(userInputDto.getUserName());
      usere.setNumber(userInputDto.getUserNumber());
      usere.setAddress(userInputDto.getUserAddress());
      usere.setCreatedate(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));

        return userRepo.save(usere);

    }
    public List<UserOutput> GetUserDetails(){

      List<UserEntity> list=  userRepo.findAll();
      List<UserOutput> out=new ArrayList<>();
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");
      for(UserEntity entity:list){
          UserOutput output=new UserOutput();
        //  entity.getUsernane(output.setUserName());
          output.setUserId(entity.getId());
          output.setUserName(entity.getUserName());
          output.setUserNumber(entity.getNumber());
          output.setUserAddress(entity.getAddress());
          // ⭐ NULL-safe date handling
          if (entity.getCreatedate() != null) {
              output.setCreatedOn(entity.getCreatedate().format(formatter));
          } else {
              output.setCreatedOn(null);
          }

          if (entity.getUpdatedate() != null) {
              output.setUpdatedOn(entity.getUpdatedate().format(formatter));
          } else {
              output.setUpdatedOn(null);
          }
          out.add(output);
         // return out;
      }
      return out;

    }
    public UserOutput getuserid(Long id){
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");
        UserEntity entity = userRepo.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with id: " + id));
           UserOutput output=new UserOutput();
           //  entity.getUsernane(output.setUserName());
           output.setUserId(entity.getId());
           output.setUserName(entity.getUserName());
           output.setUserNumber(entity.getNumber());
           output.setUserAddress(entity.getAddress());
           // ⭐ NULL-safe date handling
           if (entity.getCreatedate() != null) {
               output.setCreatedOn(entity.getCreatedate().format(formatter));
           } else {
               output.setCreatedOn(null);
           }

           if (entity.getUpdatedate() != null) {
               output.setUpdatedOn(entity.getUpdatedate().format(formatter));
           } else {
               output.setUpdatedOn(null);
           }

         return   output;
       }
public UserEntity updateUsersDetais(UserInputDto inputDto, Long id){
    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");
      UserEntity entity=  userRepo.findById(id).orElseThrow(()->new UserNotFoundException("User not avilable for this id" +id));
      entity.setUserName(inputDto.getUserName());
      entity.setAddress(inputDto.getUserAddress());
      entity.setUserName(inputDto.getUserNumber());
    return   userRepo.save(entity);
    //entity.setCreatedate(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));

}
public void deleteUser(Long id){
        UserEntity entity=userRepo.findById(id).orElseThrow(()
                ->new UserNotFoundException("User IS Not Avilabe for this is id"+id));
        userRepo.delete(entity);
}

    }

