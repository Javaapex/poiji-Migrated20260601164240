**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assert |
| --- | --- | --- |
| `DisableCellFormatXLS` | Annotation validation | `value()` returns `true` or `false` |
| `ExcelCell` | Annotation validation | `value()` returns correct column index, `mandatoryHeader()` and `mandatoryCell()` return correct boolean values |
| `PoijiParser` | Parsing Excel data | Returns correct parsed data, handles exceptions correctly |
| `PoijiBinder` | Binding data to Java objects | Returns correctly bound objects, handles exceptions correctly |

### Automated Test Plan

#### Integration/API Checks

* Verify Apache POI dependencies are correctly loaded
* Verify Excel data is correctly parsed and bound to Java objects
* Verify annotation validation for `DisableCellFormatXLS` and `ExcelCell`

#### Regression Suite

* Test parsing and binding of various Excel file formats (XLS, XLSX, CSV)
* Test handling of missing or invalid data in Excel files
* Test handling of exceptions during parsing and binding

### Manual Test Cases

#### Top User Flows

| Flow | Steps | Expected Results |
| --- | --- | --- |
| 1. Parse Excel File | 1. Create an instance of `PoijiParser` | Returns correctly parsed data |
| 2. Bind Data to Java Object | 1. Create an instance of `PoijiBinder` | Returns correctly bound object |
| 3. Use `DisableCellFormatXLS` Annotation | 1. Annotate a field with `DisableCellFormatXLS` | Field ignores custom cell format in XLS file |
| 4. Use `ExcelCell` Annotation | 1. Annotate a field with `ExcelCell` | Field correctly maps to Excel column index |

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ Apache POI dependencies (e.g. changes in XLSX file format)
	+ Java runtime version changes (e.g. changes in annotation processing)
	+ Changes in Excel file formats (e.g. XLSX vs XLS)