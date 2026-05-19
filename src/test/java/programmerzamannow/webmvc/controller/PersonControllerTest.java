package programmerzamannow.webmvc.controller;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.MockMvcBuilder.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
class PersonControllerTest {
    
    @Autowired
    private MockMvc mockMvc;

    @Test
    void createPerson() throws Exception {
        mockMvc.perform(
                post("/person")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("firstName", "Andre")
                        .param("middleName", "Pernando")
                        .param("lastName", "Hutabarat")
                        .param("email", "andre@test.com")
                        .param("phone", "08129900")
                        .param("address.street", "Hutatoruan")
                        .param("address.city", "Tarutung")
                        .param("address.country", "Konoha")
                        .param("address.postalCode", "22452")
                        .param("hobbies[0]", "Tidur")
                        .param("hobbies[1]", "Makan")
                        .param("socialMedias[0].name", "FB")
                        .param("socialMedias[0].location", "fb.com/Andre")
                        .param("socialMedias[1].name", "IG")
                        .param("socialMedias[1].location", "ig.com/Andre")
        ).andExpectAll(
                status().isOk(),
                content().string(Matchers.containsString("Success create person Andre Pernando Hutabarat " +
                        "with email andre@test.com and phone 08129900 " +
                        "with address Hutatoruan, Tarutung, Konoha, 22452"))
        );
    }

    @Test
    void createPersonValidationError() throws Exception {
        mockMvc.perform(
                post("/person")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("middleName", "Pernando")
                        .param("lastName", "Hutabarat")
                        .param("address.street", "Hutatoruan")
                        .param("address.city", "Tarutung")
                        .param("address.country", "Konoha")
                        .param("address.postalCode", "22452")
                        .param("hobbies[0]", "Tidur")
                        .param("hobbies[1]", "Makan")
                        .param("socialMedias[0].name", "FB")
                        .param("socialMedias[0].location", "fb.com/Andre")
                        .param("socialMedias[1].name", "IG")
                        .param("socialMedias[1].location", "ig.com/Andre")
        ).andExpectAll(
                status().isBadRequest(),
                content().string(Matchers.containsString("You send invalid data"))
        );
    }
}