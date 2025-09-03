package com.example.student_api.enums;

public enum StudentClass {
    CLASS_ONE("Class One"),
    CLASS_TWO("Class Two"),
    CLASS_THREE("Class Three"),
    CLASS_FOUR("Class Four");

    private final String definition;

    StudentClass(String definition)
    {
        this.definition = definition;
    }

    public String getDefinition(){
        return this.definition;
    }
};
