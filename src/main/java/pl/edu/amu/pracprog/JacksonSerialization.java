package pl.edu.amu.pracprog;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.joda.JodaModule;
import model.Employee;
import org.apache.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class JacksonSerialization {

    final static Logger logger = Logger.getLogger(JacksonSerialization.class);

    public static void serializeDemo(ObjectMapper mapper, String fileSuffix) throws IOException {
        //Set mapper to pretty-print
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        //Create objects to serialize
        ModelObjectsCreator objectsCreator = new ModelObjectsCreator();
        Employee employee = objectsCreator.getEmp();
        List<Employee> subWorkers = employee.getSubworkers();

        //Serialize to file and string
        mapper.writeValue(new File("result." + fileSuffix), employee);
        String jsonString = mapper.writeValueAsString(employee);
        mapper.writeValue(new File("subWorkers." + fileSuffix), subWorkers);
        String subWorkersString = mapper.writeValueAsString(subWorkers);

        logger.info("Printing serialized original object " + fileSuffix);
        System.out.println(jsonString);

        //Deserialize from file
        Employee deserializedEmployee = mapper.readValue(
                new File("result." + fileSuffix), Employee.class);

        //Give a rise
        deserializedEmployee.setSalary(deserializedEmployee.getSalary() * 2);

        //Serialize back
        mapper.writeValue(new File("result-modified." + fileSuffix), deserializedEmployee);
        String modifiedJsonString = mapper.writeValueAsString(deserializedEmployee);
        logger.info("Printing serialized modified object " + fileSuffix);
        System.out.println(modifiedJsonString);
    }

    public static void deserializeDemo(ObjectMapper mapper, String fileSuffix) throws IOException {
        //Deserialized employee object from employees.* file in resources
        InputStream employeeIs = JacksonSerialization.class.getClassLoader().
                getResourceAsStream("employee." + fileSuffix);
        InputStream subWorkersIs = JacksonSerialization.class.getClassLoader().
                getResourceAsStream("subWorkers." + fileSuffix);

        //Read value - set class type of serialization
        Employee deserializedEmployee = mapper.readValue(employeeIs, Employee.class);
        List<Employee> deserializedSubWorkers = mapper.readValue(subWorkersIs, new TypeReference<List<Employee>>() {});

        //Give eployee big salary
        deserializedEmployee.setSalary(100000);

        String modifiedSerialzied = mapper.writeValueAsString(deserializedEmployee);
        logger.info("Printing modified re-serialized employee to" + fileSuffix);
        String modifiedSerialzied2 = mapper.writeValueAsString(deserializedSubWorkers);

        System.out.println(modifiedSerialzied);
        System.out.println(modifiedSerialzied2);
    }

    public static void main(String[] args) throws IOException {
        ObjectMapper jsonMapper = new ObjectMapper();
        jsonMapper.registerModule(new JodaModule());
        serializeDemo(jsonMapper, "json");
        deserializeDemo(jsonMapper, "json");

        ObjectMapper xmlMapper = new XmlMapper();
        xmlMapper.registerModule(new JodaModule());
        serializeDemo(xmlMapper, "xml");
        deserializeDemo(xmlMapper, "xml");
    }
}


