I used DigitalProductTest to check price validation and discount boundaries, ProductServiceTest to check product retrieval, saving and deletion, and InMemoryProductRepositoryTest to check storage behaviour.

I mocked ProductRepository in ProductServiceTest to isolate the service logic so that test failures can identify problems in the service without depending on the real storage implementation.

The coverage report showed 80% line coverage for ProductService, while All 16 tests passed successfully with zero failures and zero errors. The methods that are not currently covered by my unit tests are findByName() and getAllSummaries() in ProductService.java. Additional unit tests could improve coverage by testing product searching and summary generation. still require additional testing.