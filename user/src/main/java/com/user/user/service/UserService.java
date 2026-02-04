package com.user.user.service;

import com.user.user.dto.UserDTO;
import com.user.user.dto.UserRequest;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface UserService {
    UserDTO createUser(UserRequest userRequest) throws Exception;
    UserDTO getUserById(Long userId);
    List<UserDTO> getAllUsers();
    UserDTO updateUser(Long userId, UserRequest userRequest) throws Exception;
    void deleteUser(Long userId);
    UserDTO uploadUserPhoto(Long userId, MultipartFile photo) throws Exception;
    UserDTO addUserDocument(Long userId, MultipartFile document, String docType) throws Exception;
    void removeUserDocument(Long userId, Long docId);
}