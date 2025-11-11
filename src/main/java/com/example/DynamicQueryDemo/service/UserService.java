package com.example.DynamicQueryDemo.service;

import com.beyt.jdq.core.model.Criteria;
import com.beyt.jdq.core.model.CriteriaList;
import com.beyt.jdq.core.model.DynamicQuery;
import com.beyt.jdq.core.model.enums.CriteriaOperator;
import com.example.DynamicQueryDemo.entity.User;
import com.example.DynamicQueryDemo.entity.dto.mapper.UserMapper;
import com.example.DynamicQueryDemo.entity.dto.request.user.UserCreateRequest;
import com.example.DynamicQueryDemo.entity.dto.response.user.UserCreateResponse;
import com.example.DynamicQueryDemo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public List<User> getUser(Long id, String name){
        var criteriaList = CriteriaList.of(
                Criteria.of("", CriteriaOperator.PARENTHES,
                        CriteriaList.of(
                                Criteria.of(User.Fields.userName, CriteriaOperator.EQUAL, name),
                                Criteria.OR(),
                                Criteria.of(User.Fields.password, CriteriaOperator.EQUAL, "mypas")
                        )),
                Criteria.of("", CriteriaOperator.PARENTHES,
                        CriteriaList.of(
                                Criteria.of(User.Fields.userName, CriteriaOperator.EQUAL, name),
                                Criteria.OR(),
                                Criteria.of(User.Fields.password, CriteriaOperator.EQUAL, "mypas")
                        ))
        );
        return userRepository.findAll(criteriaList);

    }


    public UserCreateResponse saveUser(UserCreateRequest userRequest) {
        User user = userMapper.toEntity(userRequest);
        userRepository.save(user);
        return userMapper.toDto(user);
    }
}
