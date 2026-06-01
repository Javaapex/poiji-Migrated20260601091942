**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assert |
| --- | --- | --- |
| `DisableCellFormatXLS` | Annotation validation | `value()` returns `true` or `false` |
| `ExcelCell` | Annotation validation | `value()` returns column index, `mandatoryHeader()` and `mandatoryCell()` return `true` or `false` |
| `ExcelParser` | Parsing excel data | Returns parsed data, throws exceptions for invalid data |
| `ExcelBinder` | Binding data to objects | Returns bound objects, throws exceptions for invalid data |

### Automated Test Plan

#### Integration/API Checks

* Verify that `ExcelParser` can parse excel files with different formats
* Verify that `ExcelBinder` can bind data to objects with different annotations
* Verify that `DisableCellFormatXLS` and `ExcelCell` annotations are correctly processed

#### Regression Suite

* Test that `ExcelParser` and `ExcelBinder` handle edge cases (e.g. empty files, invalid data)
* Test that `DisableCellFormatXLS` and `ExcelCell` annotations are correctly processed in different scenarios
* Test that the migrated project is compatible with different Java versions

### Manual Test Cases

#### Top User Flows

1. **Create Excel File**
	* Steps: Create an excel file with sample data, add `DisableCellFormatXLS` and `ExcelCell` annotations to a Java class
	* Expected Result: The excel file is correctly parsed and data is bound to objects
2. **Parse Excel File**
	* Steps: Create an excel file with sample data, use `ExcelParser` to parse the file
	* Expected Result: The parsed data is correctly returned
3. **Bind Data to Objects**
	* Steps: Create a Java class with `DisableCellFormatXLS` and `ExcelCell` annotations, use `ExcelBinder` to bind data to objects
	* Expected Result: The bound objects are correctly returned

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ `java.xml` module version changes
	+ `org.apache.poi.poi` and `org.apache.poi.ooxml` module version changes
	+ `org.apache.commons.collections4` module version changes
	+ Compatibility with different Java versions (e.g. Java 8, Java 11, Java 17)