package com.w1954069.csa_cw_final.exception;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Provider
public class NoDataExceptionMapper implements ExceptionMapper<NoDataException> {

    private static final Logger LOGGER = LoggerFactory.getLogger(NoDataExceptionMapper.class);

    // Method to handle NoDataException
    @Override
    public Response toResponse(NoDataException exception) {
        LOGGER.error("NoDataException caught: {}", exception.getMessage(), exception);
        return Response.status(Response.Status.NOT_FOUND)
                .entity(exception.getMessage())
                .build();
    }
}

