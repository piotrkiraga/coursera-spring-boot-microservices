package pl.kiraga.example.coursera.module3.jackson;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

public class Main {

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class User {
        private String firstName;
        private String lastName;
        private int age;
    }

    record UserRecord(String firstName, String lastName, int age) {

        // wither pattern method
        public UserRecord withAge(int newAge) {
            return new UserRecord(this.firstName, this.lastName, newAge);
        }

    }

    public static void main(String[] args) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        User user = new User("Piotr", "Kiraga", 49);

        System.out.println(mapper.writeValueAsString(user));

        UserRecord userRecord = new UserRecord("Piotr", "Kiraga", 49);

        System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(userRecord));

        System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(userRecord.withAge(1049)));

    }

}
