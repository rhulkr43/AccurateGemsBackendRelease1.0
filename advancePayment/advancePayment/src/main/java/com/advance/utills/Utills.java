package com.advance.utills;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class Utills {

public Long generateMissingId(List<Long> ids) {

    Long expected = 1L;

    for (Long id : ids) {
        if (!id.equals(expected)) {
            break;
        }
        expected++;
    }
    
    return expected;
}

}
