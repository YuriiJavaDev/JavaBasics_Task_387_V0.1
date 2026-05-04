### Imagine you're developing an application for cataloging cities around the world, and you want to ensure that two objects representing the same city are considered identical, even if they were created independently.

#### - Create a record class that describes a city, including its name and population.

#### - Then, in the main program, create two city instances with exactly the same name and population.

#### - Your goal is to use built-in comparison mechanisms to check whether these two city objects are equal and display the result of this check.

```java
public class CatalogLauncherApp {
    public static void main(String[] args) {
        // Create two City objects with exactly the same values
        City city1 = new City("Paris", 2148327);
        City city2 = new City("Paris", 2148327);
        
        // In record, equals is automatically generated and compares components by value.
        boolean areEqual = city1.equals(city2);
        
        // Print the result of the comparison: true or false
        System.out.println(areEqual);
    }
}
```
