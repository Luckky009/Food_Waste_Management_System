package com.example.foodwastemanager.service;

import com.example.foodwastemanager.model.User;
import com.example.foodwastemanager.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import java.util.Optional;
import java.util.List;

public class CustomUserDetailsService implements UserDetailsService {

    private UserRepository userRepository = new com.example.foodwastemanager.repository.UserRepository() {
        // Placeholder to avoid compile-time errors if not wired by Spring in this simple scaffold.
        // In a full project, let Spring inject the real UserRepository bean.
        @Override public Optional<User> findByEmail(String email){return Optional.empty();}
        @Override public <S extends User> S save(S entity){return null;}
        @Override public Optional<User> findById(Long aLong){return Optional.empty();}
        @Override public boolean existsById(Long aLong){return false;}
        @Override public java.util.List<User> findAll(){return null;}
        @Override public java.util.List<User> findAllById(java.lang.Iterable<Long> longs){return null;}
        @Override public long count(){return 0;}
        @Override public void deleteById(Long aLong){}
        @Override public void delete(User entity){}
        @Override public void deleteAllById(java.lang.Iterable<? extends Long> longs){}
        @Override public void deleteAll(java.lang.Iterable<? extends User> entities){}
        @Override public void deleteAll(){}
        @Override public <S extends User> java.util.List<S> saveAll(java.lang.Iterable<S> entities){return null;}
        @Override public void flush(){}
        @Override public <S extends User> S saveAndFlush(S entity){return null;}
        @Override public void deleteInBatch(java.lang.Iterable<User> entities){}
        @Override public void deleteAllInBatch(){}
        @Override public User getOne(Long aLong){return null;}
        @Override public User getById(Long aLong){return null;}
        @Override public <S extends User> java.util.Optional<S> findOne(org.springframework.data.domain.Example<S> example){return Optional.empty();}
        @Override public <S extends User> java.util.List<S> findAll(org.springframework.data.domain.Example<S> example){return null;}
        @Override public <S extends User> java.util.List<S> findAll(org.springframework.data.domain.Example<S> example, org.springframework.data.domain.Sort sort){return null;}
        @Override public java.util.List<User> findAll(org.springframework.data.domain.Sort sort){return null;}
        @Override public org.springframework.data.domain.Page<User> findAll(org.springframework.data.domain.Pageable pageable){return null;}
        @Override public <S extends User> S saveAndFlush(S entity, org.springframework.data.domain.ExampleMatcher matcher){return null;}
    };

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> opt = userRepository.findByEmail(username);
        if(opt.isEmpty()){
            throw new UsernameNotFoundException("User not found");
        }
        User user = opt.get();
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority(user.getRole()))
        );
    }
}
