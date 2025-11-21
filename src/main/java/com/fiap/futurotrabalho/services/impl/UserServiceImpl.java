package com.fiap.futurotrabalho.services.impl;

import com.fiap.futurotrabalho.domain.User;
import com.fiap.futurotrabalho.dto.UserDTO;
import com.fiap.futurotrabalho.exceptions.DataIntegratyViolationException;
import com.fiap.futurotrabalho.exceptions.ObjectNotFoundException;
import com.fiap.futurotrabalho.repositories.UserRepository;
import com.fiap.futurotrabalho.services.UserService;
import lombok.NonNull;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public User findById(Integer id) {
        Optional<User> obj = userRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Object não encontrado"));
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User create(UserDTO user) {
        User mappedUser = mapper.map(user, User.class);
        findByEmail(user);
        return userRepository.save(mappedUser);
    }

    @Override
    public User update(UserDTO user) {
        findByEmail(user);
        User mappedUser = mapper.map(user, User.class);
        return userRepository.save(mappedUser);
    }

    @Override
    public void delete(@NonNull Integer id) {
        findById(id);
        userRepository.deleteById(id);
    }

    private void findByEmail(UserDTO user) {
        Optional<User> obj = userRepository.findByEmail(user.getEmail());
        if (obj.isPresent() && !obj.get().getId().equals(user.getId())) {
            throw new DataIntegratyViolationException("Email já cadastrado no sistema");
        }
    }
}
