package com.ingsoftware.ingsoftware.service.impl;

import com.ingsoftware.ingsoftware.config.exception.ResourceNotFoundException;
import com.ingsoftware.ingsoftware.config.security.JwtProvider;
import com.ingsoftware.ingsoftware.domain.dto.Jwt.ChangePasswordResource;
import com.ingsoftware.ingsoftware.domain.dto.Jwt.LoginResource;
import com.ingsoftware.ingsoftware.domain.dto.Jwt.TokenResource;
import com.ingsoftware.ingsoftware.domain.enumeration.Rolename;
import com.ingsoftware.ingsoftware.domain.model.*;
import com.ingsoftware.ingsoftware.domain.repository.*;
import com.ingsoftware.ingsoftware.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
@Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class AuthServiceImpl implements AuthService {

    @Autowired
    private CitizenRepository citizenRepository;
    @Autowired
    private AdminRepository adminRepository;
    @Autowired
    private RolesRepository roleRepository;
    @Autowired
    private UserRepository usersRepository;
    @Autowired
    private ChangePasswordTokenServiceImpl changePasswordTokenService;
    @Autowired
    private ChangePasswordTokenRepository changePasswordTokenRepository;
    @Autowired
    private EmailServiceImpl emailService;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JwtProvider provider;
    @Override
    public Roles getCitizenRole() throws Exception {
        Optional<Roles> optionalRole = this.roleRepository.findByName(Rolename.Role_Citizen);
        if(optionalRole.isEmpty()){
            throw new ResourceNotFoundException(String.format("No existe un role llamado %s", Rolename.Role_Citizen));
        }
        return optionalRole.get();
    }

    @Override
    public Roles getAdminRole() throws Exception {
        Optional<Roles> optionalRole = this.roleRepository.findByName(Rolename.Role_Admin);
        if(optionalRole.isEmpty()){
            throw new ResourceNotFoundException(String.format("No existe un role llamado %s", Rolename.Role_Admin));
        }
        return optionalRole.get();
    }

    @Override
    public Citizen registerCitizen(Citizen request) throws Exception {
        Set<Roles> roleSet = new HashSet<>();
        roleSet.add(getCitizenRole());
        request.setPassword(passwordEncoder.encode(request.getPassword()));
        request.setRoles(roleSet);
        return citizenRepository.save(request);
    }

    @Override
    public Admin registerAdmin(Admin request) throws Exception {
        Set<Roles> roleSet = new HashSet<>();
        roleSet.add(getAdminRole());
        request.setPassword(passwordEncoder.encode(request.getPassword()));
        request.setRoles(roleSet);
        return adminRepository.save(request);
    }

    @Override
    public TokenResource login(LoginResource loginResource) throws Exception {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginResource.getEmail(), loginResource.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = String.format("Bearer %s", provider.generateToken(authentication));
        TokenResource tokenResource = new TokenResource(token);
        return tokenResource;
    }

    @Override
    public String requestPasswordChange(String email) throws Exception {
        String message = "";
        Optional<User> optionalUser = this.usersRepository.getUserByEmail(email);
        if(optionalUser.isEmpty()){
            throw new ResourceNotFoundException("Usuario", email);
        }
        User user = optionalUser.get();
        Integer userId = user.getId();
        this.changePasswordTokenRepository.deleteAllByUsers_Id(userId);
        Integer token = this.changePasswordTokenService.generateNewToken();

        ChangePasswordToken changePasswordToken = new ChangePasswordToken();
        changePasswordToken.setUsers(user);
        changePasswordToken.setToken(token);
        this.changePasswordTokenRepository.save(changePasswordToken);

        this.emailService.sendEmail(userId);
        message = String.format("Se envió el código de verificación al correo %s", user.getEmail());
        return message;
    }

    @Override
    public String updatePassword(ChangePasswordResource request) throws Exception {
        String message = "";
        Optional<ChangePasswordToken> optionalChangePasswordToken = this.changePasswordTokenRepository.findByToken(request.getToken());
        if (optionalChangePasswordToken.isEmpty()){
            throw new RuntimeException(String.format("El token %s no es valido", request.getToken()));
        }
        ChangePasswordToken passwordToken = optionalChangePasswordToken.get();
        //if(!passwordToken.getUsers().getEmail().equals(request.getEmail())) {
        //throw new RuntimeException("Los emails no coinciden.");
        //}
        Optional<User> optionalUser = this.usersRepository.findById(passwordToken.getUsers().getId());

        if(optionalUser.isEmpty()){
            throw new ResourceNotFoundException("Usuario", passwordToken.getUsers().getId());
        }
        User user = optionalUser.get();
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        // Enviar correo de confirmación
        emailService.sendPasswordChangedEmail(user.getId(), request.getNewPassword());
        message = String.format("Se actualizó correctamente la contraseña del usuario con id %d", user.getId());
        return message;
    }
}
