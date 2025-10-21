package com.hospital.hospitalManagementSystem.services;

import com.hospital.hospitalManagementSystem.dto.LoginRequestDto;
import com.hospital.hospitalManagementSystem.dto.LoginResponseDto;
import com.hospital.hospitalManagementSystem.dto.SignUpRequestDto;
import com.hospital.hospitalManagementSystem.dto.SignupResponseDto;
import com.hospital.hospitalManagementSystem.models.Insurance;
import com.hospital.hospitalManagementSystem.models.Patient;
import com.hospital.hospitalManagementSystem.models.Doctor;
import com.hospital.hospitalManagementSystem.models.User;
import com.hospital.hospitalManagementSystem.models.type.AuthProviderType;
import com.hospital.hospitalManagementSystem.models.type.RoleType;
import com.hospital.hospitalManagementSystem.repositories.PatientRepository;
import com.hospital.hospitalManagementSystem.repositories.DoctorRepository;
import com.hospital.hospitalManagementSystem.repositories.UserRepository;
import com.hospital.hospitalManagementSystem.security.AuthUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil  authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;


    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();
        String token = authUtil.generateToken(user);
        return new LoginResponseDto(token,user.getId());
    }

    public User signUpInternal(SignUpRequestDto signupRequestDto, AuthProviderType authProviderType, String providerId) {
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);
        
        // Check if email already exists in Patient table
        if(signupRequestDto.getEmail() != null) {
            Patient existingPatient = patientRepository.findByEmail(signupRequestDto.getEmail()).orElse(null);
            if(existingPatient != null) throw new IllegalArgumentException("Email already exists");
        }

        if(user != null) throw new IllegalArgumentException("Username already exists");

        user = User.builder()
                .username(signupRequestDto.getUsername())
                .providerId(providerId)
                .providerType(authProviderType)
                .roles(signupRequestDto.getRoles())
                .build();

        if(authProviderType == AuthProviderType.EMAIL) {
            user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        }

        user = userRepository.save(user);

        Patient patient = Patient.builder()
                .name(signupRequestDto.getName())
                .email(signupRequestDto.getEmail() != null ? signupRequestDto.getEmail() : signupRequestDto.getUsername())
                .birthDate(signupRequestDto.getBirthDate())
                .gender(signupRequestDto.getGender())
                .bloodGroup(signupRequestDto.getBloodGroup())
                .user(user)
                .build();

        if(signupRequestDto.getPolicyNumber() != null && signupRequestDto.getInsuranceProvider() != null && signupRequestDto.getInsuranceValidUntil() != null) {
            Insurance insurance = Insurance.builder()
                    .policyNumber(signupRequestDto.getPolicyNumber())
                    .provider(signupRequestDto.getInsuranceProvider())
                    .validUntil(signupRequestDto.getInsuranceValidUntil())
                    .build();
            patient.setInsurance(insurance);
        }
        patientRepository.save(patient);

        return user;
    }

    // login controller
    public SignupResponseDto signup(SignUpRequestDto signupRequestDto) {
        User user = signUpInternal(signupRequestDto, AuthProviderType.EMAIL, null);
        return new SignupResponseDto(user.getId(), user.getUsername());
    }

    // doctor signup
    public SignupResponseDto signupDoctor(SignUpRequestDto signupRequestDto) {
        User user = signUpInternalDoctor(signupRequestDto, AuthProviderType.EMAIL, null);
        return new SignupResponseDto(user.getId(), user.getUsername());
    }

    // admin signup
    public SignupResponseDto signupAdmin(SignUpRequestDto signupRequestDto) {
        User user = signUpInternalAdmin(signupRequestDto, AuthProviderType.EMAIL, null);
        return new SignupResponseDto(user.getId(), user.getUsername());
    }

    public User signUpInternalDoctor(SignUpRequestDto signupRequestDto, AuthProviderType authProviderType, String providerId) {
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);
        
        // Check if email already exists in Doctor table
        if(signupRequestDto.getEmail() != null) {
            Doctor existingDoctor = doctorRepository.findByEmail(signupRequestDto.getEmail()).orElse(null);
            if(existingDoctor != null) throw new IllegalArgumentException("Email already exists");
        }

        if(user != null) throw new IllegalArgumentException("Username already exists");

        user = User.builder()
                .username(signupRequestDto.getUsername())
                .providerId(providerId)
                .providerType(authProviderType)
                .roles(signupRequestDto.getRoles())
                .build();

        if(authProviderType == AuthProviderType.EMAIL) {
            user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        }

        user = userRepository.save(user);

        Doctor doctor = Doctor.builder()
                .name(signupRequestDto.getName())
                .email(signupRequestDto.getEmail() != null ? signupRequestDto.getEmail() : signupRequestDto.getUsername())
                .specialization(signupRequestDto.getSpecialization())
                .user(user)
                .build();
        doctorRepository.save(doctor);

        return user;
    }

    public User signUpInternalAdmin(SignUpRequestDto signupRequestDto, AuthProviderType authProviderType, String providerId) {
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        if(user != null) throw new IllegalArgumentException("Username already exists");

        user = User.builder()
                .username(signupRequestDto.getUsername())
                .providerId(providerId)
                .providerType(authProviderType)
                .roles(signupRequestDto.getRoles())
                .build();

        if(authProviderType == AuthProviderType.EMAIL) {
            user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        }

        user = userRepository.save(user);
        return user;
    }


    @Transactional
    public ResponseEntity<LoginResponseDto> handleOAuth2LoginReuqest(OAuth2User auth2User, String registrationId) {


        AuthProviderType providerType = authUtil.getProviderTypeFromRegistrationId(registrationId);
        String providerId = authUtil.determineProviderIdFromOAuth2User(auth2User, registrationId);

        User user = userRepository.findByProviderIdAndProviderType(providerId, providerType).orElse(null);
        String email = auth2User.getAttribute("email");
        String name = auth2User.getAttribute("name");

        User emailUser = userRepository.findByUsername(email).orElse(null);

        if(user ==null && emailUser ==null ){
            String username = authUtil.determineUsernameFromOAuth2User(auth2User, registrationId,providerId);
            SignUpRequestDto dto = new SignUpRequestDto();
            dto.setUsername(username);
            dto.setPassword(null);
            dto.setName(name);
            dto.setRoles(Set.of(RoleType.PATIENT));
            user = signUpInternal(dto, providerType, providerId);
        }
        else if(user != null) {
        if(email != null && !email.isBlank() && !email.equals(user.getUsername())) {
            user.setUsername(email);
            userRepository.save(user);
        }
    } else {
        throw new BadCredentialsException("This email is already registered with provider "+emailUser.getProviderType());
    }

    LoginResponseDto loginResponseDto = new LoginResponseDto(authUtil.generateToken(user), user.getId());
        return ResponseEntity.ok(loginResponseDto);
    }
}
