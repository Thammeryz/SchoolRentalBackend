
package com.RentalBook.RentalBook.model.enums;
public enum ClassName {
    Standard_1,
    Standard_2,
    Standard_3,
    Standard_4,
    Standard_5,
    Standard_6,
    Standard_7;

    public String toDatabaseValue() {
        return this.name().toLowerCase().replace('_', ' ');
    }

    public static ClassName fromDatabaseValue(String value) {
        return valueOf(value.toUpperCase().replace(' ', '_'));
    }
}