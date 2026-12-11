# CICD-1 Lab 1 | Catalog Service
Allows client to add products with a name and price and retrieve a list of all current products along with their price.

Endpoints: GET /products, POST /products

Uses port 8081

Link to Order repository: [Here](https://github.com/RonsJose/cicd1-order-service)

## SQL and Normalisation Lab
Final db<>fiddle session: [https://dbfiddle.uk/tHIGk2_6](https://dbfiddle.uk/tHIGk2_6)

The fiddle contains completed SQL queries and the written answers as SQL comments.

## JPQL

Updated Post endpoint for product to include category id.

New Endpoints: /min-price, /max-price, /by-category

## Lab 9 / testing

The tests can be run via different methods, all the tests can be run easily by going to the Maven tool window, expanding Lifecycle and running test. You can also go to src/test/java/ie.atu.cicd1.catalog/ and see the two test classes. If you go into them you can either run all the tests in each class or one by one by clicking the green triangle next to the methods.

### Reflection Questions

1. @Mock is a Mockito annotation used in unit tests without starting a Spring application context and is instead injected into the real service, whereas @MockitoBean is a Spring test annotation used in slice tests that is registed in Spring application context to replace a real Spring bean.
2. Because productService uses both productRepository and categoryRepository to do its operations, hence why they are both mocked.
3. Only checking the HTTP 200 assertion alone is insufficient for the minimum-price endpoint because that only proves that the request was handled without an exception being thrown. The data that was returned could be wrong, empty, or ingore the price query. So asserting the json payload and verifing that the service was called with the price parameter makes sure that everything is working.
4. It verifies that save() is never called to make sure that incorrect data, ones with a non existant category id is not saved to the database. This proves that the response status exception was thrown and the validation was handled.
5. No, they wouldnt detect an incorrect JPQL query because the repository is a mock, where the return values are hardcoded. So it never runs the custom JPQL queries, if you wanted to test the queries you would need to run a JPA repository integration test.

### Optional Challenge

Missing category id should fail because the product requires a valid category id so passing null breaks the input validation and is rejcted immediately. Neither the category repository or the product repository should be called since there is no point in searching for a null id.

abc for price should fail because the request param is excepting a numerical value and when it is given abc and tries to convert it to the bigDecimal an exception is thrown which is automatically translated into a bad request. ProductService shouldnt be called at all.
