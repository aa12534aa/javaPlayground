package second.junit;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

public class MockTest {

    HttpQueryClass httpQueryClass;

    @Before
    public void setUp() {
        System.out.println("Run setUp");
        httpQueryClass = Mockito.mock(HttpQueryClass.class);
    }

    @Test
    public void mockTestExample() {
        Mockito.when(httpQueryClass.query("cos")).thenReturn("test");
        Mockito.when(httpQueryClass.query()).thenReturn(null);

        ProcessQuery processQuery = new ProcessQuery(httpQueryClass);

        String result = processQuery.process("wartosc");
        assertThat(result).isEqualTo("TESTwartosc");

        String result2 = processQuery.process("cos");
        assertThat(result2).isNotEqualTo("TESTwartosc");

        String result3 = processQuery.process();
        assertThat(result3).isEqualTo(null);
    }

}
