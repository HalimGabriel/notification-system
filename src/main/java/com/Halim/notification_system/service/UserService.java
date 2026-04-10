package com.Halim.notification_system.service;

import com.Halim.notification_system.model.User;
import com.Halim.notification_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User save(User user){
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        return userRepository.save(user);
    }
    public List<User> findAll() {
        return userRepository.findAll();
    }
    //Achar user por ID
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o id " + id));
    }
    //Atualizar user
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o id " + id));

        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());

        return userRepository.save(user);
    }
    public void deleteUser(Long id) {
        //Verificar se o user existe no banco
        if (!userRepository.existsById(id)){
            throw new RuntimeException("Usuário não encontrado para deletar com o id " + id);

        }
        userRepository.deleteById(id);

    }



}
