## Week 11- Tutorial 8 - Testing justification

Unit tests in DigitalProductTest cover the discount rule at its boundaries — 0, 0.20, and just outside each — and the boundary tests at -0.01 and 0.21 caught that DigitalProduct.applyDiscount had no range check before I added one.

ProductServiceTest uses a Mockito-mocked ProductRepository, so ProductService is tested with no Spring context and no database; the not-found path is checked with assertThrows rather than try/catch, and shouldNotDeleteWhenProductMissing uses verify(repository, never()).delete(any()) to prove a missing product never reaches storage.

InMemoryProductRepositoryTest raises line coverage of InMemoryProductRepository from YY% to ZZ% by testing save, findById and delete directly; ProductService line coverage is XX%, and all 19 tests in the suite have an assertion that would fail if the behaviour changed.