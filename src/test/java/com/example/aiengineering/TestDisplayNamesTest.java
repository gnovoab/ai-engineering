package com.example.aiengineering;

import static com.tngtech.archunit.core.domain.properties.CanBeAnnotated.Predicates.annotatedWith;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.methods;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Test naming")
class TestDisplayNamesTest {

    private static final JavaClasses TESTS = new ClassFileImporter()
            .withImportOption(ImportOption.Predefined.ONLY_INCLUDE_TESTS)
            .importPackages("com.example.aiengineering");

    @Test
    @DisplayName("Every test class has a @DisplayName")
    void testClassesHaveDisplayNames() {
        classes()
                .that()
                .containAnyMethodsThat(annotatedWith(Test.class))
                .should()
                .beAnnotatedWith(DisplayName.class)
                .because("the test report should state what the class covers")
                .check(TESTS);
    }

    @Test
    @DisplayName("Every @Test method has a @DisplayName")
    void testMethodsHaveDisplayNames() {
        methods()
                .that()
                .areAnnotatedWith(Test.class)
                .should()
                .beAnnotatedWith(DisplayName.class)
                .because("the test report should state the behavior in plain language")
                .check(TESTS);
    }
}
