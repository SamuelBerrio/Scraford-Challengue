package com.credilya.todo.jpa.helper;

import org.junit.jupiter.api.Test;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.Example;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AdapterOperationsTest {

    // Concrete implementation for testing
    static class TestEntity {
        String value;
        TestEntity(String value) {
            this.value = value;
        }
    }

    static class TestData {
        String value;
        TestData(String value) {
            this.value = value;
        }
    }

    interface TestRepository extends CrudRepository<TestData, String>, QueryByExampleExecutor<TestData> {
    }

    static class TestAdapter extends AdapterOperations<TestEntity, TestData, String, TestRepository> {
        protected TestAdapter(TestRepository repository, ObjectMapper mapper) {
            super(repository, mapper, data -> new TestEntity(data.value));
        }
    }

    @Test
    void testSave() {
        TestRepository repository = mock(TestRepository.class);
        ObjectMapper objectMapper = mock(ObjectMapper.class);
        TestData testData = new TestData("value");
        TestEntity testEntity = new TestEntity("value");

        when(objectMapper.map(any(TestEntity.class), any())).thenReturn(testData);
        when(repository.save(any(TestData.class))).thenReturn(testData);

        TestAdapter adapter = new TestAdapter(repository, objectMapper);
        TestEntity result = adapter.save(testEntity);

        assertNotNull(result);
        assertEquals("value", result.value);
    }

    @Test
    void testFindById() {
        TestRepository repository = mock(TestRepository.class);
        ObjectMapper objectMapper = mock(ObjectMapper.class);
        TestData testData = new TestData("value");

        when(repository.findById("id")).thenReturn(Optional.of(testData));

        TestAdapter adapter = new TestAdapter(repository, objectMapper);
        TestEntity result = adapter.findById("id");

        assertNotNull(result);
        assertEquals("value", result.value);
    }

    @Test
    void testFindAll() {
        TestRepository repository = mock(TestRepository.class);
        ObjectMapper objectMapper = mock(ObjectMapper.class);
        TestData testData = new TestData("value");

        when(repository.findAll()).thenReturn(List.of(testData, testData));

        TestAdapter adapter = new TestAdapter(repository, objectMapper);
        List<TestEntity> result = adapter.findAll();

        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void testFindByExample() {
        TestRepository repository = mock(TestRepository.class);
        ObjectMapper objectMapper = mock(ObjectMapper.class);
        TestData testData = new TestData("value");
        TestEntity testEntity = new TestEntity("value");

        when(objectMapper.map(any(TestEntity.class), any())).thenReturn(testData);
        when(repository.findAll(any(Example.class))).thenReturn(List.of(testData, testData));

        TestAdapter adapter = new TestAdapter(repository, objectMapper);
        List<TestEntity> result = adapter.findByExample(testEntity);

        assertNotNull(result);
        assertEquals(2, result.size());
    }
}
