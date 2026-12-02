package com.Project.BazarV1.Exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GlobalExceptionHandlerTest {

    @RestController
    static class ThrowingController {
        @GetMapping("/not-found")
        void notFound() {
            throw new NotFoundException("No existe");
        }

        @GetMapping("/stock")
        void stock() {
            throw new NotEnoughStock("No hay stock suficiente de Balde: pediste 3, quedan 2");
        }

        @GetMapping("/client")
        void client() {
            throw new InvalidClientException("DNI invalido");
        }
    }

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new ThrowingController())
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void notFoundIs404() throws Exception {
        mvc.perform(get("/not-found"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("No existe"));
    }

    @Test
    void notEnoughStockIs409WithMessage() throws Exception {
        mvc.perform(get("/stock"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("No hay stock suficiente de Balde: pediste 3, quedan 2"));
    }

    @Test
    void invalidClientIs400() throws Exception {
        mvc.perform(get("/client"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("DNI invalido"));
    }
}
