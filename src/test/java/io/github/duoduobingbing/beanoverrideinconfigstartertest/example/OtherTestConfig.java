package io.github.duoduobingbing.beanoverrideinconfigstartertest.example;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@TestConfiguration
public class OtherTestConfig {

    AThing aThing;

    @MockitoBean(name = "mockitoBeanInDifferentConfig")
    AThing aThing2;

}
