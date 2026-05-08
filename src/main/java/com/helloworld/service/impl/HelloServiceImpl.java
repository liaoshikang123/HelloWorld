package com.helloworld.service.impl;

import com.helloworld.mapper.HelloMapper;
import com.helloworld.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HelloServiceImpl implements HelloService {

    @Autowired
    private HelloMapper helloMapper;

    @Override
    public String getHelloMessage() {
        return helloMapper.findMessage();
    }
}
