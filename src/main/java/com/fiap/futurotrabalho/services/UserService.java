package com.fiap.futurotrabalho.services;

import com.fiap.futurotrabalho.domain.User;
import com.fiap.futurotrabalho.dto.UserDTO;
import java.util.List;

public interface UserService {

    List<User> findAll();
    User findById(Integer id);
    User create(UserDTO user);
    User update(UserDTO user);
    void delete(Integer id);
}
