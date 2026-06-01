package com.example.springboot.exception;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 驰
 * @date 2025/12/6 21:51
 * @description:
 */
@Data
@NoArgsConstructor
public class ServiceException extends RuntimeException{

    public ServiceException(String message) {
        super(message);
    }


}
