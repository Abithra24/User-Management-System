package com.user.user.service.impl;

import com.user.user.dto.*;
import com.user.user.entity.*;
import com.user.user.repository.*;
import com.user.user.service.FileStorageService;
import com.user.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserAddressRepository addressRepository;

    @Autowired
    private UserDocumentRepository documentRepository;

    @Autowired
    private FileStorageService fileStorageService;

    @Override
    public UserDTO createUser(UserRequest userRequest) throws Exception {
        // Check if username already exists
        if (userRepository.existsByUsername(userRequest.getUsername())) {
            throw new RuntimeException("Username already exists: " + userRequest.getUsername());
        }

        // Calculate age if not provided
        Integer age = userRequest.getAge();
        if (age == null && userRequest.getDob() != null) {
            age = calculateAge(userRequest.getDob());
        }

        // Create user entity
        User user = new User();
        user.setUsername(userRequest.getUsername());
        user.setDob(userRequest.getDob());
        user.setAge(age);
        user.setGender(userRequest.getGender());
        user.setCommunicationLanguage(userRequest.getCommunicationLanguage());

        // Handle photo upload
        if (userRequest.getPhoto() != null && !userRequest.getPhoto().isEmpty()) {
            String photoPath = fileStorageService.storeFile(userRequest.getPhoto(), "photos");
            user.setPhotoUrl(photoPath);
        }

        // Handle addresses
        if (userRequest.getAddresses() != null) {
            for (AddressRequest addressReq : userRequest.getAddresses()) {
                UserAddress address = new UserAddress();
                address.setAddressType(AddressType.valueOf(addressReq.getAddressType()));
                address.setAddrLine(addressReq.getAddrLine());
                address.setState(addressReq.getState());
                address.setCity(addressReq.getCity());
                address.setCountry(addressReq.getCountry());
                user.addAddress(address);
            }
        }

        // Handle documents upload
        if (userRequest.getDocuments() != null && userRequest.getDocumentTypes() != null) {
            int minSize = Math.min(userRequest.getDocuments().size(), userRequest.getDocumentTypes().size());

            for (int i = 0; i < minSize; i++) {
                MultipartFile document = userRequest.getDocuments().get(i);
                String docType = userRequest.getDocumentTypes().get(i);

                if (document != null && !document.isEmpty()) {
                    String docPath = fileStorageService.storeFile(document, "documents");

                    UserDocument userDocument = new UserDocument();
                    userDocument.setDocType(docType);
                    userDocument.setDocUrl(docPath);
                    user.addDocument(userDocument);
                }
            }
        }

        User savedUser = userRepository.save(user);
        return convertToDTO(savedUser);
    }

    @Override
    public UserDTO updateUser(Long userId, UserRequest userRequest) throws Exception {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        // Calculate age if not provided
        Integer age = userRequest.getAge();
        if (age == null && userRequest.getDob() != null) {
            age = calculateAge(userRequest.getDob());
        }

        // Update basic info
        user.setUsername(userRequest.getUsername());
        user.setDob(userRequest.getDob());
        user.setAge(age);
        user.setGender(userRequest.getGender());
        user.setCommunicationLanguage(userRequest.getCommunicationLanguage());

        // Handle photo update
        if (userRequest.getPhoto() != null && !userRequest.getPhoto().isEmpty()) {
            // Delete old photo if exists
            if (user.getPhotoUrl() != null) {
                fileStorageService.deleteFile(user.getPhotoUrl());
            }
            String photoPath = fileStorageService.storeFile(userRequest.getPhoto(), "photos");
            user.setPhotoUrl(photoPath);
        }

        // Update addresses
        if (userRequest.getAddresses() != null) {
            // Remove existing addresses
            user.getAddresses().clear();

            // Add new addresses
            for (AddressRequest addressReq : userRequest.getAddresses()) {
                UserAddress address = new UserAddress();
                address.setAddressType(AddressType.valueOf(addressReq.getAddressType()));
                address.setAddrLine(addressReq.getAddrLine());
                address.setState(addressReq.getState());
                address.setCity(addressReq.getCity());
                address.setCountry(addressReq.getCountry());
                user.addAddress(address);
            }
        }

        // Handle documents update
        if (userRequest.getDocuments() != null && userRequest.getDocumentTypes() != null) {
            // Remove existing documents and files
//            user.getDocuments().forEach(doc -> fileStorageService.deleteFile(doc.getDocUrl()));
//            user.getDocuments().clear();

            // Add new documents
            int minSize = Math.min(userRequest.getDocuments().size(), userRequest.getDocumentTypes().size());

            for (int i = 0; i < minSize; i++) {
                MultipartFile document = userRequest.getDocuments().get(i);
                String docType = userRequest.getDocumentTypes().get(i);

                if (document != null && !document.isEmpty()) {
                    String docPath = fileStorageService.storeFile(document, "documents");

                    UserDocument userDocument = new UserDocument();
                    userDocument.setDocType(docType);
                    userDocument.setDocUrl(docPath);
                    user.addDocument(userDocument);
                }
            }
        }

        User updatedUser = userRepository.save(user);
        return convertToDTO(updatedUser);
    }

    // Other methods remain the same...
    @Override
    public UserDTO getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        return convertToDTO(user);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        // Delete photo file if exists
        if (user.getPhotoUrl() != null) {
            fileStorageService.deleteFile(user.getPhotoUrl());
        }

        // Delete document files
        user.getDocuments().forEach(doc ->
                fileStorageService.deleteFile(doc.getDocUrl())
        );

        userRepository.delete(user);
    }

    @Override
    public UserDTO uploadUserPhoto(Long userId, MultipartFile photo) throws Exception {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        // Delete old photo if exists
        if (user.getPhotoUrl() != null) {
            fileStorageService.deleteFile(user.getPhotoUrl());
        }

        String photoPath = fileStorageService.storeFile(photo, "photos");
        user.setPhotoUrl(photoPath);

        User updatedUser = userRepository.save(user);
        return convertToDTO(updatedUser);
    }

    @Override
    public UserDTO addUserDocument(Long userId, MultipartFile document, String docType) throws Exception {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        String docPath = fileStorageService.storeFile(document, "documents");

        UserDocument userDocument = new UserDocument();
        userDocument.setDocType(docType);
        userDocument.setDocUrl(docPath);
        user.addDocument(userDocument);

        User updatedUser = userRepository.save(user);
        return convertToDTO(updatedUser);
    }

    @Override
    public void removeUserDocument(Long userId, Long docId) {
        UserDocument document = documentRepository.findById(docId)
                .orElseThrow(() -> new RuntimeException("Document not found with id: " + docId));

        if (!document.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Document does not belong to user");
        }

        // Delete file
        fileStorageService.deleteFile(document.getDocUrl());

        documentRepository.delete(document);
    }

    private UserDTO convertToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setUserId(user.getUserId());
        dto.setUsername(user.getUsername());
        dto.setDob(user.getDob());
        dto.setAge(user.getAge());
        dto.setGender(user.getGender());
        dto.setCommunicationLanguage(user.getCommunicationLanguage());
        dto.setPhotoUrl(user.getPhotoUrl());

        // Convert addresses
        List<UserAddressDTO> addressDTOs = user.getAddresses().stream().map(address -> {
            UserAddressDTO addressDTO = new UserAddressDTO();
            addressDTO.setAddrId(address.getAddrId());
            addressDTO.setAddressType(address.getAddressType().name());
            addressDTO.setAddrLine(address.getAddrLine());
            addressDTO.setState(address.getState());
            addressDTO.setCity(address.getCity());
            addressDTO.setCountry(address.getCountry());
            return addressDTO;
        }).collect(Collectors.toList());
        dto.setAddresses(addressDTOs);

        // Convert documents
        List<UserDocumentDTO> documentDTOs = user.getDocuments().stream().map(doc -> {
            UserDocumentDTO docDTO = new UserDocumentDTO();
            docDTO.setDocId(doc.getDocId());
            docDTO.setDocType(doc.getDocType());
            docDTO.setDocUrl(doc.getDocUrl());
            docDTO.setUploadedAt(doc.getUploadedAt());
            return docDTO;
        }).collect(Collectors.toList());
        dto.setDocuments(documentDTOs);

        return dto;
    }

    private Integer calculateAge(LocalDate dob) {
        return Period.between(dob, LocalDate.now()).getYears();
    }
}