package com.jj.mokitodemo.service;

import com.jj.mokitodemo.beans.Users;
import com.jj.mokitodemo.repository.UserRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

//@SpringBootTest
// This will spin up all app to intialize all beans
//so if we want to speed up then use mock always so no need to intialize whole app
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    //Autowired and MockBean goes hand in hand
    //If you want to Activate @Mock then @beforeEach -> MockitoAnnotations.initMocks(this);

    @BeforeAll
    static void init(){
        System.out.println("Before All");
    }

    @BeforeEach
    void data()
    {
        //MockitoAnnotations.initMocks(this);
        System.out.println("Before Each");
    }

    @Test
    void findAllUsers() {

        when(userRepository.findAll()).thenReturn(List.of(new Users(1,"Jeevan"),new Users(2,"Sham")));
        List<Users> allUsers = userService.findAllUsers();
        assertNotNull(allUsers);
    }

    @Test
    void saveUsers() {
    }

    @Test
    void deleteUser() {
        doNothing().when(userRepository).delete(ArgumentMatchers.any());
        userService.deleteUser(1);

        verify(userRepository, times(1)).delete(ArgumentMatchers.any());
    }

    @Test
    void finduserbyid() {
    }

    @Test
    void privateMethodTest() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method privateMethod = UserService.class.getDeclaredMethod("privateMethod", String.class);
        privateMethod.setAccessible(true);

        Boolean jeevan = (Boolean)privateMethod.invoke(userService,"Jeevan");

        assertTrue(jeevan);

    }

    @Test
    void ExceptionMethodTest()
    {
      //  when(userService.ExceptionMethod("")).thenThrow(RuntimeException.class);

        RuntimeException re = assertThrows(RuntimeException.class, () -> {
            userService.ExceptionMethod("");
        });
        assertEquals("Exception scenario",re.getMessage());
    }

    @ParameterizedTest
    @CsvSource({
            "1,2,3",
            "3,4,7",
            "1,1,2"

    })
    void parametrizeTest(int a, int b, int expected)
    {
        assertEquals(expected,a+b);
    }

    @AfterEach
    void afer()
    {
        //MockitoAnnotations.initMocks(this);
        System.out.println("After Each");
    }

    @AfterAll
    static void cleanup(){
        System.out.println("After All");
    }
}